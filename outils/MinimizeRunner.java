package fsm.henshin;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.henshin.interpreter.Engine;
import org.eclipse.emf.henshin.interpreter.EGraph;
import org.eclipse.emf.henshin.interpreter.UnitApplication;
import org.eclipse.emf.henshin.interpreter.impl.EGraphImpl;
import org.eclipse.emf.henshin.interpreter.impl.EngineImpl;
import org.eclipse.emf.henshin.interpreter.impl.UnitApplicationImpl;
import org.eclipse.emf.henshin.model.Module;
import org.eclipse.emf.henshin.model.resource.HenshinResourceSet;

import FSMPackage.FSMPackagePackage;

/**
 * Execute l'unite "Minimize" de minimize.henshin sur un automate .fsm.
 *
 * A placer dans un plug-in Java dont le MANIFEST.MF contient :
 *   Require-Bundle: fsm_idm, org.eclipse.emf.henshin.model, org.eclipse.emf.henshin.interpreter
 * Lancer en "Java Application" avec comme repertoire de travail le dossier du projet fsm_idm.
 */
public class MinimizeRunner {

	public static void main(String[] args) {
		String in = args.length > 0 ? args[0] : "test-models/automate_prof.fsm";
		String out = args.length > 1 ? args[1] : in.replace(".fsm", "_minimise.fsm");

		FSMPackagePackage.eINSTANCE.eClass(); // enregistre le metamodele
		HenshinResourceSet rs = new HenshinResourceSet(".");
		rs.registerXMIResourceFactories("fsm");

		Module module = rs.getModule("minimize.henshin", false);
		Resource model = rs.getResource(in);
		EObject automaton = model.getContents().get(0);

		Engine engine = new EngineImpl();
		EGraph graph = new EGraphImpl(automaton);
		UnitApplication app = new UnitApplicationImpl(engine, graph, module.getUnit("Minimize"), null);

		if (!app.execute(null)) {
			throw new RuntimeException("Echec de l'unite Minimize");
		}
		rs.saveEObject(graph.getRoots().get(0), out);
		System.out.println("Automate minimise ecrit dans " + out);
	}
}
