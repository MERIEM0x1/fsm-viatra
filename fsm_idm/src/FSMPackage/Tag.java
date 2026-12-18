/**
 */
package FSMPackage;

import java.util.Map;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Tag</b></em>'.
 * <!-- end-user-doc -->
 *
 * <!-- begin-model-doc -->
 * Couple d'etats (firstState, secondState) de la table de Moore ; distinguished = true si les deux etats sont distinguables.
 * <!-- end-model-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link FSMPackage.Tag#isDistinguished <em>Distinguished</em>}</li>
 *   <li>{@link FSMPackage.Tag#getFirstState <em>First State</em>}</li>
 *   <li>{@link FSMPackage.Tag#getSecondState <em>Second State</em>}</li>
 * </ul>
 *
 * @see FSMPackage.FSMPackagePackage#getTag()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='DistinctStates'"
 * @generated
 */
public interface Tag extends EObject {
	/**
	 * Returns the value of the '<em><b>Distinguished</b></em>' attribute.
	 * The default value is <code>"false"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Distinguished</em>' attribute.
	 * @see #setDistinguished(boolean)
	 * @see FSMPackage.FSMPackagePackage#getTag_Distinguished()
	 * @model default="false"
	 * @generated
	 */
	boolean isDistinguished();

	/**
	 * Sets the value of the '{@link FSMPackage.Tag#isDistinguished <em>Distinguished</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Distinguished</em>' attribute.
	 * @see #isDistinguished()
	 * @generated
	 */
	void setDistinguished(boolean value);

	/**
	 * Returns the value of the '<em><b>First State</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>First State</em>' reference.
	 * @see #setFirstState(State)
	 * @see FSMPackage.FSMPackagePackage#getTag_FirstState()
	 * @model
	 * @generated
	 */
	State getFirstState();

	/**
	 * Sets the value of the '{@link FSMPackage.Tag#getFirstState <em>First State</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>First State</em>' reference.
	 * @see #getFirstState()
	 * @generated
	 */
	void setFirstState(State value);

	/**
	 * Returns the value of the '<em><b>Second State</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Second State</em>' reference.
	 * @see #setSecondState(State)
	 * @see FSMPackage.FSMPackagePackage#getTag_SecondState()
	 * @model
	 * @generated
	 */
	State getSecondState();

	/**
	 * Sets the value of the '{@link FSMPackage.Tag#getSecondState <em>Second State</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Second State</em>' reference.
	 * @see #getSecondState()
	 * @generated
	 */
	void setSecondState(State value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='self.firstState &lt;&gt; self.secondState'"
	 * @generated
	 */
	boolean DistinctStates(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Tag
