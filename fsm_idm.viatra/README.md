# fsm_idm.viatra: VIATRA queries and transformation for the FSM metamodel

This plug-in project adds VIATRA to the FSM project. It does two things:

1. **Validation** (`src/fsm/viatra/queries/FsmValidation.vql`): the OCL invariants of
   `FiniteStateMachine.ecore`, rewritten as VQL graph patterns. Each public pattern describes one kind of violation.
2. **Minimisation** (`FsmMinimization.vql` + `src/fsm/viatra/transformation/FsmMinimizer.java`):
   the same Moore algorithm as `minimize.henshin` (initMarking → markEquivalentStates →
   propagateMarking → mergeStates → cleanup), written as a VIATRA **batch transformation**.
   Each rule pairs a VQL precondition with a Java action.
   VIATRA adds a **step 0, `removeUnreachable`**, that Henshin does not have (see below).

## Files

| File | Role |
|---|---|
| `src/fsm/viatra/queries/FsmValidation.vql` | Validation patterns (one per OCL invariant, plus `trapState`, which is informational) |
| `src/fsm/viatra/queries/FsmMinimization.vql` | Preconditions (left-hand sides) of the minimisation steps (step 0 + the 5 Henshin steps) |
| `src/fsm/viatra/transformation/FsmMinimizer.java` | Batch transformation: rules and the state-merge action |
| `src/fsm/viatra/transformation/ViatraRunner.java` | `main`: load the model → validate → minimise → validate → save → compare with `_attendu` |
| `src-gen/` | Java code that VIATRA generates from the `.vql` files. Never edit it. |

## Setup in Eclipse

1. **Install VIATRA:** *Help → Install New Software…* → update site
   `https://download.eclipse.org/viatra/updates/release/latest`
   Select **VIATRA Query and Transformation SDK** and restart Eclipse.
   (If it refuses to install on Modeling 2025-12, use an Eclipse release that VIATRA supports;
   check the release notes at https://eclipse.dev/viatra/.)
2. *File → Import → Existing Projects into Workspace*, then select the `fsm_idm.viatra` folder.
   `fsm_idm` must be open in the same workspace.
3. Build the project (*Project → Clean*). VIATRA generates the query classes into `src-gen/`
   (`FsmValidation`, `FsmMinimization`, `UntaggedPair`, `MergeCandidate`…) and updates `plugin.xml`.
   Errors in `.java` files before the first generation are expected.

## Running it

*Run As → Java Application* on `ViatraRunner`, with these settings:

- **Arguments → Working directory:** `${workspace_loc:fsm_idm}`
- **Program arguments (examples):**
  - *(none)* → minimises `test-models/exemple_6etats.fsm` and compares the result with `exemple_6etats_minimise_attendu.fsm`
  - `test-models/automate_prof.fsm`
  - `test-models/invalide.fsm --validate-only` → lists the violations
  - `test-models/probleme_inaccessible.fsm` → removes the unreachable states X and Y, then minimises

Expected output for `exemple_6etats`: 6 states → 3 states (`A_B`, `C_D_E`, `F`), followed by
`Comparaison ... : IDENTIQUE`.

## Henshin vs VIATRA (for the report)

| | Henshin | VIATRA |
|---|---|---|
| Rules | Graphical (LHS/RHS diagram) | Textual (VQL) + Java/Xtend action |
| Matching | Searched again at each application | **Incremental** (Rete): matches are updated after every change |
| Control | Units (Sequential, Loop…) | Java code: `fireWhilePossible`, `fireOne`, etc. |
| Validation | Not built in (OCL is used alongside) | Validation queries on the same engine |
| Also offers | Graph-transformation analysis (critical pairs) | Event-driven transformations (react to every model change) |

## Problem solved with VIATRA: unreachable states

Moore's algorithm only gives the **minimal** automaton if every state is reachable from the initial state.

- **Henshin:** a rule matches a pattern of fixed size, so it cannot express "there is a path of any length
  from the initial state to s". `minimize.henshin` therefore keeps unreachable states, without any warning.
  Working around this would need a new `reachable` attribute in the metamodel and an extra marking loop.
- **VIATRA:** reachability is one line, `find minEdge+(i, s)` (transitive closure). The pattern
  `unreachableToRemove` plus the rule `removeUnreachable` (step 0 of `FsmMinimizer`) delete those states
  before minimising.

Test model: `fsm_idm/test-models/probleme_inaccessible.fsm` (X and Y are unreachable).

| | Result |
|---|---|
| Without step 0 (Henshin) | 4 states: `S0_S1`, `S2_S3`, `X`, `Y` (not minimal) |
| With step 0 (VIATRA) | 2 states: `S0_S1` (initial), `S2_S3` (final) |
