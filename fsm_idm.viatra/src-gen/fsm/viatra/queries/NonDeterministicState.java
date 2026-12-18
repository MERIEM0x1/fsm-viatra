/**
 * Generated from platform:/resource/fsm_idm.viatra/src/fsm/viatra/queries/FsmValidation.vql
 */
package fsm.viatra.queries;

import FSMPackage.State;
import FSMPackage.Transition;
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
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.Inequality;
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
 *         // OCL DeterministicTransitions : deux transitions sortantes avec la meme garde
 *         pattern nonDeterministicState(s : State, t1 : Transition, t2 : Transition) {
 *         	State.outgoingTransitions(s, t1);
 *         	State.outgoingTransitions(s, t2);
 *         	t1 != t2;
 *         	Transition.garde(t1, g);
 *         	Transition.garde(t2, g);
 *         }
 * </pre></code>
 * 
 * @see Matcher
 * @see Match
 * 
 */
@SuppressWarnings("all")
public final class NonDeterministicState extends BaseGeneratedEMFQuerySpecification<NonDeterministicState.Matcher> {
  /**
   * Pattern-specific match representation of the fsm.viatra.queries.nonDeterministicState pattern,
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
    private State fS;

    private Transition fT1;

    private Transition fT2;

    private static List<String> parameterNames = makeImmutableList("s", "t1", "t2");

    private Match(final State pS, final Transition pT1, final Transition pT2) {
      this.fS = pS;
      this.fT1 = pT1;
      this.fT2 = pT2;
    }

    @Override
    public Object get(final String parameterName) {
      switch(parameterName) {
          case "s": return this.fS;
          case "t1": return this.fT1;
          case "t2": return this.fT2;
          default: return null;
      }
    }

    @Override
    public Object get(final int index) {
      switch(index) {
          case 0: return this.fS;
          case 1: return this.fT1;
          case 2: return this.fT2;
          default: return null;
      }
    }

    public State getS() {
      return this.fS;
    }

    public Transition getT1() {
      return this.fT1;
    }

    public Transition getT2() {
      return this.fT2;
    }

    @Override
    public boolean set(final String parameterName, final Object newValue) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      if ("s".equals(parameterName) ) {
          this.fS = (State) newValue;
          return true;
      }
      if ("t1".equals(parameterName) ) {
          this.fT1 = (Transition) newValue;
          return true;
      }
      if ("t2".equals(parameterName) ) {
          this.fT2 = (Transition) newValue;
          return true;
      }
      return false;
    }

    public void setS(final State pS) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fS = pS;
    }

    public void setT1(final Transition pT1) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fT1 = pT1;
    }

    public void setT2(final Transition pT2) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fT2 = pT2;
    }

    @Override
    public String patternName() {
      return "fsm.viatra.queries.nonDeterministicState";
    }

    @Override
    public List<String> parameterNames() {
      return NonDeterministicState.Match.parameterNames;
    }

    @Override
    public Object[] toArray() {
      return new Object[]{fS, fT1, fT2};
    }

    @Override
    public NonDeterministicState.Match toImmutable() {
      return isMutable() ? newMatch(fS, fT1, fT2) : this;
    }

    @Override
    public String prettyPrint() {
      StringBuilder result = new StringBuilder();
      result.append("\"s\"=" + prettyPrintValue(fS) + ", ");
      result.append("\"t1\"=" + prettyPrintValue(fT1) + ", ");
      result.append("\"t2\"=" + prettyPrintValue(fT2));
      return result.toString();
    }

    @Override
    public int hashCode() {
      return Objects.hash(fS, fT1, fT2);
    }

    @Override
    public boolean equals(final Object obj) {
      if (this == obj)
          return true;
      if (obj == null) {
          return false;
      }
      if ((obj instanceof NonDeterministicState.Match)) {
          NonDeterministicState.Match other = (NonDeterministicState.Match) obj;
          return Objects.equals(fS, other.fS) && Objects.equals(fT1, other.fT1) && Objects.equals(fT2, other.fT2);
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
    public NonDeterministicState specification() {
      return NonDeterministicState.instance();
    }

    /**
     * Returns an empty, mutable match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @return the empty match.
     * 
     */
    public static NonDeterministicState.Match newEmptyMatch() {
      return new Mutable(null, null, null);
    }

    /**
     * Returns a mutable (partial) match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @return the new, mutable (partial) match object.
     * 
     */
    public static NonDeterministicState.Match newMutableMatch(final State pS, final Transition pT1, final Transition pT2) {
      return new Mutable(pS, pT1, pT2);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public static NonDeterministicState.Match newMatch(final State pS, final Transition pT1, final Transition pT2) {
      return new Immutable(pS, pT1, pT2);
    }

    private static final class Mutable extends NonDeterministicState.Match {
      Mutable(final State pS, final Transition pT1, final Transition pT2) {
        super(pS, pT1, pT2);
      }

      @Override
      public boolean isMutable() {
        return true;
      }
    }

    private static final class Immutable extends NonDeterministicState.Match {
      Immutable(final State pS, final Transition pT1, final Transition pT2) {
        super(pS, pT1, pT2);
      }

      @Override
      public boolean isMutable() {
        return false;
      }
    }
  }

