/**
 * Generated from platform:/resource/fsm_idm.viatra/src/fsm/viatra/queries/FsmValidation.vql
 */
package fsm.viatra.queries;

import FSMPackage.State;
import fsm.viatra.queries.internal.Outgoing;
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
import org.eclipse.viatra.query.runtime.api.IPatternMatch;
import org.eclipse.viatra.query.runtime.api.IQuerySpecification;
import org.eclipse.viatra.query.runtime.api.ViatraQueryEngine;
import org.eclipse.viatra.query.runtime.api.impl.BaseGeneratedEMFPQuery;
import org.eclipse.viatra.query.runtime.api.impl.BaseGeneratedEMFQuerySpecification;
import org.eclipse.viatra.query.runtime.api.impl.BaseMatcher;
import org.eclipse.viatra.query.runtime.api.impl.BasePatternMatch;
import org.eclipse.viatra.query.runtime.emf.types.EClassTransitiveInstancesKey;
import org.eclipse.viatra.query.runtime.matchers.backend.QueryEvaluationHint;
import org.eclipse.viatra.query.runtime.matchers.context.common.JavaTransitiveInstancesKey;
import org.eclipse.viatra.query.runtime.matchers.psystem.IExpressionEvaluator;
import org.eclipse.viatra.query.runtime.matchers.psystem.IValueProvider;
import org.eclipse.viatra.query.runtime.matchers.psystem.PBody;
import org.eclipse.viatra.query.runtime.matchers.psystem.PVariable;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.Equality;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.ExportedParameter;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.ExpressionEvaluation;
import org.eclipse.viatra.query.runtime.matchers.psystem.basicdeferred.PatternMatchCounter;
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
 *         // OCL CompleteTransitions : un etat doit avoir exactement 2 transitions sortantes
 *         pattern incompleteState(s : State, n : java Integer) {
 *         	State(s);
 *         	n == count find outgoing(s, _);
 *         	check(n != 2);
 *         }
 * </pre></code>
 * 
 * @see Matcher
 * @see Match
 * 
 */
@SuppressWarnings("all")
public final class IncompleteState extends BaseGeneratedEMFQuerySpecification<IncompleteState.Matcher> {
  /**
   * Pattern-specific match representation of the fsm.viatra.queries.incompleteState pattern,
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

    private Integer fN;

    private static List<String> parameterNames = makeImmutableList("s", "n");

    private Match(final State pS, final Integer pN) {
      this.fS = pS;
      this.fN = pN;
    }

    @Override
    public Object get(final String parameterName) {
      switch(parameterName) {
          case "s": return this.fS;
          case "n": return this.fN;
          default: return null;
      }
    }

    @Override
    public Object get(final int index) {
      switch(index) {
          case 0: return this.fS;
          case 1: return this.fN;
          default: return null;
      }
    }

    public State getS() {
      return this.fS;
    }

    public Integer getN() {
      return this.fN;
    }

    @Override
    public boolean set(final String parameterName, final Object newValue) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      if ("s".equals(parameterName) ) {
          this.fS = (State) newValue;
          return true;
      }
      if ("n".equals(parameterName) ) {
          this.fN = (Integer) newValue;
          return true;
      }
      return false;
    }

    public void setS(final State pS) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fS = pS;
    }

    public void setN(final Integer pN) {
      if (!isMutable()) throw new java.lang.UnsupportedOperationException();
      this.fN = pN;
    }

    @Override
    public String patternName() {
      return "fsm.viatra.queries.incompleteState";
    }

    @Override
    public List<String> parameterNames() {
      return IncompleteState.Match.parameterNames;
    }

    @Override
    public Object[] toArray() {
      return new Object[]{fS, fN};
    }

    @Override
    public IncompleteState.Match toImmutable() {
      return isMutable() ? newMatch(fS, fN) : this;
    }

    @Override
    public String prettyPrint() {
      StringBuilder result = new StringBuilder();
      result.append("\"s\"=" + prettyPrintValue(fS) + ", ");
      result.append("\"n\"=" + prettyPrintValue(fN));
      return result.toString();
    }

    @Override
    public int hashCode() {
      return Objects.hash(fS, fN);
    }

    @Override
    public boolean equals(final Object obj) {
      if (this == obj)
          return true;
      if (obj == null) {
          return false;
      }
      if ((obj instanceof IncompleteState.Match)) {
          IncompleteState.Match other = (IncompleteState.Match) obj;
          return Objects.equals(fS, other.fS) && Objects.equals(fN, other.fN);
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
    public IncompleteState specification() {
      return IncompleteState.instance();
    }

    /**
     * Returns an empty, mutable match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @return the empty match.
     * 
     */
    public static IncompleteState.Match newEmptyMatch() {
      return new Mutable(null, null);
    }

