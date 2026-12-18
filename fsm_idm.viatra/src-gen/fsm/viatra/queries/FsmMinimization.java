/**
 * Generated from platform:/resource/fsm_idm.viatra/src/fsm/viatra/queries/FsmMinimization.vql
 */
package fsm.viatra.queries;

import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine;
import org.eclipse.viatra.query.runtime.api.impl.BaseGeneratedPatternGroup;

/**
 * A pattern group formed of all public patterns defined in FsmMinimization.vql.
 * 
 * <p>Use the static instance as any {@link interface org.eclipse.viatra.query.runtime.api.IQueryGroup}, to conveniently prepare
 * a VIATRA Query engine for matching all patterns originally defined in file FsmMinimization.vql,
 * in order to achieve better performance than one-by-one on-demand matcher initialization.
 * 
 * <p> From package fsm.viatra.queries, the group contains the definition of the following patterns: <ul>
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
public final class FsmMinimization extends BaseGeneratedPatternGroup {
  /**
   * Access the pattern group.
   * 
   * @return the singleton instance of the group
   * @throws ViatraQueryRuntimeException if there was an error loading the generated code of pattern specifications
   * 
   */
  public static FsmMinimization instance() {
    if (INSTANCE == null) {
        INSTANCE = new FsmMinimization();
    }
    return INSTANCE;
  }

  private static FsmMinimization INSTANCE;

  private FsmMinimization() {
    querySpecifications.add(UnreachableToRemove.instance());
    querySpecifications.add(UntaggedPair.instance());
    querySpecifications.add(DistinguishableByFinality.instance());
    querySpecifications.add(DistinguishableBySuccessor.instance());
    querySpecifications.add(EquivalentPair.instance());
    querySpecifications.add(MergeCandidate.instance());
    querySpecifications.add(RemainingTag.instance());
  }

  public UnreachableToRemove getUnreachableToRemove() {
    return UnreachableToRemove.instance();
  }

  public UnreachableToRemove.Matcher getUnreachableToRemove(final ViatraQueryEngine engine) {
    return UnreachableToRemove.Matcher.on(engine);
  }

  public UntaggedPair getUntaggedPair() {
    return UntaggedPair.instance();
  }

  public UntaggedPair.Matcher getUntaggedPair(final ViatraQueryEngine engine) {
    return UntaggedPair.Matcher.on(engine);
  }

  public DistinguishableByFinality getDistinguishableByFinality() {
    return DistinguishableByFinality.instance();
  }

  public DistinguishableByFinality.Matcher getDistinguishableByFinality(final ViatraQueryEngine engine) {
    return DistinguishableByFinality.Matcher.on(engine);
  }

  public DistinguishableBySuccessor getDistinguishableBySuccessor() {
    return DistinguishableBySuccessor.instance();
  }

  public DistinguishableBySuccessor.Matcher getDistinguishableBySuccessor(final ViatraQueryEngine engine) {
    return DistinguishableBySuccessor.Matcher.on(engine);
  }

  public EquivalentPair getEquivalentPair() {
    return EquivalentPair.instance();
  }

  public EquivalentPair.Matcher getEquivalentPair(final ViatraQueryEngine engine) {
    return EquivalentPair.Matcher.on(engine);
  }

  public MergeCandidate getMergeCandidate() {
    return MergeCandidate.instance();
  }

  public MergeCandidate.Matcher getMergeCandidate(final ViatraQueryEngine engine) {
    return MergeCandidate.Matcher.on(engine);
  }

  public RemainingTag getRemainingTag() {
    return RemainingTag.instance();
  }

  public RemainingTag.Matcher getRemainingTag(final ViatraQueryEngine engine) {
    return RemainingTag.Matcher.on(engine);
  }
}
