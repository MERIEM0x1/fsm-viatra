/**
 * Generated from platform:/resource/fsm_idm.viatra/src/fsm/viatra/queries/FsmMinimization.vql
 */
package fsm.viatra.queries.internal;

import fsm.viatra.queries.DistinguishableByFinality;
import fsm.viatra.queries.DistinguishableBySuccessor;
import fsm.viatra.queries.EquivalentPair;
import fsm.viatra.queries.MergeCandidate;
import fsm.viatra.queries.RemainingTag;
import fsm.viatra.queries.UnreachableToRemove;
import fsm.viatra.queries.UntaggedPair;
import org.eclipse.viatra.query.runtime.api.impl.BaseGeneratedPatternGroup;

/**
 * A pattern group formed of all patterns defined in FsmMinimization.vql.
 * 
 * <p>A private group that includes private patterns as well. Only intended use case is for pattern testing.
 * 
 * <p> From package fsm.viatra.queries, the group contains the definition of the following patterns: <ul>
 * <li>tagFor</li>
 * <li>successor</li>
 * <li>distinguishedPair</li>
 * <li>minInitialState</li>
 * <li>minEdge</li>
 * <li>minReachable</li>
 * <li>unreachableToRemove</li>
 * <li>untaggedPair</li>
 * <li>distinguishableByFinality</li>
 * <li>distinguishableBySuccessor</li>
 * <li>equivalentPair</li>
 * <li>mergeCandidate</li>
 * <li>remainingTag</li>
 * </ul>
 * 
 * @see IQueryGroup
 * 
 */
@SuppressWarnings("all")
public final class FsmMinimizationAll extends BaseGeneratedPatternGroup {
  /**
   * Access the pattern group.
   * 
   * @return the singleton instance of the group
   * @throws ViatraQueryRuntimeException if there was an error loading the generated code of pattern specifications
   * 
   */
  public static FsmMinimizationAll instance() {
    if (INSTANCE == null) {
        INSTANCE = new FsmMinimizationAll();
    }
    return INSTANCE;
  }

  private static FsmMinimizationAll INSTANCE;

  private FsmMinimizationAll() {
    querySpecifications.add(TagFor.instance());
    querySpecifications.add(Successor.instance());
    querySpecifications.add(DistinguishedPair.instance());
    querySpecifications.add(MinInitialState.instance());
    querySpecifications.add(MinEdge.instance());
    querySpecifications.add(MinReachable.instance());
    querySpecifications.add(UnreachableToRemove.instance());
    querySpecifications.add(UntaggedPair.instance());
    querySpecifications.add(DistinguishableByFinality.instance());
    querySpecifications.add(DistinguishableBySuccessor.instance());
    querySpecifications.add(EquivalentPair.instance());
    querySpecifications.add(MergeCandidate.instance());
    querySpecifications.add(RemainingTag.instance());
  }
}
