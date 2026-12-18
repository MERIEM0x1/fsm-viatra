/**
 */
package FSMPackage;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc --> A representation of the model object
 * '<em><b>State</b></em>'. <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link FSMPackage.State#isIsInitial <em>Is Initial</em>}</li>
 *   <li>{@link FSMPackage.State#isIsFinal <em>Is Final</em>}</li>
 *   <li>{@link FSMPackage.State#isRepresenter <em>Representer</em>}</li>
 *   <li>{@link FSMPackage.State#getOutgoingTransitions <em>Outgoing Transitions</em>}</li>
 * </ul>
 *
 * @see FSMPackage.FSMPackagePackage#getState()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='DeterministicTransitions'"
 * @generated
 */
public interface State extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Is Initial</b></em>' attribute. <!--
	 * begin-user-doc --> <!-- end-user-doc -->
	 * 
	 * @return the value of the '<em>Is Initial</em>' attribute.
	 * @see #setIsInitial(boolean)
	 * @see FSMPackage.FSMPackagePackage#getState_IsInitial()
	 * @model required="true"
	 * @generated
	 */
	boolean isIsInitial();

	/**
	 * Sets the value of the '{@link FSMPackage.State#isIsInitial <em>Is Initial</em>}' attribute.
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @param value the new value of the '<em>Is Initial</em>' attribute.
	 * @see #isIsInitial()
	 * @generated
	 */
	void setIsInitial(boolean value);

	/**
	 * Returns the value of the '<em><b>Is Final</b></em>' attribute. <!--
	 * begin-user-doc --> <!-- end-user-doc -->
	 * 
	 * @return the value of the '<em>Is Final</em>' attribute.
	 * @see #setIsFinal(boolean)
	 * @see FSMPackage.FSMPackagePackage#getState_IsFinal()
	 * @model required="true"
	 * @generated
	 */
	boolean isIsFinal();

	/**
	 * Sets the value of the '{@link FSMPackage.State#isIsFinal <em>Is Final</em>}' attribute.
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @param value the new value of the '<em>Is Final</em>' attribute.
	 * @see #isIsFinal()
	 * @generated
	 */
	void setIsFinal(boolean value);

	/**
	 * Returns the value of the '<em><b>Representer</b></em>' attribute.
	 * The default value is <code>"false"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * <!-- begin-model-doc -->
	 * Vrai si l'etat est elu representant de sa classe d'equivalence : il remplace tous les etats qui lui sont equivalents (attribut technique de la minimisation Henshin).
	 * <!-- end-model-doc -->
	 * @return the value of the '<em>Representer</em>' attribute.
	 * @see #setRepresenter(boolean)
	 * @see FSMPackage.FSMPackagePackage#getState_Representer()
	 * @model default="false"
	 * @generated
	 */
	boolean isRepresenter();

	/**
	 * Sets the value of the '{@link FSMPackage.State#isRepresenter <em>Representer</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Representer</em>' attribute.
	 * @see #isRepresenter()
	 * @generated
	 */
	void setRepresenter(boolean value);

	/**
	 * Returns the value of the '<em><b>Outgoing Transitions</b></em>' reference
	 * list. The list contents are of type {@link FSMPackage.Transition}. It is
	 * bidirectional and its opposite is
	 * '{@link FSMPackage.Transition#getSourceState <em>Source State</em>}'. <!--
	 * begin-user-doc --> <!-- end-user-doc -->
	 * 
	 * @return the value of the '<em>Outgoing Transitions</em>' reference list.
	 * @see FSMPackage.FSMPackagePackage#getState_OutgoingTransitions()
	 * @see FSMPackage.Transition#getSourceState
	 * @model opposite="sourceState"
	 * @generated
	 */
	EList<Transition> getOutgoingTransitions();

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.outgoingTransitions-&gt;size() = 2'"
	 * @generated
	 */
	boolean CompleteTransitions(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.outgoingTransitions-&gt;isUnique(garde)'"
	 * @generated
	 */
	boolean DeterministicTransitions(DiagnosticChain diagnostics, Map<Object, Object> context);

} // State
