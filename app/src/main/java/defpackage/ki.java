package defpackage;

import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ki implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ zt7 V;

    public /* synthetic */ ki(zt7 zt7Var, int i) {
        this.U = i;
        this.V = zt7Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        boolean zDispatchTouchEvent;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        zt7 zt7Var = this.V;
        switch (i) {
            case 0:
                zt7Var.n0 = (z83) obj;
                return mm7Var;
            case 1:
                of5 of5Var = (of5) obj;
                uc ucVar = of5Var instanceof uc ? (uc) of5Var : null;
                if (ucVar != null) {
                    ucVar.getAndroidViewsHandler$ui().removeViewInLayout(zt7Var);
                    qj7.e(ucVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder()).remove(ucVar.getAndroidViewsHandler$ui().getHolderToLayoutNode().remove(zt7Var));
                    zt7Var.setImportantForAccessibility(0);
                }
                zt7Var.removeAllViewsInLayout();
                return mm7Var;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                switch (motionEvent.getActionMasked()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = zt7Var.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = zt7Var.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
        }
    }
}