  /**
   * Generated pattern matcher API of the fsm.viatra.queries.nonDeterministicState pattern,
   * providing pattern-specific query methods.
   * 
   * <p>Use the pattern matcher on a given model via {@link #on(ViatraQueryEngine)},
   * e.g. in conjunction with {@link ViatraQueryEngine#on(QueryScope)}.
   * 
   * <p>Matches of the pattern will be represented as {@link Match}.
   * 
   * <p>Original source:
   * <code><pre>
   * // OCL DeterministicTransitions : deux transitions sortantes avec la meme garde
   * pattern nonDeterministicState(s : State, t1 : Transition, t2 : Transition) {
   * 	State.outgoingTransitions(s, t1);
   * 	State.outgoingTransitions(s, t2);
   * 	t1 != t2;
   * 	Transition.garde(t1, g);
   * 	Transition.garde(t2, g);
   * }
   * </pre></code>
   * 
   * @see Match
   * @see NonDeterministicState
   * 
   */
  public static class Matcher extends BaseMatcher<NonDeterministicState.Match> {
    /**
     * Initializes the pattern matcher within an existing VIATRA Query engine.
     * If the pattern matcher is already constructed in the engine, only a light-weight reference is returned.
     * 
     * @param engine the existing VIATRA Query engine in which this matcher will be created.
     * @throws ViatraQueryRuntimeException if an error occurs during pattern matcher creation
     * 
     */
    public static NonDeterministicState.Matcher on(final ViatraQueryEngine engine) {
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
    public static NonDeterministicState.Matcher create() {
      return new Matcher();
    }

    private static final int POSITION_S = 0;

    private static final int POSITION_T1 = 1;

    private static final int POSITION_T2 = 2;

    private static final Logger LOGGER = ViatraQueryLoggingUtil.getLogger(NonDeterministicState.Matcher.class);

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
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @return matches represented as a Match object.
     * 
     */
    public Collection<NonDeterministicState.Match> getAllMatches(final State pS, final Transition pT1, final Transition pT2) {
      return rawStreamAllMatches(new Object[]{pS, pT1, pT2}).collect(Collectors.toSet());
    }

    /**
     * Returns a stream of all matches of the pattern that conform to the given fixed values of some parameters.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @return a stream of matches represented as a Match object.
     * 
     */
    public Stream<NonDeterministicState.Match> streamAllMatches(final State pS, final Transition pT1, final Transition pT2) {
      return rawStreamAllMatches(new Object[]{pS, pT1, pT2});
    }

    /**
     * Returns an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @return a match represented as a Match object, or null if no match is found.
     * 
     */
    public Optional<NonDeterministicState.Match> getOneArbitraryMatch(final State pS, final Transition pT1, final Transition pT2) {
      return rawGetOneArbitraryMatch(new Object[]{pS, pT1, pT2});
    }

    /**
     * Indicates whether the given combination of specified pattern parameters constitute a valid pattern match,
     * under any possible substitution of the unspecified parameters (if any).
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @return true if the input is a valid (partial) match of the pattern.
     * 
     */
    public boolean hasMatch(final State pS, final Transition pT1, final Transition pT2) {
      return rawHasMatch(new Object[]{pS, pT1, pT2});
    }

    /**
     * Returns the number of all matches of the pattern that conform to the given fixed values of some parameters.
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @return the number of pattern matches found.
     * 
     */
    public int countMatches(final State pS, final Transition pT1, final Transition pT2) {
      return rawCountMatches(new Object[]{pS, pT1, pT2});
    }

    /**
     * Executes the given processor on an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @param processor the action that will process the selected match.
     * @return true if the pattern has at least one match with the given parameter values, false if the processor was not invoked
     * 
     */
    public boolean forOneArbitraryMatch(final State pS, final Transition pT1, final Transition pT2, final Consumer<? super NonDeterministicState.Match> processor) {
      return rawForOneArbitraryMatch(new Object[]{pS, pT1, pT2}, processor);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public NonDeterministicState.Match newMatch(final State pS, final Transition pT1, final Transition pT2) {
      return NonDeterministicState.Match.newMatch(pS, pT1, pT2);
    }

    /**
     * Retrieve the set of values that occur in matches for s.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<State> rawStreamAllValuesOfs(final Object[] parameters) {
      return rawStreamAllValues(POSITION_S, parameters).map(State.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for s.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfs() {
      return rawStreamAllValuesOfs(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for s.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfs() {
      return rawStreamAllValuesOfs(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for s.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfs(final NonDeterministicState.Match partialMatch) {
      return rawStreamAllValuesOfs(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for s.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfs(final Transition pT1, final Transition pT2) {
      return rawStreamAllValuesOfs(new Object[]{null, pT1, pT2});
    }

    /**
     * Retrieve the set of values that occur in matches for s.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfs(final NonDeterministicState.Match partialMatch) {
      return rawStreamAllValuesOfs(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for s.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfs(final Transition pT1, final Transition pT2) {
      return rawStreamAllValuesOfs(new Object[]{null, pT1, pT2}).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for t1.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<Transition> rawStreamAllValuesOft1(final Object[] parameters) {
      return rawStreamAllValues(POSITION_T1, parameters).map(Transition.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for t1.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Transition> getAllValuesOft1() {
      return rawStreamAllValuesOft1(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for t1.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<Transition> streamAllValuesOft1() {
      return rawStreamAllValuesOft1(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for t1.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Transition> streamAllValuesOft1(final NonDeterministicState.Match partialMatch) {
      return rawStreamAllValuesOft1(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for t1.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Transition> streamAllValuesOft1(final State pS, final Transition pT2) {
      return rawStreamAllValuesOft1(new Object[]{pS, null, pT2});
    }

    /**
     * Retrieve the set of values that occur in matches for t1.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Transition> getAllValuesOft1(final NonDeterministicState.Match partialMatch) {
      return rawStreamAllValuesOft1(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for t1.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Transition> getAllValuesOft1(final State pS, final Transition pT2) {
      return rawStreamAllValuesOft1(new Object[]{pS, null, pT2}).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for t2.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<Transition> rawStreamAllValuesOft2(final Object[] parameters) {
      return rawStreamAllValues(POSITION_T2, parameters).map(Transition.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for t2.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Transition> getAllValuesOft2() {
      return rawStreamAllValuesOft2(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for t2.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<Transition> streamAllValuesOft2() {
      return rawStreamAllValuesOft2(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for t2.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Transition> streamAllValuesOft2(final NonDeterministicState.Match partialMatch) {
      return rawStreamAllValuesOft2(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for t2.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Transition> streamAllValuesOft2(final State pS, final Transition pT1) {
      return rawStreamAllValuesOft2(new Object[]{pS, pT1, null});
    }

    /**
     * Retrieve the set of values that occur in matches for t2.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Transition> getAllValuesOft2(final NonDeterministicState.Match partialMatch) {
      return rawStreamAllValuesOft2(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for t2.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Transition> getAllValuesOft2(final State pS, final Transition pT1) {
      return rawStreamAllValuesOft2(new Object[]{pS, pT1, null}).collect(Collectors.toSet());
    }

    @Override
    protected NonDeterministicState.Match tupleToMatch(final Tuple t) {
      try {
          return NonDeterministicState.Match.newMatch((State) t.get(POSITION_S), (Transition) t.get(POSITION_T1), (Transition) t.get(POSITION_T2));
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in tuple not properly typed!",e);
          return null;
      }
    }

    @Override
    protected NonDeterministicState.Match arrayToMatch(final Object[] match) {
      try {
          return NonDeterministicState.Match.newMatch((State) match[POSITION_S], (Transition) match[POSITION_T1], (Transition) match[POSITION_T2]);
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in array not properly typed!",e);
          return null;
      }
    }

    @Override
    protected NonDeterministicState.Match arrayToMatchMutable(final Object[] match) {
      try {
          return NonDeterministicState.Match.newMutableMatch((State) match[POSITION_S], (Transition) match[POSITION_T1], (Transition) match[POSITION_T2]);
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
    public static IQuerySpecification<NonDeterministicState.Matcher> querySpecification() {
      return NonDeterministicState.instance();
    }
  }

  private NonDeterministicState() {
    super(GeneratedPQuery.INSTANCE);
  }

  /**
   * @return the singleton instance of the query specification
   * @throws ViatraQueryRuntimeException if the pattern definition could not be loaded
   * 
   */
  public static NonDeterministicState instance() {
    try{
        return LazyHolder.INSTANCE;
    } catch (ExceptionInInitializerError err) {
        throw processInitializerError(err);
    }
  }

  @Override
  protected NonDeterministicState.Matcher instantiate(final ViatraQueryEngine engine) {
    return NonDeterministicState.Matcher.on(engine);
  }

  @Override
  public NonDeterministicState.Matcher instantiate() {
    return NonDeterministicState.Matcher.create();
  }

  @Override
  public NonDeterministicState.Match newEmptyMatch() {
    return NonDeterministicState.Match.newEmptyMatch();
  }

  @Override
  public NonDeterministicState.Match newMatch(final Object... parameters) {
    return NonDeterministicState.Match.newMatch((State) parameters[0], (Transition) parameters[1], (Transition) parameters[2]);
  }

  /**
   * Inner class allowing the singleton instance of {@link NonDeterministicState} to be created 
   *     <b>not</b> at the class load time of the outer class, 
   *     but rather at the first call to {@link NonDeterministicState#instance()}.
   * 
   * <p> This workaround is required e.g. to support recursion.
   * 
   */
  private static class LazyHolder {
    private static final NonDeterministicState INSTANCE = new NonDeterministicState();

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
    private static final NonDeterministicState.GeneratedPQuery INSTANCE = new GeneratedPQuery();

    private final PParameter parameter_s = new PParameter("s", "FSMPackage.State", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "State")), PParameterDirection.INOUT);

    private final PParameter parameter_t1 = new PParameter("t1", "FSMPackage.Transition", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "Transition")), PParameterDirection.INOUT);

