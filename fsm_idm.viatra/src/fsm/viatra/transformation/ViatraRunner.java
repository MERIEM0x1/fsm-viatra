package fsm.viatra.transformation;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.viatra.query.runtime.api.AdvancedViatraQueryEngine;
import org.eclipse.viatra.query.runtime.api.IPatternMatch;
import org.eclipse.viatra.query.runtime.api.IQuerySpecification;
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine;
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngineOptions;
import org.eclipse.viatra.query.runtime.api.ViatraQueryMatcher;
import org.eclipse.viatra.query.runtime.emf.EMFScope;
import org.eclipse.viatra.query.runtime.rete.matcher.ReteBackendFactory;

import FSMPackage.Automaton;
import FSMPackage.FSMPackagePackage;
import FSMPackage.State;
import FSMPackage.Transition;
import fsm.viatra.queries.FsmValidation;

/**
 * Point d'entree : validation + minimisation d'un automate avec VIATRA.
 *
 * Lancer en "Java Application" avec comme repertoire de travail le dossier du projet fsm_idm
 * (Run Configurations > Arguments > Working directory : ${workspace_loc:fsm_idm}).
 *
 * Arguments : [entree.fsm] [sortie.fsm]
 *   par defaut : test-models/exemple_6etats.fsm -> test-models/exemple_6etats_viatra.fsm
 *   si un fichier <entree>_minimise_attendu.fsm existe, le resultat lui est compare.
 *   Argument "--validate-only" : seulement la validation (ex. sur test-models/invalide.fsm).
 */
public class ViatraRunner {

	/**
	 * Patterns de FsmValidation qui ne bloquent pas la minimisation (simple information) :
	 * trapState est normal dans un automate complet, et les etats inaccessibles
	 * sont supprimes par l'etape 0 (removeUnreachable) de FsmMinimizer.
	 */
	private static final Set<String> INFO_PATTERNS = Set.of(
			"fsm.viatra.queries.trapState",
			"fsm.viatra.queries.unreachableState");

	public static void main(String[] args) throws IOException {
		boolean validateOnly = List.of(args).contains("--validate-only");
		List<String> files = List.of(args).stream().filter(s -> !s.startsWith("--")).collect(Collectors.toList());
		String in = files.size() > 0 ? files.get(0) : "test-models/exemple_6etats.fsm";
		String out = files.size() > 1 ? files.get(1) : in.replace(".fsm", "_viatra.fsm");

		// VIATRA journalise via log4j : sans configuration, log4j affiche des avertissements
		org.apache.log4j.Logger.getRootLogger().addAppender(new org.apache.log4j.varia.NullAppender());

		// --- chargement du modele (mode standalone, hors OSGi) ---
		FSMPackagePackage.eINSTANCE.eClass();
		ResourceSet rs = new ResourceSetImpl();
		rs.getResourceFactoryRegistry().getExtensionToFactoryMap().put("fsm", new XMIResourceFactoryImpl());
		rs.getPackageRegistry().put(FSMPackagePackage.eNS_URI, FSMPackagePackage.eINSTANCE);
		Resource resource = rs.getResource(URI.createFileURI(new File(in).getAbsolutePath()), true);
		Automaton automaton = (Automaton) resource.getContents().get(0);

		// --- moteur de requetes incremental (Rete) sur le ResourceSet ---
		ViatraQueryEngineOptions options = ViatraQueryEngineOptions.defineOptions()
				.withDefaultBackend(ReteBackendFactory.INSTANCE).build();
		AdvancedViatraQueryEngine engine = AdvancedViatraQueryEngine.createUnmanagedEngine(new EMFScope(rs), options);

		try {
			System.out.println("=== Automate " + automaton.getName() + " (" + in + ")");
			int errors = validate(engine);

			if (validateOnly) {
				return;
			}
			if (errors > 0) {
				System.out.println("Automate invalide : minimisation annulee.");
				return;
			}

			printAutomaton("Avant minimisation", automaton);
			long start = System.nanoTime();
			FsmMinimizer minimizer = new FsmMinimizer(engine);
			minimizer.minimize();
			minimizer.dispose();
			long ms = (System.nanoTime() - start) / 1_000_000;
			printAutomaton("Apres minimisation (" + ms + " ms)", automaton);

			System.out.println("--- Validation du resultat");
			validate(engine);

			resource.setURI(URI.createFileURI(new File(out).getAbsolutePath()));
			resource.save(Collections.emptyMap());
			System.out.println("Automate minimise ecrit dans " + out);

			compareWithExpected(in, automaton);
		} finally {
			engine.dispose();
		}
	}

	/** Execute tous les patterns publics de FsmValidation.vql ; renvoie le nombre d'erreurs. */
	private static int validate(ViatraQueryEngine engine) {
		int errors = 0;
		for (IQuerySpecification<?> spec : FsmValidation.instance().getSpecifications()) {
			ViatraQueryMatcher<? extends IPatternMatch> matcher = spec.getMatcher(engine);
			boolean info = INFO_PATTERNS.contains(spec.getFullyQualifiedName());
			for (IPatternMatch match : matcher.getAllMatches()) {
				System.out.println((info ? "  [INFO]   " : "  [ERREUR] ") + match.prettyPrint());
				if (!info) {
					errors++;
				}
			}
		}
		System.out.println(errors == 0 ? "  Aucune violation." : "  " + errors + " violation(s).");
		return errors;
	}

	private static void printAutomaton(String title, Automaton a) {
		System.out.println("--- " + title + " : " + a.getStates().size() + " etats, "
				+ a.getTransitions().size() + " transitions");
		for (State s : a.getStates()) {
			StringBuilder sb = new StringBuilder("  ").append(s.getName());
			if (s.isIsInitial()) sb.append(" (initial)");
			if (s.isIsFinal()) sb.append(" (final)");
			for (Transition t : s.getOutgoingTransitions()) {
				sb.append("  ").append(t.isGarde() ? 1 : 0).append("->").append(t.getTargetState().getName());
			}
			System.out.println(sb);
		}
	}

	/** Compare avec <entree>_minimise_attendu.fsm s'il existe (etats + transitions, par nom). */
	private static void compareWithExpected(String in, Automaton actual) {
		File expectedFile = new File(in.replace(".fsm", "_minimise_attendu.fsm"));
		if (!expectedFile.exists()) {
			return;
		}
		// ResourceSet separe : le moteur VIATRA ne doit pas indexer le modele attendu
		ResourceSet other = new ResourceSetImpl();
		other.getResourceFactoryRegistry().getExtensionToFactoryMap().put("fsm", new XMIResourceFactoryImpl());
		Resource r = other.getResource(URI.createFileURI(expectedFile.getAbsolutePath()), true);
		Automaton expected = (Automaton) r.getContents().get(0);
		boolean same = signature(expected).equals(signature(actual));
		System.out.println("--- Comparaison avec " + expectedFile.getPath() + " : "
				+ (same ? "IDENTIQUE" : "DIFFERENT"));
		if (!same) {
			System.out.println("  attendu : " + signature(expected));
			System.out.println("  obtenu  : " + signature(actual));
		}
	}

	private static Set<String> signature(Automaton a) {
		Set<String> sig = new TreeSet<>();
		for (State s : a.getStates()) {
			sig.add(s.getName() + (s.isIsInitial() ? "[i]" : "") + (s.isIsFinal() ? "[f]" : ""));
			for (Transition t : s.getOutgoingTransitions()) {
				sig.add(s.getName() + " -" + (t.isGarde() ? 1 : 0) + "-> " + t.getTargetState().getName());
			}
		}
		return sig;
	}
}
