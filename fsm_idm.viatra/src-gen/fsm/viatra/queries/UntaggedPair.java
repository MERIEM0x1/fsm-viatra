/**
 * Generated from platform:/resource/fsm_idm.viatra/src/fsm/viatra/queries/FsmMinimization.vql
 */
package fsm.viatra.queries;

import FSMPackage.Automaton;
import FSMPackage.State;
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
import org.eclipse.viatra.query.runtime.matchers.psystem.IExpressionEvaluator;
import org.eclipse.viatra.query.runtime.matchers.psystem.IValueProvider;
import org.eclipse.viatra.query.runtime.matchers.psystem.PBody;
import org.eclipse.viatra.query.runtime.matchers.psystem.PVariable;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.Equality;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.ExportedParameter;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.ExpressionEvaluation;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.NegativePatternCall;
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
 *         // ---------- etape 1 : initMarking ----------
 *         // paire d'etats (ordonnee par nom pour ne la creer qu'une fois) sans Tag
 *         pattern untaggedPair(a : Automaton, s1 : State, s2 : State) {
 *         	Automaton.states(a, s1);
 *         	Automaton.states(a, s2);
 *         	State.name(s1, n1);
 *         	State.name(s2, n2);
 *         	check(n1.compareTo(n2) {@literal <} 0);
 *         	neg find tagFor(a, _, s1, s2);
 *         }
 * </pre></code>
 * 
 * @see Matcher
 * @see Match
 * 
 */
@SuppressWarnings("all")
public final class UntaggedPair extends BaseGeneratedEMFQuerySpecification<UntaggedPair.Matcher> {
  /**
   * Pattern-specific match representation of the fsm.viatra.queries.untaggedPair pattern,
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

    private State fS1;

    private State fS2;

    private static List<String> parameterNames = makeImmutableList("a", "s1", "s2");

    private Match(final Automaton pA, final State pS1, final State pS2) {
      this.fA = pA;
      this.fS1 = pS1;
      this.fS2 = pS2;
    }

    @Override
    public Object get(final String parameterName) {
      switch(parameterName) {
          case "a": return this.fA;
          case "s1": return this.fS1;
          case "s2": return this.fS2;
          default: return null;
      }
    }

    @Override
    public Object get(final int index) {
      switch(index) {
          case 0: return this.fA;
          case 1: return this.fS1;
          case 2: return this.fS2;
          default: return null;
      }
    }

    public Automaton getA() {
      return this.fA;
    }

    public State getS1() {
      return this.fS1;
    }

    public State getS2() {
      return this.fS2;
    }

    @Override
    public boolean set(final String parameterName, final Object newValue) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      if ("a".equals(parameterName) ) {
          this.fA = (Automaton) newValue;
          return true;
      }
      if ("s1".equals(parameterName) ) {
          this.fS1 = (State) newValue;
          return true;
      }
      if ("s2".equals(parameterName) ) {
          this.fS2 = (State) newValue;
          return true;
      }
      return false;
    }

    public void setA(final Automaton pA) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fA = pA;
    }

    public void setS1(final State pS1) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fS1 = pS1;
    }

    public void setS2(final State pS2) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fS2 = pS2;
    }

    @Override
    public String patternName() {
      return "fsm.viatra.queries.untaggedPair";
    }

    @Override
    public List<String> parameterNames() {
      return UntaggedPair.Match.parameterNames;
    }

    @Override
    public Object[] toArray() {
      return new Object[]{fA, fS1, fS2};
    }

    @Override
    public UntaggedPair.Match toImmutable() {
      return isMutable() ? newMatch(fA, fS1, fS2) : this;
    }

    @Override
    public String prettyPrint() {
      StringBuilder result = new StringBuilder();
      result.append("\"a\"=" + prettyPrintValue(fA) + ", ");
      result.append("\"s1\"=" + prettyPrintValue(fS1) + ", ");
      result.append("\"s2\"=" + prettyPrintValue(fS2));
      return result.toString();
    }

    @Override
    public int hashCode() {
      return Objects.hash(fA, fS1, fS2);
    }

    @Override
    public boolean equals(final Object obj) {
      if (this == obj)
          return true;
      if (obj == null) {
          return false;
      }
      if ((obj instanceof UntaggedPair.Match)) {
          UntaggedPair.Match other = (UntaggedPair.Match) obj;
          return Objects.equals(fA, other.fA) && Objects.equals(fS1, other.fS1) && Objects.equals(fS2, other.fS2);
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
    public UntaggedPair specification() {
      return UntaggedPair.instance();
    }

    /**
     * Returns an empty, mutable match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @return the empty match.
     * 
     */
    public static UntaggedPair.Match newEmptyMatch() {
      return new Mutable(null, null, null);
    }

