/**
 * Generated from platform:/resource/fsm_idm.viatra/src/fsm/viatra/queries/FsmValidation.vql
 */
package fsm.viatra.queries;

import FSMPackage.Automaton;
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
import org.eclipse.viatra.query.runtime.matchers.context.common.JavaTransitiveInstancesKey;
import org.eclipse.viatra.query.runtime.matchers.psystem.PBody;
import org.eclipse.viatra.query.runtime.matchers.psystem.PVariable;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.Equality;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.ExportedParameter;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.Inequality;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.TypeFilterConstraint;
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
 *         // OCL UniqueTransitionNames
 *         pattern duplicateTransitionName(a : Automaton, t1 : Transition, t2 : Transition, name : java String) {
 *         	Automaton.transitions(a, t1);
 *         	Automaton.transitions(a, t2);
 *         	t1 != t2;
 *         	Transition.name(t1, name);
 *         	Transition.name(t2, name);
 *         }
 * </pre></code>
 * 
 * @see Matcher
 * @see Match
 * 
 */
@SuppressWarnings("all")
public final class DuplicateTransitionName extends BaseGeneratedEMFQuerySpecification<DuplicateTransitionName.Matcher> {
  /**
   * Pattern-specific match representation of the fsm.viatra.queries.duplicateTransitionName pattern,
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

    private Transition fT1;

    private Transition fT2;

    private String fName;

    private static List<String> parameterNames = makeImmutableList("a", "t1", "t2", "name");

    private Match(final Automaton pA, final Transition pT1, final Transition pT2, final String pName) {
      this.fA = pA;
      this.fT1 = pT1;
      this.fT2 = pT2;
      this.fName = pName;
    }

    @Override
    public Object get(final String parameterName) {
      switch(parameterName) {
          case "a": return this.fA;
          case "t1": return this.fT1;
          case "t2": return this.fT2;
          case "name": return this.fName;
          default: return null;
      }
    }

    @Override
    public Object get(final int index) {
      switch(index) {
          case 0: return this.fA;
          case 1: return this.fT1;
          case 2: return this.fT2;
          case 3: return this.fName;
          default: return null;
      }
    }

    public Automaton getA() {
      return this.fA;
    }

    public Transition getT1() {
      return this.fT1;
    }

    public Transition getT2() {
      return this.fT2;
    }

    public String getName() {
      return this.fName;
    }

    @Override
    public boolean set(final String parameterName, final Object newValue) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      if ("a".equals(parameterName) ) {
          this.fA = (Automaton) newValue;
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
      if ("name".equals(parameterName) ) {
          this.fName = (String) newValue;
          return true;
      }
      return false;
    }

    public void setA(final Automaton pA) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fA = pA;
    }

    public void setT1(final Transition pT1) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fT1 = pT1;
    }

    public void setT2(final Transition pT2) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fT2 = pT2;
    }

    public void setName(final String pName) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fName = pName;
    }

    @Override
    public String patternName() {
      return "fsm.viatra.queries.duplicateTransitionName";
    }

    @Override
    public List<String> parameterNames() {
      return DuplicateTransitionName.Match.parameterNames;
    }

    @Override
    public Object[] toArray() {
      return new Object[]{fA, fT1, fT2, fName};
    }

    @Override
    public DuplicateTransitionName.Match toImmutable() {
      return isMutable() ? newMatch(fA, fT1, fT2, fName) : this;
    }

    @Override
    public String prettyPrint() {
      StringBuilder result = new StringBuilder();
      result.append("\"a\"=" + prettyPrintValue(fA) + ", ");
      result.append("\"t1\"=" + prettyPrintValue(fT1) + ", ");
      result.append("\"t2\"=" + prettyPrintValue(fT2) + ", ");
      result.append("\"name\"=" + prettyPrintValue(fName));
      return result.toString();
    }

    @Override
    public int hashCode() {
      return Objects.hash(fA, fT1, fT2, fName);
    }

    @Override
    public boolean equals(final Object obj) {
      if (this == obj)
          return true;
      if (obj == null) {
          return false;
      }
      if ((obj instanceof DuplicateTransitionName.Match)) {
          DuplicateTransitionName.Match other = (DuplicateTransitionName.Match) obj;
          return Objects.equals(fA, other.fA) && Objects.equals(fT1, other.fT1) && Objects.equals(fT2, other.fT2) && Objects.equals(fName, other.fName);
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
    public DuplicateTransitionName specification() {
      return DuplicateTransitionName.instance();
    }

    /**
     * Returns an empty, mutable match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @return the empty match.
     * 
     */
    public static DuplicateTransitionName.Match newEmptyMatch() {
      return new Mutable(null, null, null, null);
    }

