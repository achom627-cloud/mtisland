package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class li implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ zt7 V;
    public final /* synthetic */ u64 W;

    public /* synthetic */ li(zt7 zt7Var, u64 u64Var, int i) {
        this.U = i;
        this.V = zt7Var;
        this.W = u64Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        WindowInsets windowInsetsB;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        u64 u64Var = this.W;
        zt7 zt7Var = this.V;
        switch (i) {
            case 0:
                View view = zt7Var.V;
                of5 of5Var = (of5) obj;
                uc ucVar = of5Var instanceof uc ? (uc) of5Var : null;
                if (ucVar != null) {
                    ucVar.getAndroidViewsHandler$ui().getHolderToLayoutNode().put(zt7Var, u64Var);
                    ucVar.getAndroidViewsHandler$ui().addView(zt7Var);
                    ucVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder().put(u64Var, zt7Var);
                    zt7Var.setImportantForAccessibility(1);
                    vt7.b(zt7Var, new oc(ucVar, u64Var, ucVar));
                }
                if (view.getParent() != zt7Var) {
                    zt7Var.addView(view);
                }
                break;
            case 1:
                oz3.b(zt7Var, u64Var);
                ((uc) zt7Var.W).A0 = true;
                int[] iArr = zt7Var.k0;
                int i2 = iArr[0];
                int i3 = iArr[1];
                View view2 = zt7Var.V;
                view2.getLocationOnScreen(iArr);
                long j = zt7Var.l0;
                long jS = ((c64) obj).S();
                zt7Var.l0 = jS;
                az7 az7Var = zt7Var.m0;
                if (az7Var != null && ((i2 != iArr[0] || i3 != iArr[1] || !tx3.a(j, jS)) && (windowInsetsB = zt7Var.m(az7Var).b()) != null)) {
                    view2.dispatchApplyWindowInsets(windowInsetsB);
                }
                break;
            default:
                oz3.b(zt7Var, u64Var);
                break;
        }
        return mm7Var;
    }
}
