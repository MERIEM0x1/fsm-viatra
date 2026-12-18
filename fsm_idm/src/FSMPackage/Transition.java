/**
 */
package FSMPackage;

/**
 * <!-- begin-user-doc --> A representation of the model object
 * '<em><b>Transition</b></em>'. <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link FSMPackage.Transition#isGarde <em>Garde</em>}</li>
 *   <li>{@link FSMPackage.Transition#getSourceState <em>Source State</em>}</li>
 *   <li>{@link FSMPackage.Transition#getTargetState <em>Target State</em>}</li>
 * </ul>
 *
 * @see FSMPackage.FSMPackagePackage#getTransition()
 * @model
 * @generated
 */
public interface Transition extends NamedElement {
	/**
	 * Returns the value of the '<em><b>Garde</b></em>' attribute. <!--
	 * begin-user-doc --> <!-- end-user-doc -->
	 * 
	 * @return the value of the '<em>Garde</em>' attribute.
	 * @see #setGarde(boolean)
	 * @see FSMPackage.FSMPackagePackage#getTransition_Garde()
	 * @model required="true"
	 * @generated
	 */
	boolean isGarde();

	/**
	 * Sets the value of the '{@link FSMPackage.Transition#isGarde <em>Garde</em>}' attribute.
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @param value the new value of the '<em>Garde</em>' attribute.
	 * @see #isGarde()
	 * @generated
	 */
	void setGarde(boolean value);

	/**
	 * Returns the value of the '<em><b>Source State</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link FSMPackage.State#getOutgoingTransitions <em>Outgoing Transitions</em>}'.
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @return the value of the '<em>Source State</em>' reference.
	 * @see #setSourceState(State)
	 * @see FSMPackage.FSMPackagePackage#getTransition_SourceState()
	 * @see FSMPackage.State#getOutgoingTransitions
	 * @model opposite="outgoingTransitions" required="true"
	 * @generated
	 */
	State getSourceState();

	/**
	 * Sets the value of the '{@link FSMPackage.Transition#getSourceState <em>Source State</em>}' reference.
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source State</em>' reference.
	 * @see #getSourceState()
	 * @generated
	 */
	void setSourceState(State value);

	/**
	 * Returns the value of the '<em><b>Target State</b></em>' reference. <!--
	 * begin-user-doc --> <!-- end-user-doc -->
	 * 
	 * @return the value of the '<em>Target State</em>' reference.
	 * @see #setTargetState(State)
	 * @see FSMPackage.FSMPackagePackage#getTransition_TargetState()
	 * @model required="true"
	 * @generated
	 */
	State getTargetState();

	/**
	 * Sets the value of the '{@link FSMPackage.Transition#getTargetState <em>Target State</em>}' reference.
	 * <!-- begin-user-doc --> <!-- end-user-doc -->
	 * @param value the new value of the '<em>Target State</em>' reference.
	 * @see #getTargetState()
	 * @generated
	 */
	void setTargetState(State value);

} // Transition