    /**
     * Returns a mutable (partial) match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @param pName the fixed value of pattern parameter name, or null if not bound.
     * @return the new, mutable (partial) match object.
     * 
     */
    public static DuplicateTransitionName.Match newMutableMatch(final Automaton pA, final Transition pT1, final Transition pT2, final String pName) {
      return new Mutable(pA, pT1, pT2, pName);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @param pName the fixed value of pattern parameter name, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public static DuplicateTransitionName.Match newMatch(final Automaton pA, final Transition pT1, final Transition pT2, final String pName) {
      return new Immutable(pA, pT1, pT2, pName);
    }

    private static final class Mutable extends DuplicateTransitionName.Match {
      Mutable(final Automaton pA, final Transition pT1, final Transition pT2, final String pName) {
        super(pA, pT1, pT2, pName);
      }

      @Override
      public boolean isMutable() {
        return true;
      }
    }

    private static final class Immutable extends DuplicateTransitionName.Match {
      Immutable(final Automaton pA, final Transition pT1, final Transition pT2, final String pName) {
        super(pA, pT1, pT2, pName);
      }

      @Override
      public boolean isMutable() {
        return false;
      }
    }
  }

  /**
   * Generated pattern matcher API of the fsm.viatra.queries.duplicateTransitionName pattern,
   * providing pattern-specific query methods.
   * 
   * <p>Use the pattern matcher on a given model via {@link #on(ViatraQueryEngine)},
   * e.g. in conjunction with {@link ViatraQueryEngine#on(QueryScope)}.
   * 
   * <p>Matches of the pattern will be represented as {@link Match}.
   * 
   * <p>Original source:
   * <code><pre>
   * // OCL UniqueTransitionNames
   * pattern duplicateTransitionName(a : Automaton, t1 : Transition, t2 : Transition, name : java String) {
   * 	Automaton.transitions(a, t1);
   * 	Automaton.transitions(a, t2);
   * 	t1 != t2;
   * 	Transition.name(t1, name);
   * 	Transition.name(t2, name);
   * }
   * </pre></code>
   * 
   * @see Match
   * @see DuplicateTransitionName
   * 
   */
  public static class Matcher extends BaseMatcher<DuplicateTransitionName.Match> {
    /**
     * Initializes the pattern matcher within an existing VIATRA Query engine.
     * If the pattern matcher is already constructed in the engine, only a light-weight reference is returned.
     * 
     * @param engine the existing VIATRA Query engine in which this matcher will be created.
     * @throws ViatraQueryRuntimeException if an error occurs during pattern matcher creation
     * 
     */
    public static DuplicateTransitionName.Matcher on(final ViatraQueryEngine engine) {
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
    public static DuplicateTransitionName.Matcher create() {
      return new Matcher();
    }

    private static final int POSITION_A = 0;

    private static final int POSITION_T1 = 1;

    private static final int POSITION_T2 = 2;

    private static final int POSITION_NAME = 3;

    private static final Logger LOGGER = ViatraQueryLoggingUtil.getLogger(DuplicateTransitionName.Matcher.class);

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
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @param pName the fixed value of pattern parameter name, or null if not bound.
     * @return matches represented as a Match object.
     * 
     */
    public Collection<DuplicateTransitionName.Match> getAllMatches(final Automaton pA, final Transition pT1, final Transition pT2, final String pName) {
      return rawStreamAllMatches(new Object[]{pA, pT1, pT2, pName}).collect(Collectors.toSet());
    }

    /**
     * Returns a stream of all matches of the pattern that conform to the given fixed values of some parameters.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @param pName the fixed value of pattern parameter name, or null if not bound.
     * @return a stream of matches represented as a Match object.
     * 
     */
    public Stream<DuplicateTransitionName.Match> streamAllMatches(final Automaton pA, final Transition pT1, final Transition pT2, final String pName) {
      return rawStreamAllMatches(new Object[]{pA, pT1, pT2, pName});
    }

    /**
     * Returns an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @param pName the fixed value of pattern parameter name, or null if not bound.
     * @return a match represented as a Match object, or null if no match is found.
     * 
     */
    public Optional<DuplicateTransitionName.Match> getOneArbitraryMatch(final Automaton pA, final Transition pT1, final Transition pT2, final String pName) {
      return rawGetOneArbitraryMatch(new Object[]{pA, pT1, pT2, pName});
    }

    /**
     * Indicates whether the given combination of specified pattern parameters constitute a valid pattern match,
     * under any possible substitution of the unspecified parameters (if any).
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @param pName the fixed value of pattern parameter name, or null if not bound.
     * @return true if the input is a valid (partial) match of the pattern.
     * 
     */
    public boolean hasMatch(final Automaton pA, final Transition pT1, final Transition pT2, final String pName) {
      return rawHasMatch(new Object[]{pA, pT1, pT2, pName});
    }

    /**
     * Returns the number of all matches of the pattern that conform to the given fixed values of some parameters.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @param pName the fixed value of pattern parameter name, or null if not bound.
     * @return the number of pattern matches found.
     * 
     */
    public int countMatches(final Automaton pA, final Transition pT1, final Transition pT2, final String pName) {
      return rawCountMatches(new Object[]{pA, pT1, pT2, pName});
    }

    /**
     * Executes the given processor on an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @param pName the fixed value of pattern parameter name, or null if not bound.
     * @param processor the action that will process the selected match.
     * @return true if the pattern has at least one match with the given parameter values, false if the processor was not invoked
     * 
     */
    public boolean forOneArbitraryMatch(final Automaton pA, final Transition pT1, final Transition pT2, final String pName, final Consumer<? super DuplicateTransitionName.Match> processor) {
      return rawForOneArbitraryMatch(new Object[]{pA, pT1, pT2, pName}, processor);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pA the fixed value of pattern parameter a, or null if not bound.
     * @param pT1 the fixed value of pattern parameter t1, or null if not bound.
     * @param pT2 the fixed value of pattern parameter t2, or null if not bound.
     * @param pName the fixed value of pattern parameter name, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public DuplicateTransitionName.Match newMatch(final Automaton pA, final Transition pT1, final Transition pT2, final String pName) {
      return DuplicateTransitionName.Match.newMatch(pA, pT1, pT2, pName);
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
    public Stream<Automaton> streamAllValuesOfa(final DuplicateTransitionName.Match partialMatch) {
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
    public Stream<Automaton> streamAllValuesOfa(final Transition pT1, final Transition pT2, final String pName) {
      return rawStreamAllValuesOfa(new Object[]{null, pT1, pT2, pName});
    }

    /**
     * Retrieve the set of values that occur in matches for a.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Automaton> getAllValuesOfa(final DuplicateTransitionName.Match partialMatch) {
      return rawStreamAllValuesOfa(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for a.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Automaton> getAllValuesOfa(final Transition pT1, final Transition pT2, final String pName) {
      return rawStreamAllValuesOfa(new Object[]{null, pT1, pT2, pName}).collect(Collectors.toSet());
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
    public Stream<Transition> streamAllValuesOft1(final DuplicateTransitionName.Match partialMatch) {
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
    public Stream<Transition> streamAllValuesOft1(final Automaton pA, final Transition pT2, final String pName) {
      return rawStreamAllValuesOft1(new Object[]{pA, null, pT2, pName});
    }

    /**
     * Retrieve the set of values that occur in matches for t1.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Transition> getAllValuesOft1(final DuplicateTransitionName.Match partialMatch) {
      return rawStreamAllValuesOft1(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for t1.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Transition> getAllValuesOft1(final Automaton pA, final Transition pT2, final String pName) {
      return rawStreamAllValuesOft1(new Object[]{pA, null, pT2, pName}).collect(Collectors.toSet());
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
    public Stream<Transition> streamAllValuesOft2(final DuplicateTransitionName.Match partialMatch) {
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
    public Stream<Transition> streamAllValuesOft2(final Automaton pA, final Transition pT1, final String pName) {
      return rawStreamAllValuesOft2(new Object[]{pA, pT1, null, pName});
    }

    /**
     * Retrieve the set of values that occur in matches for t2.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Transition> getAllValuesOft2(final DuplicateTransitionName.Match partialMatch) {
      return rawStreamAllValuesOft2(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for t2.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Transition> getAllValuesOft2(final Automaton pA, final Transition pT1, final String pName) {
      return rawStreamAllValuesOft2(new Object[]{pA, pT1, null, pName}).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for name.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<String> rawStreamAllValuesOfname(final Object[] parameters) {
      return rawStreamAllValues(POSITION_NAME, parameters).map(String.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for name.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<String> getAllValuesOfname() {
      return rawStreamAllValuesOfname(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for name.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<String> streamAllValuesOfname() {
      return rawStreamAllValuesOfname(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for name.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<String> streamAllValuesOfname(final DuplicateTransitionName.Match partialMatch) {
      return rawStreamAllValuesOfname(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for name.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<String> streamAllValuesOfname(final Automaton pA, final Transition pT1, final Transition pT2) {
      return rawStreamAllValuesOfname(new Object[]{pA, pT1, pT2, null});
    }

    /**
     * Retrieve the set of values that occur in matches for name.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<String> getAllValuesOfname(final DuplicateTransitionName.Match partialMatch) {
      return rawStreamAllValuesOfname(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for name.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<String> getAllValuesOfname(final Automaton pA, final Transition pT1, final Transition pT2) {
      return rawStreamAllValuesOfname(new Object[]{pA, pT1, pT2, null}).collect(Collectors.toSet());
    }

    @Override
    protected DuplicateTransitionName.Match tupleToMatch(final Tuple t) {
      try {
          return DuplicateTransitionName.Match.newMatch((Automaton) t.get(POSITION_A), (Transition) t.get(POSITION_T1), (Transition) t.get(POSITION_T2), (String) t.get(POSITION_NAME));
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in tuple not properly typed!",e);
          return null;
      }
    }

    @Override
    protected DuplicateTransitionName.Match arrayToMatch(final Object[] match) {
      try {
          return DuplicateTransitionName.Match.newMatch((Automaton) match[POSITION_A], (Transition) match[POSITION_T1], (Transition) match[POSITION_T2], (String) match[POSITION_NAME]);
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in array not properly typed!",e);
          return null;
      }
    }

    @Override
    protected DuplicateTransitionName.Match arrayToMatchMutable(final Object[] match) {
      try {
          return DuplicateTransitionName.Match.newMutableMatch((Automaton) match[POSITION_A], (Transition) match[POSITION_T1], (Transition) match[POSITION_T2], (String) match[POSITION_NAME]);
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
    public static IQuerySpecification<DuplicateTransitionName.Matcher> querySpecification() {
      return DuplicateTransitionName.instance();
    }
  }

  private DuplicateTransitionName() {
    super(GeneratedPQuery.INSTANCE);
  }

  /**
   * @return the singleton instance of the query specification
   * @throws ViatraQueryRuntimeException if the pattern definition could not be loaded
   * 
   */
  public static DuplicateTransitionName instance() {
    try{
        return LazyHolder.INSTANCE;
    } catch (ExceptionInInitializerError err) {
        throw processInitializerError(err);
    }
  }

  @Override
  protected DuplicateTransitionName.Matcher instantiate(final ViatraQueryEngine engine) {
    return DuplicateTransitionName.Matcher.on(engine);
  }

  @Override
  public DuplicateTransitionName.Matcher instantiate() {
    return DuplicateTransitionName.Matcher.create();
  }

  @Override
  public DuplicateTransitionName.Match newEmptyMatch() {
    return DuplicateTransitionName.Match.newEmptyMatch();
  }

  @Override
  public DuplicateTransitionName.Match newMatch(final Object... parameters) {
    return DuplicateTransitionName.Match.newMatch((Automaton) parameters[0], (Transition) parameters[1], (Transition) parameters[2], (String) parameters[3]);
  }

  /**
   * Inner class allowing the singleton instance of {@link DuplicateTransitionName} to be created 
   *     <b>not</b> at the class load time of the outer class, 
   *     but rather at the first call to {@link DuplicateTransitionName#instance()}.
   * 
   * <p> This workaround is required e.g. to support recursion.
   * 
   */
  private static class LazyHolder {
    private static final DuplicateTransitionName INSTANCE = new DuplicateTransitionName();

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
    private static final DuplicateTransitionName.GeneratedPQuery INSTANCE = new GeneratedPQuery();

    private final PParameter parameter_a = new PParameter("a", "FSMPackage.Automaton", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "Automaton")), PParameterDirection.INOUT);

    private final PParameter parameter_t1 = new PParameter("t1", "FSMPackage.Transition", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "Transition")), PParameterDirection.INOUT);

    private final PParameter parameter_t2 = new PParameter("t2", "FSMPackage.Transition", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "Transition")), PParameterDirection.INOUT);

