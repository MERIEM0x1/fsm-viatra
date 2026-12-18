/**
 * Generated from platform:/resource/fsm_idm.viatra/src/fsm/viatra/queries/FsmValidation.vql
 */
package fsm.viatra.queries;

import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine;
import org.eclipse.viatra.query.runtime.api.impl.BaseGeneratedPatternGroup;

/**
 * A pattern group formed of all public patterns defined in FsmValidation.vql.
 * 
 * <p>Use the static instance as any {@link interface org.eclipse.viatra.query.runtime.api.IQueryGroup}, to conveniently prepare
 * a VIATRA Query engine for matching all patterns originally defined in file FsmValidation.vql,
 * in order to achieve better performance than one-by-one on-demand matcher initialization.
 * 
 * <p> From package fsm.viatra.queries, the group contains the definition of the following patterns: <ul>
 * <li>noInitialState</li>
 * <li>multipleInitialStates</li>
 * <li>noFinalState</li>
 * <li>duplicateStateName</li>
 * <li>duplicateTransitionName</li>
 * <li>unreachableState</li>
 * <li>nonDeterministicState</li>
 * <li>incompleteState</li>
 * <li>trapState</li>
 * </ul>
 * 
 * @see IQueryGroup
 * 
 */
@SuppressWarnings("all")
public final class FsmValidation extends BaseGeneratedPatternGroup {
  /**
   * Access the pattern group.
   * 
   * @return the singleton instance of the group
   * @throws ViatraQueryRuntimeException if there was an error loading the generated code of pattern specifications
   * 
   */
  public static FsmValidation instance() {
    if (INSTANCE == null) {
        INSTANCE = new FsmValidation();
    }
    return INSTANCE;
  }

  private static FsmValidation INSTANCE;

  private FsmValidation() {
    querySpecifications.add(NoInitialState.instance());
    querySpecifications.add(MultipleInitialStates.instance());
    querySpecifications.add(NoFinalState.instance());
    querySpecifications.add(DuplicateStateName.instance());
    querySpecifications.add(DuplicateTransitionName.instance());
    querySpecifications.add(UnreachableState.instance());
    querySpecifications.add(NonDeterministicState.instance());
    querySpecifications.add(IncompleteState.instance());
    querySpecifications.add(TrapState.instance());
  }

  public NoInitialState getNoInitialState() {
    return NoInitialState.instance();
  }

  public NoInitialState.Matcher getNoInitialState(final ViatraQueryEngine engine) {
    return NoInitialState.Matcher.on(engine);
  }

  public MultipleInitialStates getMultipleInitialStates() {
    return MultipleInitialStates.instance();
  }

  public MultipleInitialStates.Matcher getMultipleInitialStates(final ViatraQueryEngine engine) {
    return MultipleInitialStates.Matcher.on(engine);
  }

  public NoFinalState getNoFinalState() {
    return NoFinalState.instance();
  }

  public NoFinalState.Matcher getNoFinalState(final ViatraQueryEngine engine) {
    return NoFinalState.Matcher.on(engine);
  }

  public DuplicateStateName getDuplicateStateName() {
    return DuplicateStateName.instance();
  }

  public DuplicateStateName.Matcher getDuplicateStateName(final ViatraQueryEngine engine) {
    return DuplicateStateName.Matcher.on(engine);
  }

  public DuplicateTransitionName getDuplicateTransitionName() {
    return DuplicateTransitionName.instance();
  }

  public DuplicateTransitionName.Matcher getDuplicateTransitionName(final ViatraQueryEngine engine) {
    return DuplicateTransitionName.Matcher.on(engine);
  }

  public UnreachableState getUnreachableState() {
    return UnreachableState.instance();
  }

  public UnreachableState.Matcher getUnreachableState(final ViatraQueryEngine engine) {
    return UnreachableState.Matcher.on(engine);
  }

  public NonDeterministicState getNonDeterministicState() {
    return NonDeterministicState.instance();
  }

  public NonDeterministicState.Matcher getNonDeterministicState(final ViatraQueryEngine engine) {
    return NonDeterministicState.Matcher.on(engine);
  }

  public IncompleteState getIncompleteState() {
    return IncompleteState.instance();
  }

  public IncompleteState.Matcher getIncompleteState(final ViatraQueryEngine engine) {
    return IncompleteState.Matcher.on(engine);
  }

  public TrapState getTrapState() {
    return TrapState.instance();
  }

  public TrapState.Matcher getTrapState(final ViatraQueryEngine engine) {
    return TrapState.Matcher.on(engine);
  }
}