    private final PParameter parameter_t2 = new PParameter("t2", "FSMPackage.Transition", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "Transition")), PParameterDirection.INOUT);

    private final List<PParameter> parameters = Arrays.asList(parameter_s, parameter_t1, parameter_t2);

    private GeneratedPQuery() {
      super(PVisibility.PUBLIC);
    }

    @Override
    public String getFullyQualifiedName() {
      return "fsm.viatra.queries.nonDeterministicState";
    }

    @Override
    public List<String> getParameterNames() {
      return Arrays.asList("s","t1","t2");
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
          PVariable var_s = body.getOrCreateVariableByName("s");
          PVariable var_t1 = body.getOrCreateVariableByName("t1");
          PVariable var_t2 = body.getOrCreateVariableByName("t2");
          PVariable var_g = body.getOrCreateVariableByName("g");
          new TypeConstraint(body, Tuples.flatTupleOf(var_s), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "State")));
          new TypeConstraint(body, Tuples.flatTupleOf(var_t1), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Transition")));
          new TypeConstraint(body, Tuples.flatTupleOf(var_t2), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Transition")));
          body.setSymbolicParameters(Arrays.<ExportedParameter>asList(
             new ExportedParameter(body, var_s, parameter_s),
             new ExportedParameter(body, var_t1, parameter_t1),
             new ExportedParameter(body, var_t2, parameter_t2)
          ));
          // 	State.outgoingTransitions(s, t1)
          new TypeConstraint(body, Tuples.flatTupleOf(var_s), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "State")));
          PVariable var__virtual_0_ = body.getOrCreateVariableByName(".virtual{0}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_s, var__virtual_0_), new EStructuralFeatureInstancesKey(getFeatureLiteral("http://www.example.org/fsm", "State", "outgoingTransitions")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_0_), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Transition")));
          new Equality(body, var__virtual_0_, var_t1);
          // 	State.outgoingTransitions(s, t2)
          new TypeConstraint(body, Tuples.flatTupleOf(var_s), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "State")));
          PVariable var__virtual_1_ = body.getOrCreateVariableByName(".virtual{1}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_s, var__virtual_1_), new EStructuralFeatureInstancesKey(getFeatureLiteral("http://www.example.org/fsm", "State", "outgoingTransitions")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_1_), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Transition")));
          new Equality(body, var__virtual_1_, var_t2);
          // 	t1 != t2
          new Inequality(body, var_t1, var_t2);
          // 	Transition.garde(t1, g)
          new TypeConstraint(body, Tuples.flatTupleOf(var_t1), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Transition")));
          PVariable var__virtual_2_ = body.getOrCreateVariableByName(".virtual{2}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_t1, var__virtual_2_), new EStructuralFeatureInstancesKey(getFeatureLiteral("http://www.example.org/fsm", "Transition", "garde")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_2_), new EDataTypeInSlotsKey((EDataType)getClassifierLiteral("http://www.eclipse.org/emf/2002/Ecore", "EBoolean")));
          new Equality(body, var__virtual_2_, var_g);
          // 	Transition.garde(t2, g)
          new TypeConstraint(body, Tuples.flatTupleOf(var_t2), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Transition")));
          PVariable var__virtual_3_ = body.getOrCreateVariableByName(".virtual{3}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_t2, var__virtual_3_), new EStructuralFeatureInstancesKey(getFeatureLiteral("http://www.example.org/fsm", "Transition", "garde")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_3_), new EDataTypeInSlotsKey((EDataType)getClassifierLiteral("http://www.eclipse.org/emf/2002/Ecore", "EBoolean")));
          new Equality(body, var__virtual_3_, var_g);
          bodies.add(body);
      }
      return bodies;
    }
  }
}