    private final PParameter parameter_name = new PParameter("name", "java.lang.String", new JavaTransitiveInstancesKey(java.lang.String.class), PParameterDirection.INOUT);

    private final List<PParameter> parameters = Arrays.asList(parameter_a, parameter_t1, parameter_t2, parameter_name);

    private GeneratedPQuery() {
      super(PVisibility.PUBLIC);
    }

    @Override
    public String getFullyQualifiedName() {
      return "fsm.viatra.queries.duplicateTransitionName";
    }

    @Override
    public List<String> getParameterNames() {
      return Arrays.asList("a","t1","t2","name");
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
          PVariable var_t1 = body.getOrCreateVariableByName("t1");
          PVariable var_t2 = body.getOrCreateVariableByName("t2");
          PVariable var_name = body.getOrCreateVariableByName("name");
          new TypeConstraint(body, Tuples.flatTupleOf(var_a), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Automaton")));
          new TypeConstraint(body, Tuples.flatTupleOf(var_t1), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Transition")));
          new TypeConstraint(body, Tuples.flatTupleOf(var_t2), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Transition")));
          new TypeFilterConstraint(body, Tuples.flatTupleOf(var_name), new JavaTransitiveInstancesKey(java.lang.String.class));
          body.setSymbolicParameters(Arrays.<ExportedParameter>asList(
             new ExportedParameter(body, var_a, parameter_a),
             new ExportedParameter(body, var_t1, parameter_t1),
             new ExportedParameter(body, var_t2, parameter_t2),
             new ExportedParameter(body, var_name, parameter_name)
          ));
          // 	Automaton.transitions(a, t1)
          new TypeConstraint(body, Tuples.flatTupleOf(var_a), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Automaton")));
          PVariable var__virtual_0_ = body.getOrCreateVariableByName(".virtual{0}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_a, var__virtual_0_), new EStructuralFeatureInstancesKey(getFeatureLiteral("http://www.example.org/fsm", "Automaton", "transitions")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_0_), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Transition")));
          new Equality(body, var__virtual_0_, var_t1);
          // 	Automaton.transitions(a, t2)
          new TypeConstraint(body, Tuples.flatTupleOf(var_a), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Automaton")));
          PVariable var__virtual_1_ = body.getOrCreateVariableByName(".virtual{1}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_a, var__virtual_1_), new EStructuralFeatureInstancesKey(getFeatureLiteral("http://www.example.org/fsm", "Automaton", "transitions")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_1_), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Transition")));
          new Equality(body, var__virtual_1_, var_t2);
          // 	t1 != t2
          new Inequality(body, var_t1, var_t2);
          // 	Transition.name(t1, name)
          new TypeConstraint(body, Tuples.flatTupleOf(var_t1), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Transition")));
          PVariable var__virtual_2_ = body.getOrCreateVariableByName(".virtual{2}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_t1, var__virtual_2_), new EStructuralFeatureInstancesKey(getFeatureLiteral("http://www.example.org/fsm", "NamedElement", "name")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_2_), new EDataTypeInSlotsKey((EDataType)getClassifierLiteral("http://www.eclipse.org/emf/2002/Ecore", "EString")));
          new Equality(body, var__virtual_2_, var_name);
          // 	Transition.name(t2, name)
          new TypeConstraint(body, Tuples.flatTupleOf(var_t2), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "Transition")));
          PVariable var__virtual_3_ = body.getOrCreateVariableByName(".virtual{3}");
          new TypeConstraint(body, Tuples.flatTupleOf(var_t2, var__virtual_3_), new EStructuralFeatureInstancesKey(getFeatureLiteral("http://www.example.org/fsm", "NamedElement", "name")));
          new TypeConstraint(body, Tuples.flatTupleOf(var__virtual_3_), new EDataTypeInSlotsKey((EDataType)getClassifierLiteral("http://www.eclipse.org/emf/2002/Ecore", "EString")));
          new Equality(body, var__virtual_3_, var_name);
          bodies.add(body);
      }
      return bodies;
    }
  }
}
