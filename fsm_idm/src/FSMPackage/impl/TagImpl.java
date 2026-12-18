/**
 */
package FSMPackage.impl;

import FSMPackage.FSMPackagePackage;
import FSMPackage.FSMPackageTables;
import FSMPackage.State;
import FSMPackage.Tag;

import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;
import org.eclipse.ocl.pivot.evaluation.Executor;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.library.oclany.OclComparableLessThanEqualOperation;
import org.eclipse.ocl.pivot.library.string.CGStringGetSeverityOperation;
import org.eclipse.ocl.pivot.library.string.CGStringLogDiagnosticOperation;
import org.eclipse.ocl.pivot.utilities.PivotUtil;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Tag</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link FSMPackage.impl.TagImpl#isDistinguished <em>Distinguished</em>}</li>
 *   <li>{@link FSMPackage.impl.TagImpl#getFirstState <em>First State</em>}</li>
 *   <li>{@link FSMPackage.impl.TagImpl#getSecondState <em>Second State</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TagImpl extends MinimalEObjectImpl.Container implements Tag {
	/**
	 * The default value of the '{@link #isDistinguished() <em>Distinguished</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isDistinguished()
	 * @generated
	 * @ordered
	 */
	protected static final boolean DISTINGUISHED_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isDistinguished() <em>Distinguished</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isDistinguished()
	 * @generated
	 * @ordered
	 */
	protected boolean distinguished = DISTINGUISHED_EDEFAULT;

	/**
	 * The cached value of the '{@link #getFirstState() <em>First State</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFirstState()
	 * @generated
	 * @ordered
	 */
	protected State firstState;

	/**
	 * The cached value of the '{@link #getSecondState() <em>Second State</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSecondState()
	 * @generated
	 * @ordered
	 */
	protected State secondState;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TagImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FSMPackagePackage.Literals.TAG;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isDistinguished() {
		return distinguished;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDistinguished(boolean newDistinguished) {
		boolean oldDistinguished = distinguished;
		distinguished = newDistinguished;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FSMPackagePackage.TAG__DISTINGUISHED, oldDistinguished, distinguished));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public State getFirstState() {
		if (firstState != null && firstState.eIsProxy()) {
			InternalEObject oldFirstState = (InternalEObject)firstState;
			firstState = (State)eResolveProxy(oldFirstState);
			if (firstState != oldFirstState) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, FSMPackagePackage.TAG__FIRST_STATE, oldFirstState, firstState));
			}
		}
		return firstState;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public State basicGetFirstState() {
		return firstState;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFirstState(State newFirstState) {
		State oldFirstState = firstState;
		firstState = newFirstState;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FSMPackagePackage.TAG__FIRST_STATE, oldFirstState, firstState));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public State getSecondState() {
		if (secondState != null && secondState.eIsProxy()) {
			InternalEObject oldSecondState = (InternalEObject)secondState;
			secondState = (State)eResolveProxy(oldSecondState);
			if (secondState != oldSecondState) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, FSMPackagePackage.TAG__SECOND_STATE, oldSecondState, secondState));
			}
		}
		return secondState;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public State basicGetSecondState() {
		return secondState;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSecondState(State newSecondState) {
		State oldSecondState = secondState;
		secondState = newSecondState;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FSMPackagePackage.TAG__SECOND_STATE, oldSecondState, secondState));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean DistinctStates(final DiagnosticChain diagnostics, final Map<Object, Object> context) {
		final String constraintName = "Tag::DistinctStates";
		try {
			/**
			 *
			 * inv DistinctStates:
			 *   let severity : Integer[1] = constraintName.getSeverity()
			 *   in
			 *     if severity <= 0
			 *     then true
			 *     else
			 *       let result : Boolean[1] = self.firstState <> self.secondState
			 *       in
			 *         constraintName.logDiagnostic(self, null, diagnostics, context, null, severity, result, 0)
			 *     endif
			 */
			final /*@NonInvalid*/ Executor executor = PivotUtil.getExecutor(this);
			final /*@NonInvalid*/ IntegerValue severity_0 = CGStringGetSeverityOperation.INSTANCE.evaluate(executor, FSMPackagePackage.Literals.TAG___DISTINCT_STATES__DIAGNOSTICCHAIN_MAP);
			final /*@NonInvalid*/ boolean le = OclComparableLessThanEqualOperation.INSTANCE.evaluate(executor, severity_0, FSMPackageTables.INT_0).booleanValue();
			/*@NonInvalid*/ boolean IF_le;
			if (le) {
				IF_le = true;
			}
			else {
				final /*@NonInvalid*/ State firstState = this.getFirstState();
				final /*@NonInvalid*/ State secondState = this.getSecondState();
				final /*@NonInvalid*/ boolean result = (firstState != null) ? !firstState.equals(secondState) : (secondState != null);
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
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case FSMPackagePackage.TAG__DISTINGUISHED:
				return isDistinguished();
			case FSMPackagePackage.TAG__FIRST_STATE:
				if (resolve) return getFirstState();
				return basicGetFirstState();
			case FSMPackagePackage.TAG__SECOND_STATE:
				if (resolve) return getSecondState();
				return basicGetSecondState();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case FSMPackagePackage.TAG__DISTINGUISHED:
				setDistinguished((Boolean)newValue);
				return;
			case FSMPackagePackage.TAG__FIRST_STATE:
				setFirstState((State)newValue);
				return;
			case FSMPackagePackage.TAG__SECOND_STATE:
				setSecondState((State)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case FSMPackagePackage.TAG__DISTINGUISHED:
				setDistinguished(DISTINGUISHED_EDEFAULT);
				return;
			case FSMPackagePackage.TAG__FIRST_STATE:
				setFirstState((State)null);
				return;
			case FSMPackagePackage.TAG__SECOND_STATE:
				setSecondState((State)null);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case FSMPackagePackage.TAG__DISTINGUISHED:
				return distinguished != DISTINGUISHED_EDEFAULT;
			case FSMPackagePackage.TAG__FIRST_STATE:
				return firstState != null;
			case FSMPackagePackage.TAG__SECOND_STATE:
				return secondState != null;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	@SuppressWarnings("unchecked")
	public Object eInvoke(int operationID, EList<?> arguments) throws InvocationTargetException {
		switch (operationID) {
			case FSMPackagePackage.TAG___DISTINCT_STATES__DIAGNOSTICCHAIN_MAP:
				return DistinctStates((DiagnosticChain)arguments.get(0), (Map<Object, Object>)arguments.get(1));
		}
		return super.eInvoke(operationID, arguments);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (distinguished: ");
		result.append(distinguished);
		result.append(')');
		return result.toString();
	}

} //TagImpl
