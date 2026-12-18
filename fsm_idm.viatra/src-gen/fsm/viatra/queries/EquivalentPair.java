/**
 * Generated from platform:/resource/fsm_idm.viatra/src/fsm/viatra/queries/FsmMinimization.vql
 */
package fsm.viatra.queries;

import FSMPackage.Automaton;
import FSMPackage.State;
import FSMPackage.Tag;
import fsm.viatra.queries.internal.TagFor;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.log4j.Logger;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.viatra.query.runtime.api.IPatternMatch;
import org.eclipse.viatra.query.runtime.api.IQuerySpecification;
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine;
import org.eclipse.viatra.query.runtime.api.impl.BaseGeneratedEMFPQuery;
import org.eclipse.viatra.query.runtime.api.impl.BaseGeneratedEMFQuerySpecification;
import org.eclipse.viatra.query.runtime.api.impl.BaseMatcher;
import org.eclipse.viatra.query.runtime.api.impl.BasePatternMatch;
import org.eclipse.viatra.query.runtime.emf.types.EClassTransitiveInstancesKey;
import org.eclipse.viatra.query.runtime.emf.types.EDataTypeInSlotsKey;
import org.eclipse.viatra.query.runtime.emf.types.EStructuralFeatureInstancesKey;
import org.eclipse.viatra.query.runtime.matchers.backend.QueryEvaluationHint;
import org.eclipse.viatra.query.runtime.matchers.psystem.PBody;
import org.eclipse.viatra.query.runtime.matchers.psystem.PVariable;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.Equality;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.ExportedParameter;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicenumerables.ConstantValue;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicenumerables.PositivePatternCall;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicenumerables.TypeConstraint;
import org.eclipse.viatra.query.runtime.matchers.psystem.queries.PParameter;
import org.eclipse.viatra.query.runtime.matchers.psystem.queries.PParameterDirection;
import org.eclipse.viatra.query.runtime.matchers.psystem.queries.PVisibility;
import org.eclipse.viatra.query.runtime.matchers.tuple.Tuple;
import org.eclipse.viatra.query.runtime.matchers.tuple.Tuples;
import org.eclipse.viatra.query.runtime.util.ViatraQueryLoggingUtil;

/**
 * A pattern-specific query specification that can instantiate Matcher in a type-safe way.
 * 
 * <p>Original source:
 *         <code><pre>
 *         // ---------- etape 4 : mergeStates ----------
 *         // paire non distinguable = etats equivalents
 *         pattern equivalentPair(a : Automaton, t : Tag, keep : State, drop : State) {
 *         	find tagFor(a, t, keep, drop);
 *         	Tag.distinguished(t, false);
 *         }
 * </pre></code>
 * 
 * @see Matcher
 * @see Match
 * 
 */
@SuppressWarnings("all")
public final class EquivalentPair extends BaseGeneratedEMFQuerySpecification<EquivalentPair.Matcher> {
  /**
   * Pattern-specific match representation of the fsm.viatra.queries.equivalentPair pattern,
   * to be used in conjunction with {@link Matcher}.
   * 
   * <p>Class fields correspond to parameters of the pattern. Fields with value null are considered unassigned.
   * Each instance is a (possibly partial) substitution of pattern parameters,
   * usable to represent a match of the pattern in the result of a query,
   * or to specify the bound (fixed) input parameters when issuing a query.
   * 
   * @see Matcher
   * 
   */
  public static abstract class Match extends BasePatternMatch {
    private Automaton fA;

    private Tag fT;

    private State fKeep;

    private State fDrop;

    private static List<String> parameterNames = makeImmutableList("a", "t", "keep", "drop");

    private Match(final Automaton pA, final Tag pT, final State pKeep, final State pDrop) {
      this.fA = pA;
      this.fT = pT;
      this.fKeep = pKeep;
      this.fDrop = pDrop;
    }

    @Override
    public Object get(final String parameterName) {
      switch(parameterName) {
          case "a": return this.fA;
          case "t": return this.fT;
          case "keep": return this.fKeep;
          case "drop": return this.fDrop;
          default: return null;
      }
    }

    @Override
    public Object get(final int index) {
      switch(index) {
          case 0: return this.fA;
          case 1: return this.fT;
          case 2: return this.fKeep;
          case 3: return this.fDrop;
          default: return null;
      }
    }

    public Automaton getA() {
      return this.fA;
    }

    public Tag getT() {
      return this.fT;
    }

    public State getKeep() {
      return this.fKeep;
    }

