/**
 */
package FSMPackage.impl;

import FSMPackage.Automaton;
import FSMPackage.FSMPackagePackage;
import FSMPackage.FSMPackageTables;
import FSMPackage.State;

import FSMPackage.Tag;
import FSMPackage.Transition;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;
import org.eclipse.ocl.pivot.StandardLibrary;
import org.eclipse.ocl.pivot.evaluation.Executor;
import org.eclipse.ocl.pivot.ids.IdResolver;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorSingleIterationManager;
import org.eclipse.ocl.pivot.library.AbstractBinaryOperation;
import org.eclipse.ocl.pivot.library.LibraryIteration.LibraryIterationExtension;
import org.eclipse.ocl.pivot.library.collection.CollectionIncludesOperation;
import org.eclipse.ocl.pivot.library.collection.CollectionSizeOperation;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.messages.PivotMessages;
import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.InvalidValueException;
import org.eclipse.ocl.pivot.values.OrderedSetValue;
import org.eclipse.ocl.pivot.values.OrderedSetValue.Accumulator;
import org.eclipse.ocl.pivot.values.SequenceValue;

/**
 * <!-- begin-user-doc --> An implementation of the model object
 * '<em><b>Automaton</b></em>'. <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link FSMPackage.impl.AutomatonImpl#getStates <em>States</em>}</li>
 *   <li>{@link FSMPackage.impl.AutomatonImpl#getTransitions <em>Transitions</em>}</li>
 *   <li>{@link FSMPackage.impl.AutomatonImpl#getTags <em>Tags</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AutomatonImpl extends NamedElementImpl implements Automaton {
	/**
	 * The cached value of the '{@link #getStates() <em>States</em>}' containment reference list.
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @see #getStates()
	 * @generated
	 * @ordered
	 */
	protected EList<State> states;

	/**
	 * The cached value of the '{@link #getTransitions() <em>Transitions</em>}' containment reference list.
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @see #getTransitions()
	 * @generated
	 * @ordered
	 */
	protected EList<Transition> transitions;

	/**
	 * The cached value of the '{@link #getTags() <em>Tags</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTags()
	 * @generated
	 * @ordered
	 */
	protected EList<Tag> tags;

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	protected AutomatonImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FSMPackagePackage.Literals.AUTOMATON;
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<State> getStates() {
		if (states == null) {
			states = new EObjectContainmentEList<State>(State.class, this, FSMPackagePackage.AUTOMATON__STATES);
		}
		return states;
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Transition> getTransitions() {
		if (transitions == null) {
			transitions = new EObjectContainmentEList<Transition>(Transition.class, this, FSMPackagePackage.AUTOMATON__TRANSITIONS);
		}
		return transitions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Tag> getTags() {
		if (tags == null) {
			tags = new EObjectContainmentEList<Tag>(Tag.class, this, FSMPackagePackage.AUTOMATON__TAGS);
		}
		return tags;
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean UniqueStateNames(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Automaton::UniqueStateNames";
		try {
			/**
			 *
			 * inv UniqueStateNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.states->isUnique(name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, FSMPackagePackage.Literals.AUTOMATON___UNIQUE_STATE_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, FSMPackageTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				final /*@NonInvalid*/ List<State> states = this.getStates();
				final /*@NonInvalid*/ OrderedSetValue BOXED_states = idResolver.createOrderedSetOfAll(FSMPackageTables.ORD_CLSSid_State, states);
				/*@Thrown*/ org.eclipse.ocl.pivot.values.SetValue.Accumulator accumulator = ValueUtil.createSetAccumulatorValue(FSMPackageTables.ORD_CLSSid_State);
				Iterator<Object> ITERATOR__1 = BOXED_states.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR__1.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ State _1 = (State)ITERATOR__1.next();
					/**
					 * name
					 */
					final /*@NonInvalid*/ String name = _1.getName();
					//
					if (accumulator.includes(name) == ValueUtil.TRUE_VALUE) {
						result = false;
						break;			// Abort after second find
					}
					else {
						accumulator.add(name);
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, result, FSMPackageTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean AtLeastOneFinalState(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Automaton::AtLeastOneFinalState";
		try {
			/**
			 *
			 * inv AtLeastOneFinalState:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[?] = self.states->exists(isFinal)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, FSMPackagePackage.Literals.AUTOMATON___AT_LEAST_ONE_FINAL_STATE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, FSMPackageTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				final /*@NonInvalid*/ List<State> states = this.getStates();
				final /*@NonInvalid*/ OrderedSetValue BOXED_states = idResolver.createOrderedSetOfAll(FSMPackageTables.ORD_CLSSid_State, states);
				/*@Thrown*/ Object accumulator = ValueUtil.FALSE_VALUE;
				Iterator<Object> ITERATOR__1 = BOXED_states.iterator();
				/*@NonInvalid*/ Boolean result;
				while (true) {
					if (!ITERATOR__1.hasNext()) {
						if (accumulator == ValueUtil.FALSE_VALUE) {
							result = ValueUtil.FALSE_VALUE;
						}
						else {
							throw (InvalidValueException)accumulator;
						}
						break;
					}
					/*@NonInvalid*/ State _1 = (State)ITERATOR__1.next();
					/**
					 * isFinal
					 */
					final /*@NonInvalid*/ boolean isFinal = _1.isIsFinal();
					//
					if (isFinal) {					// Normal successful body evaluation result
						result = ValueUtil.TRUE_VALUE;
						break;														// Stop immediately
					}
					else if (!isFinal) {				// Normal unsuccessful body evaluation result
						;															// Carry on
					}
					else {															// Impossible badly typed result
						accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "exists");
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, result, FSMPackageTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean SingleInitialState(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Automaton::SingleInitialState";
		try {
			/**
			 *
			 * inv SingleInitialState:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[1] = self.states->select(isInitial)
			 *         ->size() = 1
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, FSMPackagePackage.Literals.AUTOMATON___SINGLE_INITIAL_STATE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, FSMPackageTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				final /*@NonInvalid*/ List<State> states = this.getStates();
				final /*@NonInvalid*/ OrderedSetValue BOXED_states = idResolver.createOrderedSetOfAll(FSMPackageTables.ORD_CLSSid_State, states);
				/*@Thrown*/ Accumulator accumulator = ValueUtil.createOrderedSetAccumulatorValue(FSMPackageTables.ORD_CLSSid_State_0);
				Iterator<Object> ITERATOR__1 = BOXED_states.iterator();
				/*@NonInvalid*/ OrderedSetValue select;
				while (true) {
					if (!ITERATOR__1.hasNext()) {
						select = accumulator;
						break;
					}
					/*@NonInvalid*/ State _1 = (State)ITERATOR__1.next();
					/**
					 * isInitial
					 */
					final /*@NonInvalid*/ boolean isInitial = _1.isIsInitial();
					//
					if (isInitial) {
						accumulator.add(_1);
					}
				}
				final /*@NonInvalid*/ IntegerValue size = CollectionSizeOperation.INSTANCE.evaluate(select);
				final /*@NonInvalid*/ boolean result = size.equals(FSMPackageTables.INT_1);
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, result, FSMPackageTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean AllStatesReachable(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Automaton::AllStatesReachable";
		try {
			/**
			 *
			 * inv AllStatesReachable:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let
			 *         result : Boolean[?] = self.states->forAll(s | s.isInitial or
			 *           self.states->select(isInitial)
			 *           ->closure(outgoingTransitions.targetState)
			 *           ->includes(s))
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, FSMPackagePackage.Literals.AUTOMATON___ALL_STATES_REACHABLE__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, FSMPackageTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				/*@Caught*/ Object CAUGHT_result;
				try {
					final /*@NonInvalid*/ List<State> states = this.getStates();
					final /*@NonInvalid*/ OrderedSetValue BOXED_states = idResolver.createOrderedSetOfAll(FSMPackageTables.ORD_CLSSid_State, states);
					/*@Thrown*/ Object accumulator = ValueUtil.TRUE_VALUE;
					Iterator<Object> ITERATOR_s = BOXED_states.iterator();
					/*@Thrown*/ Boolean result;
					while (true) {
						if (!ITERATOR_s.hasNext()) {
							if (accumulator == null) {
								result = null;
							}
							else if (accumulator == ValueUtil.TRUE_VALUE) {
								result = ValueUtil.TRUE_VALUE;
							}
							else {
								throw (InvalidValueException)accumulator;
							}
							break;
						}
						/*@NonInvalid*/ State s = (State)ITERATOR_s.next();
						/**
						 * s.isInitial or
						 * self.states->select(isInitial)
						 * ->closure(outgoingTransitions.targetState)
						 * ->includes(s)
						 */
						final /*@NonInvalid*/ StandardLibrary standardLibrary = idResolver.getStandardLibrary();
						/*@Caught*/ Object CAUGHT_or;
						try {
							final /*@NonInvalid*/ boolean isInitial = s.isIsInitial();
							final /*@Thrown*/ Boolean or;
							if (isInitial) {
								or = ValueUtil.TRUE_VALUE;
							}
							else {
								/*@Caught*/ Object CAUGHT_includes;
								try {
									/*@Thrown*/ Accumulator accumulator_0 = ValueUtil.createOrderedSetAccumulatorValue(FSMPackageTables.ORD_CLSSid_State_0);
									Iterator<Object> ITERATOR__1 = BOXED_states.iterator();
									/*@NonInvalid*/ OrderedSetValue select;
									while (true) {
										if (!ITERATOR__1.hasNext()) {
											select = accumulator_0;
											break;
										}
										/*@NonInvalid*/ State _1 = (State)ITERATOR__1.next();
										/**
										 * isInitial
										 */
										final /*@NonInvalid*/ boolean isInitial_0 = _1.isIsInitial();
										//
										if (isInitial_0) {
											accumulator_0.add(_1);
										}
									}
									final org.eclipse.ocl.pivot.Class TYPE_closure_0 = executor.getStaticTypeOfValue(null, select);
									final LibraryIterationExtension IMPL_closure_0 = (LibraryIterationExtension)TYPE_closure_0.lookupImplementation(standardLibrary, OCLstdlibTables.Operations._OrderedSet__closure);
									final /*@NonNull*/ Object ACC_closure_0 = IMPL_closure_0.createAccumulatorValue(executor, FSMPackageTables.ORD_CLSSid_State_0, FSMPackageTables.SEQ_CLSSid_State);
									/**
									 * Implementation of the iterator body.
									 */
									final AbstractBinaryOperation BODY_closure_0 = new AbstractBinaryOperation() {
										/**
										 * outgoingTransitions.targetState
										 */
										@Override
										public /*@Nullable*/ Object evaluate(final Executor executor, final TypeId typeId, final /*@Nullable*/ Object select, final /*@NonInvalid*/ Object _1_1) {
											final /*@NonInvalid*/ State CAST_null = (State)_1_1;
											if (CAST_null == null) {
												throw new InvalidValueException("Null source for \'\'http://www.example.org/fsm\'::State::outgoingTransitions\'");
											}
											final /*@Thrown*/ List<Transition> outgoingTransitions = CAST_null.getOutgoingTransitions();
											final /*@Thrown*/ OrderedSetValue BOXED_outgoingTransitions = idResolver.createOrderedSetOfAll(FSMPackageTables.ORD_CLSSid_Transition, outgoingTransitions);
											/*@Thrown*/ org.eclipse.ocl.pivot.values.SequenceValue.Accumulator accumulator_1 = ValueUtil.createSequenceAccumulatorValue(FSMPackageTables.SEQ_CLSSid_State);
											Iterator<Object> ITERATOR__1_0 = BOXED_outgoingTransitions.iterator();
											/*@Thrown*/ SequenceValue collect;
											while (true) {
												if (!ITERATOR__1_0.hasNext()) {
													collect = accumulator_1;
													break;
												}
												/*@NonInvalid*/ Transition _1_0 = (Transition)ITERATOR__1_0.next();
												/**
												 * targetState
												 */
												final /*@NonInvalid*/ State targetState = _1_0.getTargetState();
												//
												accumulator_1.add(targetState);
											}
											return collect;
										}
									};
									final ExecutorSingleIterationManager MGR_closure_0 = new ExecutorSingleIterationManager(executor, FSMPackageTables.ORD_CLSSid_State_0, BODY_closure_0, select, ACC_closure_0);
									final /*@Thrown*/ OrderedSetValue closure = (OrderedSetValue)IMPL_closure_0.evaluateIteration(MGR_closure_0);
									final /*@Thrown*/ boolean includes = CollectionIncludesOperation.INSTANCE.evaluate(closure, s).booleanValue();
									CAUGHT_includes = includes;
								}
								catch (Exception e) {
									CAUGHT_includes = ValueUtil.createInvalidValue(e);
								}
								if (CAUGHT_includes == ValueUtil.TRUE_VALUE) {
									or = ValueUtil.TRUE_VALUE;
								}
								else {
									if (CAUGHT_includes instanceof InvalidValueException) {
										throw (InvalidValueException)CAUGHT_includes;
									}
									or = ValueUtil.FALSE_VALUE;
								}
							}
							CAUGHT_or = or;
						}
						catch (Exception e) {
							CAUGHT_or = ValueUtil.createInvalidValue(e);
						}
						//
						if (CAUGHT_or == ValueUtil.FALSE_VALUE) {					// Normal unsuccessful body evaluation result
							result = ValueUtil.FALSE_VALUE;
							break;														// Stop immediately
						}
						else if (CAUGHT_or == ValueUtil.TRUE_VALUE) {				// Normal successful body evaluation result
							;															// Carry on
						}
						else if (CAUGHT_or == null) {								// Abnormal null body evaluation result
							if (accumulator == ValueUtil.TRUE_VALUE) {
								accumulator = null;										// Cache a null failure
							}
						}
						else if (CAUGHT_or instanceof InvalidValueException) {		// Abnormal exception evaluation result
							accumulator = CAUGHT_or;									// Cache an exception failure
						}
						else {															// Impossible badly typed result
							accumulator = new InvalidValueException(PivotMessages.NonBooleanBody, "forAll");
						}
					}
					CAUGHT_result = result;
				}
				catch (Exception e) {
					CAUGHT_result = ValueUtil.createInvalidValue(e);
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, CAUGHT_result, FSMPackageTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean UniqueTransitionNames(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Automaton::UniqueTransitionNames";
		try {
			/**
			 *
			 * inv UniqueTransitionNames:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.transitions->isUnique(name)
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IdResolver idResolver = executor.getIdResolver();
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, FSMPackagePackage.Literals.AUTOMATON___UNIQUE_TRANSITION_NAMES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, FSMPackageTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				final /*@NonInvalid*/ List<Transition> transitions = this.getTransitions();
				final /*@NonInvalid*/ OrderedSetValue BOXED_transitions = idResolver.createOrderedSetOfAll(FSMPackageTables.ORD_CLSSid_Transition, transitions);
				/*@Thrown*/ org.eclipse.ocl.pivot.values.SetValue.Accumulator accumulator = ValueUtil.createSetAccumulatorValue(FSMPackageTables.ORD_CLSSid_Transition);
				Iterator<Object> ITERATOR__1 = BOXED_transitions.iterator();
				/*@NonInvalid*/ boolean result;
				while (true) {
					if (!ITERATOR__1.hasNext()) {
						result = true;
						break;
					}
					/*@NonInvalid*/ Transition _1 = (Transition)ITERATOR__1.next();
					/**
					 * name
					 */
					final /*@NonInvalid*/ String name = _1.getName();
					//
					if (accumulator.includes(name) == ValueUtil.TRUE_VALUE) {
						result = false;
						break;			// Abort after second find
					}
					else {
						accumulator.add(name);
					}
				}
				final /*@NonInvalid*/ boolean logDiagnostic = CGStringLogDiagnosticOperation.INSTANCE.evaluate(executor, TypeId.BOOLEAN, constraintName, this, (Object)null, diagnostics, context, (Object)null, severity_0, result, FSMPackageTables.INT_0).booleanValue();
				IF_le = logDiagnostic;
			}
			return IF_le;
		}
		catch (Throwable e) {
			return ValueUtil.validationFailedDiagnostic(constraintName, this, diagnostics, context, e);
		}
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case FSMPackagePackage.AUTOMATON__STATES:
				return ((InternalEList<?>)getStates()).basicRemove(otherEnd, msgs);
			case FSMPackagePackage.AUTOMATON__TRANSITIONS:
				return ((InternalEList<?>)getTransitions()).basicRemove(otherEnd, msgs);
			case FSMPackagePackage.AUTOMATON__TAGS:
				return ((InternalEList<?>)getTags()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case FSMPackagePackage.AUTOMATON__STATES:
				return getStates();
			case FSMPackagePackage.AUTOMATON__TRANSITIONS:
				return getTransitions();
			case FSMPackagePackage.AUTOMATON__TAGS:
				return getTags();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case FSMPackagePackage.AUTOMATON__STATES:
				getStates().clear();
				getStates().addAll((Collection<? extends State>)newValue);
				return;
			case FSMPackagePackage.AUTOMATON__TRANSITIONS:
				getTransitions().clear();
				getTransitions().addAll((Collection<? extends Transition>)newValue);
				return;
			case FSMPackagePackage.AUTOMATON__TAGS:
				getTags().clear();
				getTags().addAll((Collection<? extends Tag>)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case FSMPackagePackage.AUTOMATON__STATES:
				getStates().clear();
				return;
			case FSMPackagePackage.AUTOMATON__TRANSITIONS:
				getTransitions().clear();
				return;
			case FSMPackagePackage.AUTOMATON__TAGS:
				getTags().clear();
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case FSMPackagePackage.AUTOMATON__STATES:
				return states != null && !states.isEmpty();
			case FSMPackagePackage.AUTOMATON__TRANSITIONS:
				return transitions != null && !transitions.isEmpty();
			case FSMPackagePackage.AUTOMATON__TAGS:
				return tags != null && !tags.isEmpty();
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case FSMPackagePackage.AUTOMATON___AT_LEAST_ONE_FINAL_STATE__DIAGNOSTICCHAIN_MAP:
				return AtLeastOneFinalState((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case FSMPackagePackage.AUTOMATON___UNIQUE_TRANSITION_NAMES__DIAGNOSTICCHAIN_MAP:
				return UniqueTransitionNames((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case FSMPackagePackage.AUTOMATON___UNIQUE_STATE_NAMES__DIAGNOSTICCHAIN_MAP:
				return UniqueStateNames((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case FSMPackagePackage.AUTOMATON___SINGLE_INITIAL_STATE__DIAGNOSTICCHAIN_MAP:
				return SingleInitialState((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
			case FSMPackagePackage.AUTOMATON___ALL_STATES_REACHABLE__DIAGNOSTICCHAIN_MAP:
				return AllStatesReachable((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

} // AutomatonImpl
