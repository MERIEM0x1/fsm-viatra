/**
 */
package FSMPackage.util;

import FSMPackage.*;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

/**
 * <!-- begin-user-doc --> The <b>Validator</b> for the model. <!-- end-user-doc
 * -->
 * 
 * @see FSMPackage.FSMPackagePackage
 * @generated
 */
public class FSMPackageValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	public static final FSMPackageValidator INSTANCE = new FSMPackageValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "FSMPackage";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique State Names' of 'Automaton'.
	 * <!-- begin-user-doc --> <!--
	 * end-user-doc -->
	 * @generated
	 */
	public static final int AUTOMATON__UNIQUE_STATE_NAMES = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'At Least One Final State' of 'Automaton'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int AUTOMATON__AT_LEAST_ONE_FINAL_STATE = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Single Initial State' of 'Automaton'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int AUTOMATON__SINGLE_INITIAL_STATE = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'All States Reachable' of 'Automaton'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int AUTOMATON__ALL_STATES_REACHABLE = 5;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Complete Transitions' of 'State'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int STATE__COMPLETE_TRANSITIONS = 6;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Deterministic Transitions' of 'State'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int STATE__DETERMINISTIC_TRANSITIONS = 7;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Distinct States' of 'Tag'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int TAG__DISTINCT_STATES = 8;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Transition Names' of 'Automaton'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int AUTOMATON__UNIQUE_TRANSITION_NAMES = 2;

	/**
	 * A constant with a fixed name that can be used as the base value for
	 * additional hand written constants. <!-- begin-user-doc --> <!-- end-user-doc
	 * -->
	 * 
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 8;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch. <!-- begin-user-doc --> <!-- end-user-doc
	 * -->
	 * 
	 * @generated
	 */
	public FSMPackageValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc --> <!--
	 * end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
	  return FSMPackagePackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
			case FSMPackagePackage.NAMED_ELEMENT:
				return validateNamedElement((NamedElement)value, diagnostics, context);
			case FSMPackagePackage.AUTOMATON:
				return validateAutomaton((Automaton)value, diagnostics, context);
			case FSMPackagePackage.STATE:
				return validateState((State)value, diagnostics, context);
			case FSMPackagePackage.TRANSITION:
				return validateTransition((Transition)value, diagnostics, context);
			case FSMPackagePackage.TAG:
				return validateTag((Tag)value, diagnostics, context);
			default:
				return true;
		}
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateNamedElement(NamedElement namedElement, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(namedElement, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAutomaton(Automaton automaton, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(automaton, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(automaton, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(automaton, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(automaton, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(automaton, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(automaton, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(automaton, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(automaton, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(automaton, diagnostics, context);
		if (result || diagnostics != null) result &= validateAutomaton_AllStatesReachable(automaton, diagnostics, context);
		if (result || diagnostics != null) result &= validateAutomaton_AtLeastOneFinalState(automaton, diagnostics, context);
		if (result || diagnostics != null) result &= validateAutomaton_UniqueTransitionNames(automaton, diagnostics, context);
		if (result || diagnostics != null) result &= validateAutomaton_UniqueStateNames(automaton, diagnostics, context);
		if (result || diagnostics != null) result &= validateAutomaton_SingleInitialState(automaton, diagnostics, context);
		return result;
	}

	/**
	 * Validates the AllStatesReachable constraint of '<em>Automaton</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateAutomaton_AllStatesReachable(Automaton automaton, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return automaton.AllStatesReachable(diagnostics, context);
	}

	/**
	 * Validates the UniqueTransitionNames constraint of '<em>Automaton</em>'. <!--
	 * begin-user-doc --> <!-- end-user-doc -->
	 * 
	 * @generated
	 */
	public boolean validateAutomaton_UniqueTransitionNames(Automaton automaton, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return automaton.UniqueTransitionNames(diagnostics, context);
	}

	/**
	 * Validates the UniqueStateNames constraint of '<em>Automaton</em>'. <!--
	 * begin-user-doc --> <!-- end-user-doc -->
	 * 
	 * @generated
	 */
	public boolean validateAutomaton_UniqueStateNames(Automaton automaton, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return automaton.UniqueStateNames(diagnostics, context);
	}

	/**
	 * Validates the AtLeastOneFinalState constraint of '<em>Automaton</em>'. <!--
	 * begin-user-doc --> <!-- end-user-doc -->
	 * 
	 * @generated
	 */
	public boolean validateAutomaton_AtLeastOneFinalState(Automaton automaton, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return automaton.AtLeastOneFinalState(diagnostics, context);
	}

	/**
	 * Validates the SingleInitialState constraint of '<em>Automaton</em>'. <!--
	 * begin-user-doc --> <!-- end-user-doc -->
	 * 
	 * @generated
	 */
	public boolean validateAutomaton_SingleInitialState(Automaton automaton, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return automaton.SingleInitialState(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateState(State state, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(state, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(state, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(state, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(state, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(state, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(state, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(state, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(state, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(state, diagnostics, context);
		if (result || diagnostics != null) result &= validateState_DeterministicTransitions(state, diagnostics, context);
		if (result || diagnostics != null) result &= validateState_CompleteTransitions(state, diagnostics, context);
		return result;
	}

	/**
	 * Validates the DeterministicTransitions constraint of '<em>State</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateState_DeterministicTransitions(State state, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return state.DeterministicTransitions(diagnostics, context);
	}

	/**
	 * Validates the CompleteTransitions constraint of '<em>State</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateState_CompleteTransitions(State state, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return state.CompleteTransitions(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTransition(Transition transition, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(transition, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTag(Tag tag, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(tag, diagnostics, context)) return false;
		boolean result = validate_EveryMultiplicityConforms(tag, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryDataValueConforms(tag, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryReferenceIsContained(tag, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryBidirectionalReferenceIsPaired(tag, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryProxyResolves(tag, diagnostics, context);
		if (result || diagnostics != null) result &= validate_UniqueID(tag, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryKeyUnique(tag, diagnostics, context);
		if (result || diagnostics != null) result &= validate_EveryMapEntryUnique(tag, diagnostics, context);
		if (result || diagnostics != null) result &= validateTag_DistinctStates(tag, diagnostics, context);
		return result;
	}

	/**
	 * Validates the DistinctStates constraint of '<em>Tag</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTag_DistinctStates(Tag tag, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return tag.DistinctStates(diagnostics, context);
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} // FSMPackageValidator
