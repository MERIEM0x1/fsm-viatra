/**
 * Generated from platform:/resource/fsm_idm.viatra/src/fsm/viatra/queries/FsmValidation.vql
 */
package fsm.viatra.queries.internal;

import fsm.viatra.queries.DuplicateStateName;
import fsm.viatra.queries.DuplicateTransitionName;
import fsm.viatra.queries.IncompleteState;
import fsm.viatra.queries.MultipleInitialStates;
import fsm.viatra.queries.NoFinalState;
import fsm.viatra.queries.NoInitialState;
import fsm.viatra.queries.NonDeterministicState;
import fsm.viatra.queries.TrapState;
import fsm.viatra.queries.UnreachableState;
import org.eclipse.viatra.query.runtime.api.impl.BaseGeneratedPatternGroup;

/**
 * A pattern group formed of all patterns defined in FsmValidation.vql.
 * 
 * <p>A private group that includes private patterns as well. Only intended use case is for pattern testing.
 * 
 * <p> From package fsm.viatra.queries, the group contains the definition of the following patterns: <ul>
 * <li>initialState</li>
 * <li>finalState</li>
 * <li>edge</li>
 * <li>reachableFromInitial</li>
 * <li>outgoing</li>
 * <li>noInitialState</li>
 * <li>multipleInitialStates</li>
 * <li>noFinalState</li>
 * <li>duplicateStateName</li>
 * <li>duplicateTransitionName</li>
 * <li>unreachableState</li>
 * <li>nonDeterministicState</li>
 * <li>incompleteState</li>
 * <li>trapState</li>
 * <li>canReachFinal</li>
 * </ul>
 * 
 * @see IQueryGroup
 * 
 */
@SuppressWarnings("all")
public final class FsmValidationAll extends BaseGeneratedPatternGroup {
  /**
   * Access the pattern group.
   * 
   * @return the singleton instance of the group
   * @throws ViatraQueryRuntimeException if there was an error loading the generated code of pattern specifications
   * 
   */
  public static FsmValidationAll instance() {
    if (INSTANCE == null) {
        INSTANCE = new FsmValidationAll();
    }
    return INSTANCE;
  }

  private static FsmValidationAll INSTANCE;

  private FsmValidationAll() {
    querySpecifications.add(InitialState.instance());
    querySpecifications.add(FinalState.instance());
    querySpecifications.add(Edge.instance());
    querySpecifications.add(ReachableFromInitial.instance());
    querySpecifications.add(Outgoing.instance());
    querySpecifications.add(NoInitialState.instance());
    querySpecifications.add(MultipleInitialStates.instance());
    querySpecifications.add(NoFinalState.instance());
    querySpecifications.add(DuplicateStateName.instance());
    querySpecifications.add(DuplicateTransitionName.instance());
    querySpecifications.add(UnreachableState.instance());
    querySpecifications.add(NonDeterministicState.instance());
    querySpecifications.add(IncompleteState.instance());
    querySpecifications.add(TrapState.instance());
    querySpecifications.add(CanReachFinal.instance());
  }
}
