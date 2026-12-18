package fsm.viatra.transformation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.TreeSet;

import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine;
import org.eclipse.viatra.transformation.runtime.emf.rules.batch.BatchTransformationRule;
import org.eclipse.viatra.transformation.runtime.emf.rules.batch.BatchTransformationRuleFactory;
import org.eclipse.viatra.transformation.runtime.emf.transformation.batch.BatchTransformation;
import org.eclipse.viatra.transformation.runtime.emf.transformation.batch.BatchTransformationStatements;

import FSMPackage.Automaton;
import FSMPackage.FSMPackageFactory;
import FSMPackage.State;
import FSMPackage.Tag;
import FSMPackage.Transition;
import fsm.viatra.queries.DistinguishableByFinality;
import fsm.viatra.queries.DistinguishableBySuccessor;
import fsm.viatra.queries.MergeCandidate;
import fsm.viatra.queries.RemainingTag;
import fsm.viatra.queries.UnreachableToRemove;
import fsm.viatra.queries.UntaggedPair;

/**
 * Minimisation d'un automate (algorithme de Moore) en transformation batch VIATRA.
 *
 * Chaque regle = une precondition VQL (fichier FsmMinimization.vql) + une action Java.
 * Les etapes reprennent celles de minimize.henshin, plus une etape 0 :
 *   0. removeUnreachable      : supprime les etats inaccessibles (absent de la version Henshin)
 *   1. initMarking           : un Tag par paire d'etats
 *   2. markEquivalentStates   : final / non final => distinguables
 *   3. propagateMarking       : point fixe sur les successeurs
 *   4. mergeStates            : fusion des paires non distinguees
 *   5. cleanup                : suppression des Tags
 *
 * Les preconditions sont evaluees de facon INCREMENTALE par le moteur Rete :
 * apres chaque action, les matchs sont mis a jour sans tout recalculer.
 */
public class FsmMinimizer {

	private final BatchTransformation transformation;
	private final BatchTransformationStatements statements;
	private final BatchTransformationRuleFactory factory = new BatchTransformationRuleFactory();

	public FsmMinimizer(ViatraQueryEngine engine) {
		this.transformation = BatchTransformation.forEngine(engine).build();
		this.statements = transformation.getTransformationStatements();
	}

	/** Lance les 6 etapes. Les regles sont appliquees tant qu'elles ont un match. */
	public void minimize() {
		statements.fireWhilePossible(removeUnreachableRule());
		statements.fireWhilePossible(initMarkingRule());
		statements.fireWhilePossible(markFinalityRule());
		statements.fireWhilePossible(propagateMarkingRule());
		statements.fireWhilePossible(mergeStatesRule());
		statements.fireWhilePossible(cleanupRule());
	}

	public void dispose() {
		transformation.dispose();
	}

	// ---------------------------------------------------------------- regles

	private BatchTransformationRule<UnreachableToRemove.Match, UnreachableToRemove.Matcher> removeUnreachableRule() {
		return factory.createRule(UnreachableToRemove.instance())
				.name("removeUnreachable")
				.action(m -> removeState(m.getA(), m.getS()))
				.build();
	}

	private BatchTransformationRule<UntaggedPair.Match, UntaggedPair.Matcher> initMarkingRule() {
		return factory.createRule(UntaggedPair.instance())
				.name("initMarking")
				.action(m -> {
					Tag tag = FSMPackageFactory.eINSTANCE.createTag();
					tag.setFirstState(m.getS1());
					tag.setSecondState(m.getS2());
					tag.setDistinguished(false);
					m.getA().getTags().add(tag);
				}).build();
	}

	private BatchTransformationRule<DistinguishableByFinality.Match, DistinguishableByFinality.Matcher> markFinalityRule() {
		return factory.createRule(DistinguishableByFinality.instance())
				.name("markEquivalentStates")
				.action(m -> m.getT().setDistinguished(true))
				.build();
	}

	private BatchTransformationRule<DistinguishableBySuccessor.Match, DistinguishableBySuccessor.Matcher> propagateMarkingRule() {
		return factory.createRule(DistinguishableBySuccessor.instance())
				.name("propagateMarking")
				.action(m -> m.getT().setDistinguished(true))
				.build();
	}

	private BatchTransformationRule<MergeCandidate.Match, MergeCandidate.Matcher> mergeStatesRule() {
		return factory.createRule(MergeCandidate.instance())
				.name("mergeStates")
				.action(m -> merge(m.getA(), m.getKeep(), m.getDrop()))
				.build();
	}

	private BatchTransformationRule<RemainingTag.Match, RemainingTag.Matcher> cleanupRule() {
		return factory.createRule(RemainingTag.instance())
				.name("cleanup")
				.action(m -> EcoreUtil.delete(m.getT()))
				.build();
	}

	// ---------------------------------------------------------------- suppression

	/**
	 * Supprime un etat inaccessible avec ses transitions sortantes et entrantes.
	 * Les transitions entrantes viennent forcement d'autres etats inaccessibles :
	 * si un etat accessible menait a s, s serait accessible lui aussi.
	 */
	private static void removeState(Automaton a, State s) {
		System.out.println("  [etape 0] etat inaccessible supprime : " + s.getName());
		for (Transition t : new ArrayList<>(a.getTransitions())) {
			if (t.getSourceState() == s || t.getTargetState() == s) {
				EcoreUtil.delete(t);
			}
		}
		for (Tag tag : new ArrayList<>(a.getTags())) {
			if (tag.getFirstState() == s || tag.getSecondState() == s) {
				EcoreUtil.delete(tag);
			}
		}
		EcoreUtil.delete(s);
	}

	// ---------------------------------------------------------------- fusion

	/** Fusionne l'etat drop dans l'etat keep (les deux sont equivalents). */
	private static void merge(Automaton a, State keep, State drop) {
		// 1. les transitions qui arrivaient sur drop arrivent maintenant sur keep
		for (Transition t : new ArrayList<>(a.getTransitions())) {
			if (t.getTargetState() == drop) {
				t.setTargetState(keep);
			}
		}
		// 2. les transitions sortantes de drop sont redondantes avec celles de keep
		for (Transition t : new ArrayList<>(drop.getOutgoingTransitions())) {
			EcoreUtil.delete(t);
		}
		// 3. les Tags qui parlent de drop n'ont plus de sens
		for (Tag tag : new ArrayList<>(a.getTags())) {
			if (tag.getFirstState() == drop || tag.getSecondState() == drop) {
				EcoreUtil.delete(tag);
			}
		}
		// 4. keep herite du statut initial, et prend un nom compose (ex : A_B)
		if (drop.isIsInitial()) {
			keep.setIsInitial(true);
		}
		keep.setName(mergedName(keep.getName(), drop.getName()));
		// 5. suppression de drop
		EcoreUtil.delete(drop);
	}

	/** "A" + "B" -> "A_B" ; "A_C" + "B" -> "A_B_C" (parties triees, comme dans les fichiers attendus). */
	static String mergedName(String n1, String n2) {
		TreeSet<String> parts = new TreeSet<>();
		parts.addAll(Arrays.asList(n1.split("_")));
		parts.addAll(Arrays.asList(n2.split("_")));
		return String.join("_", parts);
	}
}