    /**
     * Returns a mutable (partial) match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pS1 the fixed value of pattern parameter s1, or null if not bound.
     * @param pS2 the fixed value of pattern parameter s2, or null if not bound.
     * @return the new, mutable (partial) match object.
     * 
     */
    public static UntaggedPair.Match newMutableMatch(final Automaton pA, final State pS1, final State pS2) {
      return new Mutable(pA, pS1, pS2);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pS1 the fixed value of pattern parameter s1, or null if not bound.
     * @param pS2 the fixed value of pattern parameter s2, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public static UntaggedPair.Match newMatch(final Automaton pA, final State pS1, final State pS2) {
      return new Immutable(pA, pS1, pS2);
    }

    private static final class Mutable extends UntaggedPair.Match {
      Mutable(final Automaton pA, final State pS1, final State pS2) {
        super(pA, pS1, pS2);
      }

      @Override
      public boolean isMutable() {
        return true;
      }
    }

    private static final class Immutable extends UntaggedPair.Match {
      Immutable(final Automaton pA, final State pS1, final State pS2) {
        super(pA, pS1, pS2);
      }

      @Override
      public boolean isMutable() {
        return false;
      }
    }
  }

  /**
   * Generated pattern matcher API of the fsm.viatra.queries.untaggedPair pattern,
   * providing pattern-specific query methods.
   * 
   * <p>Use the pattern matcher on a given model via {@link #on(ViatraQueryEngine)},
   * e.g. in conjunction with {@link ViatraQueryEngine#on(QueryScope)}.
   * 
   * <p>Matches of the pattern will be represented as {@link Match}.
   * 
   * <p>Original source:
   * <code><pre>
   * // ---------- etape 1 : initMarking ----------
   * // paire d'etats (ordonnee par nom pour ne la creer qu'une fois) sans Tag
   * pattern untaggedPair(a : Automaton, s1 : State, s2 : State) {
   * 	Automaton.states(a, s1);
   * 	Automaton.states(a, s2);
   * 	State.name(s1, n1);
   * 	State.name(s2, n2);
   * 	check(n1.compareTo(n2) {@literal <} 0);
   * 	neg find tagFor(a, _, s1, s2);
   * }
   * </pre></code>
   * 
   * @see Match
   * @see UntaggedPair
   * 
   */
  public static class Matcher extends BaseMatcher<UntaggedPair.Match> {
    /**
     * Initializes the pattern matcher within an existing VIATRA Query engine.
     * If the pattern matcher is already constructed in the engine, only a light-weight reference is returned.
     * 
     * @param engine the existing VIATRA Query engine in which this matcher will be created.
     * @throws ViatraQueryRuntimeException if an error occurs during pattern matcher creation
     * 
     */
    public static UntaggedPair.Matcher on(final ViatraQueryEngine engine) {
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
    public static UntaggedPair.Matcher create() {
      return new Matcher();
    }

    private static final int POSITION_A = 0;

    private static final int POSITION_S1 = 1;

    private static final int POSITION_S2 = 2;

    private static final Logger LOGGER = ViatraQueryLoggingUtil.getLogger(UntaggedPair.Matcher.class);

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
     * @param pS1 the fixed value of pattern parameter s1, or null if not bound.
     * @param pS2 the fixed value of pattern parameter s2, or null if not bound.
     * @return matches represented as a Match object.
     * 
     */
    public Collection<UntaggedPair.Match> getAllMatches(final Automaton pA, final State pS1, final State pS2) {
      return rawStreamAllMatches(new Object[]{pA, pS1, pS2}).collect(Collectors.toSet());
    }

    /**
     * Returns a stream of all matches of the pattern that conform to the given fixed values of some parameters.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pS1 the fixed value of pattern parameter s1, or null if not bound.
     * @param pS2 the fixed value of pattern parameter s2, or null if not bound.
     * @return a stream of matches represented as a Match object.
     * 
     */
    public Stream<UntaggedPair.Match> streamAllMatches(final Automaton pA, final State pS1, final State pS2) {
      return rawStreamAllMatches(new Object[]{pA, pS1, pS2});
    }

    /**
     * Returns an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pS1 the fixed value of pattern parameter s1, or null if not bound.
     * @param pS2 the fixed value of pattern parameter s2, or null if not bound.
     * @return a match represented as a Match object, or null if no match is found.
     * 
     */
    public Optional<UntaggedPair.Match> getOneArbitraryMatch(final Automaton pA, final State pS1, final State pS2) {
      return rawGetOneArbitraryMatch(new Object[]{pA, pS1, pS2});
    }

    /**
     * Indicates whether the given combination of specified pattern parameters constitute a valid pattern match,
     * under any possible substitution of the unspecified parameters (if any).
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pS1 the fixed value of pattern parameter s1, or null if not bound.
     * @param pS2 the fixed value of pattern parameter s2, or null if not bound.
     * @return true if the input is a valid (partial) match of the pattern.
     * 
     */
    public boolean hasMatch(final Automaton pA, final State pS1, final State pS2) {
      return rawHasMatch(new Object[]{pA, pS1, pS2});
    }

    /**
     * Returns the number of all matches of the pattern that conform to the given fixed values of some parameters.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pS1 the fixed value of pattern parameter s1, or null if not bound.
     * @param pS2 the fixed value of pattern parameter s2, or null if not bound.
     * @return the number of pattern matches found.
     * 
     */
    public int countMatches(final Automaton pA, final State pS1, final State pS2) {
      return rawCountMatches(new Object[]{pA, pS1, pS2});
    }

    /**
     * Executes the given processor on an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pS1 the fixed value of pattern parameter s1, or null if not bound.
     * @param pS2 the fixed value of pattern parameter s2, or null if not bound.
     * @param processor the action that will process the selected match.
     * @return true if the pattern has at least one match with the given parameter values, false if the processor was not invoked
     * 
     */
    public boolean forOneArbitraryMatch(final Automaton pA, final State pS1, final State pS2, final Consumer<? super UntaggedPair.Match> processor) {
      return rawForOneArbitraryMatch(new Object[]{pA, pS1, pS2}, processor);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pS1 the fixed value of pattern parameter s1, or null if not bound.
     * @param pS2 the fixed value of pattern parameter s2, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public UntaggedPair.Match newMatch(final Automaton pA, final State pS1, final State pS2) {
      return UntaggedPair.Match.newMatch(pA, pS1, pS2);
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
    public Stream<Automaton> streamAllValuesOfa(final UntaggedPair.Match partialMatch) {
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
    public Stream<Automaton> streamAllValuesOfa(final State pS1, final State pS2) {
      return rawStreamAllValuesOfa(new Object[]{null, pS1, pS2});
    }

    /**
     * Retrieve the set of values that occur in matches for a.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Automaton> getAllValuesOfa(final UntaggedPair.Match partialMatch) {
      return rawStreamAllValuesOfa(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for a.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Automaton> getAllValuesOfa(final State pS1, final State pS2) {
      return rawStreamAllValuesOfa(new Object[]{null, pS1, pS2}).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for s1.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<State> rawStreamAllValuesOfs1(final Object[] parameters) {
      return rawStreamAllValues(POSITION_S1, parameters).map(State.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for s1.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfs1() {
      return rawStreamAllValuesOfs1(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for s1.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfs1() {
      return rawStreamAllValuesOfs1(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for s1.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfs1(final UntaggedPair.Match partialMatch) {
      return rawStreamAllValuesOfs1(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for s1.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfs1(final Automaton pA, final State pS2) {
      return rawStreamAllValuesOfs1(new Object[]{pA, null, pS2});
    }

    /**
     * Retrieve the set of values that occur in matches for s1.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfs1(final UntaggedPair.Match partialMatch) {
      return rawStreamAllValuesOfs1(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for s1.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfs1(final Automaton pA, final State pS2) {
      return rawStreamAllValuesOfs1(new Object[]{pA, null, pS2}).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for s2.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<State> rawStreamAllValuesOfs2(final Object[] parameters) {
      return rawStreamAllValues(POSITION_S2, parameters).map(State.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for s2.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfs2() {
      return rawStreamAllValuesOfs2(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for s2.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfs2() {
      return rawStreamAllValuesOfs2(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for s2.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfs2(final UntaggedPair.Match partialMatch) {
      return rawStreamAllValuesOfs2(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for s2.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<State> streamAllValuesOfs2(final Automaton pA, final State pS1) {
      return rawStreamAllValuesOfs2(new Object[]{pA, pS1, null});
    }

    /**
     * Retrieve the set of values that occur in matches for s2.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfs2(final UntaggedPair.Match partialMatch) {
      return rawStreamAllValuesOfs2(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for s2.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfs2(final Automaton pA, final State pS1) {
      return rawStreamAllValuesOfs2(new Object[]{pA, pS1, null}).collect(Collectors.toSet());
    }

    @Override
    protected UntaggedPair.Match tupleToMatch(final Tuple t) {
      try {
          return UntaggedPair.Match.newMatch((Automaton) t.get(POSITION_A), (State) t.get(POSITION_S1), (State) t.get(POSITION_S2));
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in tuple not properly typed!",e);
          return null;
      }
    }

    @Override
    protected UntaggedPair.Match arrayToMatch(final Object[] match) {
      try {
          return UntaggedPair.Match.newMatch((Automaton) match[POSITION_A], (State) match[POSITION_S1], (State) match[POSITION_S2]);
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in array not properly typed!",e);
          return null;
      }
    }

    @Override
    protected UntaggedPair.Match arrayToMatchMutable(final Object[] match) {
      try {
          return UntaggedPair.Match.newMutableMatch((Automaton) match[POSITION_A], (State) match[POSITION_S1], (State) match[POSITION_S2]);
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
    public static IQuerySpecification<UntaggedPair.Matcher> querySpecification() {
      return UntaggedPair.instance();
    }
  }

  private UntaggedPair() {
    super(GeneratedPQuery.INSTANCE);
  }

  /**
   * @return the singleton instance of the query specification
   * @throws ViatraQueryRuntimeException if the pattern definition could not be loaded
   * 
   */
  public static UntaggedPair instance() {
    try{
        return LazyHolder.INSTANCE;
    } catch (ExceptionInInitializerError err) {
        throw processInitializerError(err);
    }
  }

  @Override
  protected UntaggedPair.Matcher instantiate(final ViatraQueryEngine engine) {
    return UntaggedPair.Matcher.on(engine);
  }

  @Override
  public UntaggedPair.Matcher instantiate() {
    return UntaggedPair.Matcher.create();
  }

  @Override
  public UntaggedPair.Match newEmptyMatch() {
    return UntaggedPair.Match.newEmptyMatch();
  }

  @Override
  public UntaggedPair.Match newMatch(final Object... parameters) {
    return UntaggedPair.Match.newMatch((Automaton) parameters[0], (State) parameters[1], (State) parameters[2]);
  }

  /**
   * Inner class allowing the singleton instance of {@link UntaggedPair} to be created 
   *     <b>not</b> at the class load time of the outer class, 
   *     but rather at the first call to {@link UntaggedPair#instance()}.
   * 
   * <p> This workaround is required e.g. to support recursion.
   * 
   */
  private static class LazyHolder {
    private static final UntaggedPair INSTANCE = new UntaggedPair();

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
    private static final UntaggedPair.GeneratedPQuery INSTANCE = new GeneratedPQuery();

    private final PParameter parameter_a = new PParameter("a", "FSMPackage.Automaton", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "Automaton")), PParameterDirection.INOUT);

    private final PParameter parameter_s1 = new PParameter("s1", "FSMPackage.State", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "State")), PParameterDirection.INOUT);

    private final PParameter parameter_s2 = new PParameter("s2", "FSMPackage.State", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "State")), PParameterDirection.INOUT);