    /**
     * Returns a mutable (partial) match.
     * Fields of the mutable match can be filled to create a partial match, usable as matcher input.
     * 
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pN the fixed value of pattern parameter n, or null if not bound.
     * @return the new, mutable (partial) match object.
     * 
     */
    public static IncompleteState.Match newMutableMatch(final State pS, final Integer pN) {
      return new Mutable(pS, pN);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pN the fixed value of pattern parameter n, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public static IncompleteState.Match newMatch(final State pS, final Integer pN) {
      return new Immutable(pS, pN);
    }

    private static final class Mutable extends IncompleteState.Match {
      Mutable(final State pS, final Integer pN) {
        super(pS, pN);
      }

      @Override
      public boolean isMutable() {
        return true;
      }
    }

    private static final class Immutable extends IncompleteState.Match {
      Immutable(final State pS, final Integer pN) {
        super(pS, pN);
      }

      @Override
      public boolean isMutable() {
        return false;
      }
    }
  }

  /**
   * Generated pattern matcher API of the fsm.viatra.queries.incompleteState pattern,
   * providing pattern-specific query methods.
   * 
   * <p>Use the pattern matcher on a given model via {@link #on(ViatraQueryEngine)},
   * e.g. in conjunction with {@link ViatraQueryEngine#on(QueryScope)}.
   * 
   * <p>Matches of the pattern will be represented as {@link Match}.
   * 
   * <p>Original source:
   * <code><pre>
   * // OCL CompleteTransitions : un etat doit avoir exactement 2 transitions sortantes
   * pattern incompleteState(s : State, n : java Integer) {
   * 	State(s);
   * 	n == count find outgoing(s, _);
   * 	check(n != 2);
   * }
   * </pre></code>
   * 
   * @see Match
   * @see IncompleteState
   * 
   */
  public static class Matcher extends BaseMatcher<IncompleteState.Match> {
    /**
     * Initializes the pattern matcher within an existing VIATRA Query engine.
     * If the pattern matcher is already constructed in the engine, only a light-weight reference is returned.
     * 
     * @param engine the existing VIATRA Query engine in which this matcher will be created.
     * @throws ViatraQueryRuntimeException if an error occurs during pattern matcher creation
     * 
     */
    public static IncompleteState.Matcher on(final ViatraQueryEngine engine) {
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
    public static IncompleteState.Matcher create() {
      return new Matcher();
    }

    private static final int POSITION_S = 0;

    private static final int POSITION_N = 1;

    private static final Logger LOGGER = ViatraQueryLoggingUtil.getLogger(IncompleteState.Matcher.class);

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
     * @param pN the fixed value of pattern parameter n, or null if not bound.
     * @return matches represented as a Match object.
     * 
     */
    public Collection<IncompleteState.Match> getAllMatches(final State pS, final Integer pN) {
      return rawStreamAllMatches(new Object[]{pS, pN}).collect(Collectors.toSet());
    }

    /**
     * Returns a stream of all matches of the pattern that conform to the given fixed values of some parameters.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pN the fixed value of pattern parameter n, or null if not bound.
     * @return a stream of matches represented as a Match object.
     * 
     */
    public Stream<IncompleteState.Match> streamAllMatches(final State pS, final Integer pN) {
      return rawStreamAllMatches(new Object[]{pS, pN});
    }

    /**
     * Returns an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pN the fixed value of pattern parameter n, or null if not bound.
     * @return a match represented as a Match object, or null if no match is found.
     * 
     */
    public Optional<IncompleteState.Match> getOneArbitraryMatch(final State pS, final Integer pN) {
      return rawGetOneArbitraryMatch(new Object[]{pS, pN});
    }

    /**
     * Indicates whether the given combination of specified pattern parameters constitute a valid pattern match,
     * under any possible substitution of the unspecified parameters (if any).
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pN the fixed value of pattern parameter n, or null if not bound.
     * @return true if the input is a valid (partial) match of the pattern.
     * 
     */
    public boolean hasMatch(final State pS, final Integer pN) {
      return rawHasMatch(new Object[]{pS, pN});
    }

    /**
     * Returns the number of all matches of the pattern that conform to the given fixed values of some parameters.
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pN the fixed value of pattern parameter n, or null if not bound.
     * @return the number of pattern matches found.
     * 
     */
    public int countMatches(final State pS, final Integer pN) {
      return rawCountMatches(new Object[]{pS, pN});
    }

    /**
     * Executes the given processor on an arbitrarily chosen match of the pattern that conforms to the given fixed values of some parameters.
     * Neither determinism nor randomness of selection is guaranteed.
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pN the fixed value of pattern parameter n, or null if not bound.
     * @param processor the action that will process the selected match.
     * @return true if the pattern has at least one match with the given parameter values, false if the processor was not invoked
     * 
     */
    public boolean forOneArbitraryMatch(final State pS, final Integer pN, final Consumer<? super IncompleteState.Match> processor) {
      return rawForOneArbitraryMatch(new Object[]{pS, pN}, processor);
    }

    /**
     * Returns a new (partial) match.
     * This can be used e.g. to call the matcher with a partial match.
     * <p>The returned match will be immutable. Use {@link #newEmptyMatch()} to obtain a mutable match object.
     * @param pS the fixed value of pattern parameter s, or null if not bound.
     * @param pN the fixed value of pattern parameter n, or null if not bound.
     * @return the (partial) match object.
     * 
     */
    public IncompleteState.Match newMatch(final State pS, final Integer pN) {
      return IncompleteState.Match.newMatch(pS, pN);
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
    public Stream<State> streamAllValuesOfs(final IncompleteState.Match partialMatch) {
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
    public Stream<State> streamAllValuesOfs(final Integer pN) {
      return rawStreamAllValuesOfs(new Object[]{null, pN});
    }

    /**
     * Retrieve the set of values that occur in matches for s.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfs(final IncompleteState.Match partialMatch) {
      return rawStreamAllValuesOfs(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for s.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<State> getAllValuesOfs(final Integer pN) {
      return rawStreamAllValuesOfs(new Object[]{null, pN}).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for n.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    protected Stream<Integer> rawStreamAllValuesOfn(final Object[] parameters) {
      return rawStreamAllValues(POSITION_N, parameters).map(Integer.class::cast);
    }

    /**
     * Retrieve the set of values that occur in matches for n.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Integer> getAllValuesOfn() {
      return rawStreamAllValuesOfn(emptyArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for n.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Stream<Integer> streamAllValuesOfn() {
      return rawStreamAllValuesOfn(emptyArray());
    }

    /**
     * Retrieve the set of values that occur in matches for n.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Integer> streamAllValuesOfn(final IncompleteState.Match partialMatch) {
      return rawStreamAllValuesOfn(partialMatch.toArray());
    }

    /**
     * Retrieve the set of values that occur in matches for n.
     * </p>
     * <strong>NOTE</strong>: It is important not to modify the source model while the stream is being processed.
     * If the match set of the pattern changes during processing, the contents of the stream is <strong>undefined</strong>.
     * In such cases, either rely on {@link #getAllMatches()} or collect the results of the stream in end-user code.
     *      
     * @return the Stream of all values or empty set if there are no matches
     * 
     */
    public Stream<Integer> streamAllValuesOfn(final State pS) {
      return rawStreamAllValuesOfn(new Object[]{pS, null});
    }

    /**
     * Retrieve the set of values that occur in matches for n.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Integer> getAllValuesOfn(final IncompleteState.Match partialMatch) {
      return rawStreamAllValuesOfn(partialMatch.toArray()).collect(Collectors.toSet());
    }

    /**
     * Retrieve the set of values that occur in matches for n.
     * @return the Set of all values or empty set if there are no matches
     * 
     */
    public Set<Integer> getAllValuesOfn(final State pS) {
      return rawStreamAllValuesOfn(new Object[]{pS, null}).collect(Collectors.toSet());
    }

    @Override
    protected IncompleteState.Match tupleToMatch(final Tuple t) {
      try {
          return IncompleteState.Match.newMatch((State) t.get(POSITION_S), (Integer) t.get(POSITION_N));
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in tuple not properly typed!",e);
          return null;
      }
    }

    @Override
    protected IncompleteState.Match arrayToMatch(final Object[] match) {
      try {
          return IncompleteState.Match.newMatch((State) match[POSITION_S], (Integer) match[POSITION_N]);
      } catch(ClassCastException e) {
          LOGGER.error("Element(s) in array not properly typed!",e);
          return null;
      }
    }

    @Override
    protected IncompleteState.Match arrayToMatchMutable(final Object[] match) {
      try {
          return IncompleteState.Match.newMutableMatch((State) match[POSITION_S], (Integer) match[POSITION_N]);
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
    public static IQuerySpecification<IncompleteState.Matcher> querySpecification() {
      return IncompleteState.instance();
    }
  }

  private IncompleteState() {
    super(GeneratedPQuery.INSTANCE);
  }

  /**
   * @return the singleton instance of the query specification
   * @throws ViatraQueryRuntimeException if the pattern definition could not be loaded
   * 
   */
  public static IncompleteState instance() {
    try{
        return LazyHolder.INSTANCE;
    } catch (ExceptionInInitializerError err) {
        throw processInitializerError(err);
    }
  }

  @Override
  protected IncompleteState.Matcher instantiate(final ViatraQueryEngine engine) {
    return IncompleteState.Matcher.on(engine);
  }

  @Override
  public IncompleteState.Matcher instantiate() {
    return IncompleteState.Matcher.create();
  }

  @Override
  public IncompleteState.Match newEmptyMatch() {
    return IncompleteState.Match.newEmptyMatch();
  }

  @Override
  public IncompleteState.Match newMatch(final Object... parameters) {
    return IncompleteState.Match.newMatch((State) parameters[0], (Integer) parameters[1]);
  }

  /**
   * Inner class allowing the singleton instance of {@link IncompleteState} to be created 
   *     <b>not</b> at the class load time of the outer class, 
   *     but rather at the first call to {@link IncompleteState#instance()}.
   * 
   * <p> This workaround is required e.g. to support recursion.
   * 
   */
  private static class LazyHolder {
    private static final IncompleteState INSTANCE = new IncompleteState();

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
    private static final IncompleteState.GeneratedPQuery INSTANCE = new GeneratedPQuery();

    private final PParameter parameter_s = new PParameter("s", "FSMPackage.State", new EClassTransitiveInstancesKey((EClass)getClassifierLiteralSafe("http://www.example.org/fsm", "State")), PParameterDirection.INOUT);

    private final PParameter parameter_n = new PParameter("n", "java.lang.Integer", new JavaTransitiveInstancesKey(java.lang.Integer.class), PParameterDirection.INOUT);

    private final List<PParameter> parameters = Arrays.asList(parameter_s, parameter_n);

    private GeneratedPQuery() {
      super(PVisibility.PUBLIC);
    }

    @Override
    public String getFullyQualifiedName() {
      return "fsm.viatra.queries.incompleteState";
    }

    @Override
    public List<String> getParameterNames() {
      return Arrays.asList("s","n");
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
          PVariable var_n = body.getOrCreateVariableByName("n");
          PVariable var___0_ = body.getOrCreateVariableByName("_<0>");
          new TypeConstraint(body, Tuples.flatTupleOf(var_s), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "State")));
          new TypeFilterConstraint(body, Tuples.flatTupleOf(var_n), new JavaTransitiveInstancesKey(java.lang.Integer.class));
          body.setSymbolicParameters(Arrays.<ExportedParameter>asList(
             new ExportedParameter(body, var_s, parameter_s),
             new ExportedParameter(body, var_n, parameter_n)
          ));
          // 	State(s)
          new TypeConstraint(body, Tuples.flatTupleOf(var_s), new EClassTransitiveInstancesKey((EClass)getClassifierLiteral("http://www.example.org/fsm", "State")));
          // 	n == count find outgoing(s, _)
          PVariable var__virtual_0_ = body.getOrCreateVariableByName(".virtual{0}");
          new PatternMatchCounter(body, Tuples.flatTupleOf(var_s, var___0_), Outgoing.instance().getInternalQueryRepresentation(), var__virtual_0_);
          new Equality(body, var_n, var__virtual_0_);
          // 	check(n != 2)
          new ExpressionEvaluation(body, new IExpressionEvaluator() {
          
              @Override
              public String getShortDescription() {
                  return "Expression evaluation from pattern incompleteState";
              }
              
              @Override
              public Iterable<String> getInputParameterNames() {
                  return Arrays.asList("n");}
          
              @Override
              public Object evaluateExpression(IValueProvider provider) throws Exception {
                  Integer n = (Integer) provider.getValue("n");
                  return evaluateExpression_1_1(n);
              }
          },  null, false);
          bodies.add(body);
      }
      return bodies;
    }
  }

  private static boolean evaluateExpression_1_1(final Integer n) {
    return ((n).intValue() != 2);
  }
}