    public State getDrop() {
      return this.fDrop;
    }

    @Override
    public boolean set(final String parameterName, final Object newValue) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      if ("a".equals(parameterName) ) {
          this.fA = (Automaton) newValue;
          return true;
      }
      if ("t".equals(parameterName) ) {
          this.fT = (Tag) newValue;
          return true;
      }
      if ("keep".equals(parameterName) ) {
          this.fKeep = (State) newValue;
          return true;
      }
      if ("drop".equals(parameterName) ) {
          this.fDrop = (State) newValue;
          return true;
      }
      return false;
    }

    public void setA(final Automaton pA) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fA = pA;
    }

    public void setT(final Tag pT) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fT = pT;
    }

    public void setKeep(final State pKeep) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fKeep = pKeep;
    }

    public void setDrop(final State pDrop) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fDrop = pDrop;
    }

    @Override
    public String patternName() {
      return "fsm.viatra.queries.equivalentPair";
    }

    @Override
    public List<String> parameterNames() {
      return EquivalentPair.Match.parameterNames;
    }

    @Override
    public Object[] toArray() {
      return new Object[]{fA, fT, fKeep, fDrop};
    }

    @Override
    public EquivalentPair.Match toImmutable() {
      return isMutable() ? newMatch(fA, fT, fKeep, fDrop) : this;
    }

    @Override
    public String prettyPrint() {
      StringBuilder result = new StringBuilder();
      result.append("\"a\"=" + prettyPrintValue(fA) + ", ");
      result.append("\"t\"=" + prettyPrintValue(fT) + ", ");
      result.append("\"keep\"=" + prettyPrintValue(fKeep) + ", ");
      result.append("\"drop\"=" + prettyPrintValue(fDrop));
      return result.toString();
    }

    @Override
    public int hashCode() {
      return Objects.hash(fA, fT, fKeep, fDrop);
    }

    @Override
    public boolean equals(final Object obj) {
      if (this == obj)
          return true;
      if (obj == null) {
          return false;
      }
      if ((obj instanceof EquivalentPair.Match)) {
          EquivalentPair.Match other = (EquivalentPair.Match) obj;
          return Objects.equals(fA, other.fA) && Objects.equals(fT, other.fT) && Objects.equals(fKeep, other.fKeep) && Objects.equals(fDrop, other.fDrop);
      } else {
          // this should be infrequent
          if (!(obj instanceof IPatternMatch)) {
              return false;
          }
          IPatternMatch otherSig  = (IPatternMatch) obj;
          return Objects.equals(specification(), otherSig.specification()) && Arrays.deepEquals(toArray(), otherSig.toArray());
      }
    }

    @Override
    public EquivalentPair specification() {
      return EquivalentPair.instance();
    }

    /**
     * Returns an empty, mutable match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @return the empty match.
     * 
     */
    public static EquivalentPair.Match newEmptyMatch() {
      return new Mutable(null, null, null, null);
    }

    /**
     * Returns a mutable (partial) match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT the fixed value of pattern parameter t, or null if not bound.
     * @param pKeep the fixed value of pattern parameter keep, or null if not bound.
     * @param pDrop the fixed value of pattern parameter drop, or null if not bound.
     * @return the new, mutable (partial) match object.
     * 
     */
    public static EquivalentPair.Match newMutableMatch(final Automaton pA, final Tag pT, final State pKeep, final State pDrop) {
      return new Mutable(pA, pT, pKeep, pDrop);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT the fixed value of pattern parameter t, or null if not bound.
     * @param pKeep the fixed value of pattern parameter keep, or null if not bound.
     * @param pDrop the fixed value of pattern parameter drop, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public static EquivalentPair.Match newMatch(final Automaton pA, final Tag pT, final State pKeep, final State pDrop) {
      return new Immutable(pA, pT, pKeep, pDrop);
    }

    private static final class Mutable extends EquivalentPair.Match {
      Mutable(final Automaton pA, final Tag pT, final State pKeep, final State pDrop) {
        super(pA, pT, pKeep, pDrop);
      }

      @Override
      public boolean isMutable() {
        return true;
      }
    }

    private static final class Immutable extends EquivalentPair.Match {
      Immutable(final Automaton pA, final Tag pT, final State pKeep, final State pDrop) {
        super(pA, pT, pKeep, pDrop);
      }

      @Override
      public boolean isMutable() {
        return false;
      }
    }
  }

  /**
   * Generated pattern matcher API of the fsm.viatra.queries.equivalentPair pattern,
   * providing pattern-specific query methods.
   * 
   * <p>Use the pattern matcher on a given model via {@link #on(ViatraQueryEngine)},
   * e.g. in conjunction with {@link ViatraQueryEngine#on(QueryScope)}.
   * 
   * <p>Matches of the pattern will be represented as {@link Match}.
   * 
   * <p>Original source:
   * <code><pre>
   * // ---------- etape 4 : mergeStates ----------
   * // paire non distinguable = etats equivalents
   * pattern equivalentPair(a : Automaton, t : Tag, keep : State, drop : State) {
   * 	find tagFor(a, t, keep, drop);
   * 	Tag.distinguished(t, false);
   * }
   * </pre></code>
   * 
   * @see Match
   * @see EquivalentPair
   * 
   */
  public static class Matcher extends BaseMatcher<EquivalentPair.Match> {
    /**
     * Initializes the pattern matcher within an existing VIATRA Query engine.
     * If the pattern matcher is already constructed in the engine, only a light-weight reference is returned.
     * 
     * @param engine the existing VIATRA Query engine in which this matcher will be created.
     * @throws ViatraQueryRuntimeException if an error occurs during pattern matcher creation
     * 
     */
    public static EquivalentPair.Matcher on(final ViatraQueryEngine engine) {
      // check if matcher already exists
      Matcher matcher = engine.getExistingMatcher(querySpecification());
      if (matcher == null) {
          matcher = (Matcher)engine.getMatcher(querySpecification());
      }
      return matcher;
    }

    /**
     * @throws ViatraQueryRuntimeException if an error occurs during pattern matcher creation
     * @return an initialized matcher
     * @noreference This method is for internal matcher initialization by the framework, do not call it manually.
     * 
     */
    public static EquivalentPair.Matcher create() {
      return new Matcher();
    }

    private static final int POSITION_A = 0;

    private static final int POSITION_T = 1;

    private static final int POSITION_KEEP = 2;

    private static final int POSITION_DROP = 3;

    private static final Logger LOGGER = ViatraQueryLoggingUtil.getLogger(EquivalentPair.Matcher.class);

    /**
     * Initializes the pattern matcher within an existing VIATRA Query engine.
     * If the pattern matcher is already constructed in the engine, only a light-weight reference is returned.
     * 
     * @param engine the existing VIATRA Query engine in which this matcher will be created.
     * @throws ViatraQueryRuntimeException if an error occurs during pattern matcher creation
     * 
     */
    private Matcher() {
      super(querySpecification());
    }

    /**
     * Returns the set of all matches of the pattern that conform to the given fixed values of some parameters.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT the fixed value of pattern parameter t, or null if not bound.
     * @param pKeep the fixed value of pattern parameter keep, or null if not bound.
     * @param pDrop the fixed value of pattern parameter drop, or null if not bound.
     * @return matches represented as a Match object.
     * 
     */
    public Collection<EquivalentPair.Match> getAllMatches(final Automaton pA, final Tag pT, final State pKeep, final State pDrop) {
      return rawStreamAllMatches(new Object[]{pA, pT, pKeep, pDrop}).collect(Collectors.toSet());
    }

    /**
     * Returns a stream of all matches of the pattern that conform to the given fixed values of some parameters.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT the fixed value of pattern parameter t, or null if not bound.
     * @param pKeep the fixed value of pattern parameter keep, or null if not bound.
     * @param pDrop the fixed value of pattern parameter drop, or null if not bound.
     * @return a stream of matches represented as a Match object.
     * 
     */
    public Stream<EquivalentPair.Match> streamAllMatches(final Automaton pA, final Tag pT, final State pKeep, final State pDrop) {
      return rawStreamAllMatches(new Object[]{pA, pT, pKeep, pDrop});
    }

    /**
     * Returns an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT the fixed value of pattern parameter t, or null if not bound.
     * @param pKeep the fixed value of pattern parameter keep, or null if not bound.
     * @param pDrop the fixed value of pattern parameter drop, or null if not bound.
     * @return a match represented as a Match object, or null if no match is found.
     * 
     */
    public Optional<EquivalentPair.Match> getOneArbitraryMatch(final Automaton pA, final Tag pT, final State pKeep, final State pDrop) {
      return rawGetOneArbitraryMatch(new Object[]{pA, pT, pKeep, pDrop});
    }

    /**
     * Indicates whether the given combination of specified pattern parameters constitute a valid pattern match,
     * under any possible substitution of the unspecified parameters (if any).
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT the fixed value of pattern parameter t, or null if not bound.
     * @param pKeep the fixed value of pattern parameter keep, or null if not bound.
     * @param pDrop the fixed value of pattern parameter drop, or null if not bound.
     * @return true if the input is a valid (partial) match of the pattern.
     * 
     */
    public boolean hasMatch(final Automaton pA, final Tag pT, final State pKeep, final State pDrop) {
      return rawHasMatch(new Object[]{pA, pT, pKeep, pDrop});
    }

    /**
     * Returns the number of all matches of the pattern that conform to the given fixed values of some parameters.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT the fixed value of pattern parameter t, or null if not bound.
     * @param pKeep the fixed value of pattern parameter keep, or null if not bound.
     * @param pDrop the fixed value of pattern parameter drop, or null if not bound.
     * @return the number of pattern matches found.
     * 
     */
    public int countMatches(final Automaton pA, final Tag pT, final State pKeep, final State pDrop) {
      return rawCountMatches(new Object[]{pA, pT, pKeep, pDrop});
    }

    /**
     * Executes the given processor on an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT the fixed value of pattern parameter t, or null if not bound.
     * @param pKeep the fixed value of pattern parameter keep, or null if not bound.
     * @param pDrop the fixed value of pattern parameter drop, or null if not bound.
     * @param processor the action that will process the selected match.
     * @return true if the pattern has at least one match with the given parameter values, false if the processor was not invoked
     * 
     */
    public boolean forOneArbitraryMatch(final Automaton pA, final Tag pT, final State pKeep, final State pDrop, final Consumer<? super EquivalentPair.Match> processor) {
      return rawForOneArbitraryMatch(new Object[]{pA, pT, pKeep, pDrop}, processor);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT the fixed value of pattern parameter t, or null if not bound.
     * @param pKeep the fixed value of pattern parameter keep, or null if not bound.
     * @param pDrop the fixed value of pattern parameter drop, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public EquivalentPair.Match newMatch(final Automaton pA, final Tag pT, final State pKeep, final State pDrop) {
      return EquivalentPair.Match.newMatch(pA, pT, pKeep, pDrop);
    }

    /**
     * Retrieve the set of values that occur in matches for a.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<Automaton> rawStreamAllValuesOfa(final Object[] parameters) {
      return rawStreamAllValues(POSITION_A, parameters).map(Automaton.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for a.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Automaton> getAllValuesOfa() {
      return rawStreamAllValuesOfa(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for a.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<Automaton> streamAllValuesOfa() {
      return rawStreamAllValuesOfa(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for a.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Automaton> streamAllValuesOfa(final EquivalentPair.Match partialMatch) {
      return rawStreamAllValuesOfa(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for a.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Automaton> streamAllValuesOfa(final Tag pT, final State pKeep, final State pDrop) {
      return rawStreamAllValuesOfa(new Object[]{null, pT, pKeep, pDrop});
    }

    /**
     * Retrieve the set of values that occur in matches for a.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Automaton> getAllValuesOfa(final EquivalentPair.Match partialMatch) {
      return rawStreamAllValuesOfa(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for a.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Automaton> getAllValuesOfa(final Tag pT, final State pKeep, final State pDrop) {
      return rawStreamAllValuesOfa(new Object[]{null, pT, pKeep, pDrop}).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for t.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<Tag> rawStreamAllValuesOft(final Object[] parameters) {
      return rawStreamAllValues(POSITION_T, parameters).map(Tag.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for t.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Tag> getAllValuesOft() {
      return rawStreamAllValuesOft(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for t.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<Tag> streamAllValuesOft() {
      return rawStreamAllValuesOft(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for t.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Tag> streamAllValuesOft(final EquivalentPair.Match partialMatch) {
      return rawStreamAllValuesOft(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for t.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Tag> streamAllValuesOft(final Automaton pA, final State pKeep, final State pDrop) {
      return rawStreamAllValuesOft(new Object[]{pA, null, pKeep, pDrop});
    }

    /**
     * Retrieve the set of values that occur in matches for t.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Tag> getAllValuesOft(final EquivalentPair.Match partialMatch) {
      return rawStreamAllValuesOft(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for t.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Tag> getAllValuesOft(final Automaton pA, final State pKeep, final State pDrop) {
      return rawStreamAllValuesOft(new Object[]{pA, null, pKeep, pDrop}).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for keep.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<State> rawStreamAllValuesOfkeep(final Object[] parameters) {
      return rawStreamAllValues(POSITION_KEEP, parameters).map(State.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for keep.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfkeep() {
      return rawStreamAllValuesOfkeep(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for keep.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfkeep() {
      return rawStreamAllValuesOfkeep(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for keep.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfkeep(final EquivalentPair.Match partialMatch) {
      return rawStreamAllValuesOfkeep(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for keep.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfkeep(final Automaton pA, final Tag pT, final State pDrop) {
      return rawStreamAllValuesOfkeep(new Object[]{pA, pT, null, pDrop});
    }

    /**
     * Retrieve the set of values that occur in matches for keep.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfkeep(final EquivalentPair.Match partialMatch) {
      return rawStreamAllValuesOfkeep(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for keep.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfkeep(final Automaton pA, final Tag pT, final State pDrop) {
      return rawStreamAllValuesOfkeep(new Object[]{pA, pT, null, pDrop}).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for drop.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<State> rawStreamAllValuesOfdrop(final Object[] parameters) {
      return rawStreamAllValues(POSITION_DROP, parameters).map(State.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for drop.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfdrop() {
      return rawStreamAllValuesOfdrop(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for drop.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfdrop() {
      return rawStreamAllValuesOfdrop(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for drop.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfdrop(final EquivalentPair.Match partialMatch) {
      return rawStreamAllValuesOfdrop(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for drop.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfdrop(final Automaton pA, final Tag pT, final State pKeep) {
      return rawStreamAllValuesOfdrop(new Object[]{pA, pT, pKeep, null});
    }

    /**
     * Retrieve the set of values that occur in matches for drop.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfdrop(final EquivalentPair.Match partialMatch) {
      return rawStreamAllValuesOfdrop(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for drop.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfdrop(final Automaton pA, final Tag pT, final State pKeep) {
      return rawStreamAllValuesOfdrop(new Object[]{pA, pT, pKeep, null}).collect(Collectors.toSet());
    }

    @Override
    protected EquivalentPair.Match tupleToMatch(final Tuple t) {
      try {
          return EquivalentPair.Match.newMatch((Automaton) t.get(POSITION_A), (Tag) t.get(POSITION_T), (State) t.get(POSITION_KEEP), (State) t.get(POSITION_DROP));
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in tuple not properly typed!",e);
          return null;
      }
    }

    @Override
    protected EquivalentPair.Match arrayToMatch(final Object[] match) {
      try {
          return EquivalentPair.Match.newMatch((Automaton) match[POSITION_A], (Tag) match[POSITION_T], (State) match[POSITION_KEEP], (State) match[POSITION_DROP]);
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in array not properly typed!",e);
          return null;
      }
    }

    @Override
    protected EquivalentPair.Match arrayToMatchMutable(final Object[] match) {
      try {
          return EquivalentPair.Match.newMutableMatch((Automaton) match[POSITION_A], (Tag) match[POSITION_T], (State) match[POSITION_KEEP], (State) match[POSITION_DROP]);
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in array not properly typed!",e);
          return null;
      }
    }

    /**
     * @return the singleton instance of the query specification of this pattern
     * @throws ViatraQueryRuntimeException if the pattern definition could not be loaded
     * 
     */
    public static IQuerySpecification<EquivalentPair.Matcher> querySpecification() {
      return EquivalentPair.instance();
    }
  }

  private EquivalentPair() {
    super(GeneratedPQuery.INSTANCE);
  }

  /**
   * @return the singleton instance of the query specification
   * @throws ViatraQueryRuntimeException if the pattern definition could not be loaded
   * 
   */
  public static EquivalentPair instance() {
    try{
        return LazyHolder.INSTANCE;
    } catch (ExceptionInInitializerError err) {
        throw processInitializerError(err);
    }
  }

  @Override
  protected EquivalentPair.Matcher instantiate(final ViatraQueryEngine engine) {
    return EquivalentPair.Matcher.on(engine);
  }

  @Override
  public EquivalentPair.Matcher instantiate() {
    return EquivalentPair.Matcher.create();
  }

  @Override
  public EquivalentPair.Match newEmptyMatch() {
    return EquivalentPair.Match.newEmptyMatch();
  }

  @Override
  public EquivalentPair.Match newMatch(final Object... parameters) {
    return EquivalentPair.Match.newMatch((Automaton) parameters[0], (Tag) parameters[1], (State) parameters[2], (State) parameters[3]);
  }

  /**
   * Inner class allowing the singleton instance of {@link EquivalentPair} to be created 
   *     <b>not</b> at the class load time of the outer class, 
   *     but rather at the first call to {@link EquivalentPair#instance()}.
   * 
   * <p> This workaround is required e.g. to support recursion.
   * 
   */
  private static class LazyHolder {
    private static final EquivalentPair INSTANCE = new EquivalentPair();

    /**
     * Statically initializes the query specification <b>after</b> the field {@link #INSTANCE} is assigned.
     * This initialization order is required to support indirect recursion.
     * 
     * <p> The static initializer is defined using a helper field to work around limitations of the code generator.
     * 
     */
    private static final Object STATIC_INITIALIZER = ensureInitialized();

    public static Object ensureInitialized() {
      INSTANCE.ensureInitializedInternal();
      return null;
    }
  }

  private static class GeneratedPQuery extends BaseGeneratedEMFPQuery {
    private static final EquivalentPair.GeneratedPQuery INSTANCE = new GeneratedPQuery();

    private final PParameter parameter_a = new PParameter("a", "FSMPackage.Automaton", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "Automaton")), PParameterDirection.INOUT);

    private final PParameter parameter_t = new PParameter("t", "FSMPackage.Tag", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "Tag")), PParameterDirection.INOUT);

    private final PParameter parameter_keep = new PParameter("keep", "FSMPackage.State", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "State")), PParameterDirection.INOUT);

    private final PParameter parameter_drop = new PParameter("drop", "FSMPackage.State", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "State")), PParameterDirection.INOUT);

    private final List<PParameter> parameters = Arrays.asList(parameter_a, parameter_t, parameter_keep, parameter_drop);

    private GeneratedPQuery() {
      super(PVisibility.PUBLIC);
    }

    @Override
    public String getFullyQualifiedName() {
      return "fsm.viatra.queries.equivalentPair";
    }

    @Override
    public List<String> getParameterNames() {
      return Arrays.asList("a","t","keep","drop");
    }

    @Override
    public List<PParameter> getParameters() {
      return parameters;
    }

    @Override
    public Set<PBody> doGetContainedBodies() {
      setEvaluationHints(new QueryEvaluationHint(null, QueryEvaluationHint.BackendRequirement.UNSPECIFIED));
      Set<PBody> bodies = new LinkedHashSet<>();
      {
          PBody body = new PBody(this);
          PVariable var_a = body.getOrCreateVariableByName("a");
          PVariable var_t = body.getOrCreateVariableByName("t");
          PVariable var_keep = body.getOrCreateVariableByName("keep");
          PVariable var_drop = body.getOrCreateVariableByName("drop");
          new TypeConstraint(body, Tuples.flatTupleOf(var_a), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Automaton")));
          new TypeConstraint(body, Tuples.flatTupleOf(var_t), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Tag")));
          new TypeConstraint(body, Tuples.flatTupleOf(var_keep), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "State")));
          new TypeConstraint(body, Tuples.flatTupleOf(var_drop), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "State")));
          body.setSymbolicParameters(Arrays.<ExportedParameter>asList(
             new ExportedParameter(body, var_a, parameter_a),
             new ExportedParameter(body, var_t, parameter_t),
             new ExportedParameter(body, var_keep, parameter_keep),
             new ExportedParameter(body, var_drop, parameter_drop)
          ));
          // 	find tagFor(a, t, keep, drop)
          new PositivePatternCall(body, Tuples.flatTupleOf(var_a, var_t, var_keep, var_drop), TagFor.instance().getInternalQueryRepresentation());
          // 	Tag.distinguished(t, false)
          PVariable var__virtual_0_ = body.getOrCreateVariableByName(".virtual{0}");
          new ConstantValue(body, var__virtual_0_, false);
          new TypeConstraint(body, Tuples.flatTupleOf(var_t), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Tag")));
          PVariable var__virtual_1_ = body.getOrCreateVariableByName(".virtual{1}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_t, var__virtual_1_), new EStructuralFeatureInstancesKey(getFeatureLiteral("http://www.example.org/fsm", "Tag", "distinguished")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_1_), new EDataTypeInSlotsKey((EDataType)getClassifierLiteral("http://www.eclipse.org/emf/2002/Ecore", "EBoolean")));
          new Equality(body, var__virtual_1_, var__virtual_0_);
          bodies.add(body);
      }
      return bodies;
    }
  }

  private static boolean evaluateExpression_1_1() {
    return false;
  }
}