    private final List<PParameter> parameters = Arrays.asList(parameter_a, parameter_s1, parameter_s2);

    private GeneratedPQuery() {
      super(PVisibility.PUBLIC);
    }

    @Override
    public String getFullyQualifiedName() {
      return "fsm.viatra.queries.untaggedPair";
    }

    @Override
    public List<String> getParameterNames() {
      return Arrays.asList("a","s1","s2");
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
          PVariable var_s1 = body.getOrCreateVariableByName("s1");
          PVariable var_s2 = body.getOrCreateVariableByName("s2");
          PVariable var_n1 = body.getOrCreateVariableByName("n1");
          PVariable var_n2 = body.getOrCreateVariableByName("n2");
          PVariable var___0_ = body.getOrCreateVariableByName("_<0>");
          new TypeConstraint(body, Tuples.flatTupleOf(var_a), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Automaton")));
          new TypeConstraint(body, Tuples.flatTupleOf(var_s1), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "State")));
          new TypeConstraint(body, Tuples.flatTupleOf(var_s2), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "State")));
          body.setSymbolicParameters(Arrays.<ExportedParameter>asList(
             new ExportedParameter(body, var_a, parameter_a),
             new ExportedParameter(body, var_s1, parameter_s1),
             new ExportedParameter(body, var_s2, parameter_s2)
          ));
          // 	Automaton.states(a, s1)
          new TypeConstraint(body, Tuples.flatTupleOf(var_a), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Automaton")));
          PVariable var__virtual_0_ = body.getOrCreateVariableByName(".virtual{0}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_a, var__virtual_0_), new EStructuralFeatureInstancesKey(getFeatureLiteral("http://www.example.org/fsm", "Automaton", "states")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_0_), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "State")));
          new Equality(body, var__virtual_0_, var_s1);
          // 	Automaton.states(a, s2)
          new TypeConstraint(body, Tuples.flatTupleOf(var_a), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Automaton")));
          PVariable var__virtual_1_ = body.getOrCreateVariableByName(".virtual{1}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_a, var__virtual_1_), new EStructuralFeatureInstancesKey(getFeatureLiteral("http://www.example.org/fsm", "Automaton", "states")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_1_), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "State")));
          new Equality(body, var__virtual_1_, var_s2);
          // 	State.name(s1, n1)
          new TypeConstraint(body, Tuples.flatTupleOf(var_s1), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "State")));
          PVariable var__virtual_2_ = body.getOrCreateVariableByName(".virtual{2}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_s1, var__virtual_2_), new EStructuralFeatureInstancesKey(getFeatureLiteral("http://www.example.org/fsm", "NamedElement", "name")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_2_), new EDataTypeInSlotsKey((EDataType)getClassifierLiteral("http://www.eclipse.org/emf/2002/Ecore", "EString")));
          new Equality(body, var__virtual_2_, var_n1);
          // 	State.name(s2, n2)
          new TypeConstraint(body, Tuples.flatTupleOf(var_s2), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "State")));
          PVariable var__virtual_3_ = body.getOrCreateVariableByName(".virtual{3}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_s2, var__virtual_3_), new EStructuralFeatureInstancesKey(getFeatureLiteral("http://www.example.org/fsm", "NamedElement", "name")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_3_), new EDataTypeInSlotsKey((EDataType)getClassifierLiteral("http://www.eclipse.org/emf/2002/Ecore", "EString")));
          new Equality(body, var__virtual_3_, var_n2);
          // 	check(n1.compareTo(n2) < 0)
          new ExpressionEvaluation(body, new IExpressionEvaluator() {
          
              @Override
              public String getShortDescription() {
                  return "Expression evaluation from pattern untaggedPair";
              }
              
              @Override
              public Iterable<String> getInputParameterNames() {
                  return Arrays.asList("n1", "n2");}
          
              @Override
              public Object evaluateExpression(IValueProvider provider) throws Exception {
                  String n1 = (String) provider.getValue("n1");
                  String n2 = (String) provider.getValue("n2");
                  return evaluateExpression_1_1(n1, n2);
              }
          },  null, false);
          // 	neg find tagFor(a, _, s1, s2)
          new NegativePatternCall(body, Tuples.flatTupleOf(var_a, var___0_, var_s1, var_s2), TagFor.instance().getInternalQueryRepresentation());
          bodies.add(body);
      }
      return bodies;
    }
  }

  private static boolean evaluateExpression_1_1(final String n1, final String n2) {
    int _compareTo = n1.compareTo(n2);
    boolean _lessThan = (_compareTo < 0);
    return _lessThan;
  }
}
