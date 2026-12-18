/**
 */
package FSMPackage;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc --> A representation of the model object
 * '<em><b>Automaton</b></em>'. <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link FSMPackage.Automaton#getStates <em>States</em>}</li>
 *   <li>{@link FSMPackage.Automaton#getTransitions <em>Transitions</em>}</li>
 *   <li>{@link FSMPackage.Automaton#getTags <em>Tags</em>}</li>
 * </ul>
 *
 * @see FSMPackage.FSMPackagePackage#getAutomaton()
 * @model annotation="http://www.obeo.fr/dsl/dnc/archetype archetype='Thing'"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore constraints='AllStatesReachable'"
 * @generated
 */
public interface Automaton extends NamedElement {
	/**
	 * Returns the value of the '<em><b>States</b></em>' containment reference list.
	 * The list contents are of type {@link FSMPackage.State}.
	 * <!-- begin-user-doc
	 * --> <!-- end-user-doc -->
	 * @return the value of the '<em>States</em>' containment reference list.
	 * @see FSMPackage.FSMPackagePackage#getAutomaton_States()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<State> getStates();

	/**
	 * Returns the value of the '<em><b>Transitions</b></em>' containment reference
	 * list. The list contents are of type {@link FSMPackage.Transition}. <!--
	 * begin-user-doc --> <!-- end-user-doc -->
	 * 
	 * @return the value of the '<em>Transitions</em>' containment reference list.
	 * @see FSMPackage.FSMPackagePackage#getAutomaton_Transitions()
	 * @model containment="true"
	 * @generated
	 */
	EList<Transition> getTransitions();

	/**
	 * Returns the value of the '<em><b>Tags</b></em>' containment reference list.
	 * The list contents are of type {@link FSMPackage.Tag}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Marques auxiliaires utilisees uniquement pendant la minimisation Henshin (vide avant et apres la transformation).
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Tags</em>' containment reference list.
	 * @see FSMPackage.FSMPackagePackage#getAutomaton_Tags()
	 * @model containment="true"
	 * @generated
	 */
	EList<Tag> getTags();

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.states-&gt;isUnique(name)'"
	 * @generated
	 */
	boolean UniqueStateNames(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.states-&gt;exists(isFinal)'"
	 * @generated
	 */
	boolean AtLeastOneFinalState(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.states-&gt;select(isInitial)-&gt;size() = 1'"
	 * @generated
	 */
	boolean SingleInitialState(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.states-&gt;forAll(s | s.isInitial or self.states-&gt;select(isInitial)-&gt;closure(outgoingTransitions.targetState)-&gt;includes(s))'"
	 * @generated
	 */
	boolean AllStatesReachable(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.transitions-&gt;isUnique(name)'"
	 * @generated
	 */
	boolean UniqueTransitionNames(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Automaton
