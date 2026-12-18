# FSM Minimisation: Henshin vs VIATRA

Model-driven engineering project (IDM). It defines a **finite state machine (FSM) metamodel** with EMF and implements **minimisation of automata** (Moore's algorithm) by model transformation, first with **Henshin** (graphical rules) and then with **VIATRA** (incremental queries + Java actions). The VIATRA version also validates models and removes unreachable states, which the Henshin version cannot express.

## Repository structure

| Folder | Content |
|---|---|
| `fsm_idm/` | FSM metamodel (`FiniteStateMachine.ecore`, `.genmodel`, `.aird` diagrams), Henshin rules (`minimize.henshin`) and test models in `test-models/` (`.fsm` files, expected results, step-by-step outputs in `etapes/`) |
| `fsm_idm.edit/`, `fsm_idm.editor/`, `fsm_idm.tests/` | EMF-generated edit plug-in, tree editor and unit tests |
| `fsm_idm.viatra/` | VIATRA validation patterns (`FsmValidation.vql`), minimisation patterns (`FsmMinimization.vql`), the batch transformation `FsmMinimizer.java` and the launcher `ViatraRunner.java` (see its own README for details) |
| `outils/` | `henshin_fsm.py` (generates `minimize.henshin` and simulates the rules without Eclipse) and `MinimizeRunner.java` (runs the Henshin unit from Java) |
| `presentation/` | Project slides (`Presentation_VIATRA.pptx`) |

## Metamodel

`Automaton` (states, transitions, tags) contains `State` (name, `isInitial`, `isFinal`, outgoing transitions) and `Transition` (name, guard, source and target state). OCL invariants are defined on the metamodel and rewritten as VIATRA validation queries.

## Minimisation steps

`initMarking → markEquivalentStates → propagateMarking → mergeStates → cleanup`

The VIATRA version adds a **step 0, `removeUnreachable`**: Moore's algorithm only yields the minimal automaton when every state is reachable, and a fixed-size Henshin pattern cannot express "a path of any length from the initial state". With VIATRA it is a transitive closure in one line.

| Test model | Henshin | VIATRA |
|---|---|---|
| `exemple_6etats.fsm` | 6 → 3 states | 6 → 3 states |
| `probleme_inaccessible.fsm` | 4 states (not minimal) | 2 states |

## Requirements

- Eclipse Modeling Tools with **EMF**, **Henshin** and the **VIATRA Query and Transformation SDK** (update site: `https://download.eclipse.org/viatra/updates/release/latest`)
- Java 17 or later
- Python 3 (only for `outils/henshin_fsm.py`)

## Getting started

1. In Eclipse: *File → Import → Existing Projects into Workspace*, select this folder and import all projects (`fsm_idm`, `.edit`, `.editor`, `.tests`, `.viatra`).
2. Clean the build (*Project → Clean*) so VIATRA regenerates the query classes in `fsm_idm.viatra/src-gen`.
3. Run `fsm.viatra.transformation.ViatraRunner` as a Java Application with the working directory `${workspace_loc:fsm_idm}`. Example arguments:
   - none: minimises `test-models/exemple_6etats.fsm` and compares it with the expected result
   - `test-models/invalide.fsm --validate-only`: lists the OCL violations
   - `test-models/probleme_inaccessible.fsm`: removes unreachable states, then minimises

To simulate the Henshin rules without Eclipse:
```
cd outils
python henshin_fsm.py run ../fsm_idm/test-models/exemple_6etats.fsm out.fsm
python henshin_fsm.py check ../fsm_idm/test-models/exemple_6etats.fsm
```

## Authors

Project by: _to be completed_
