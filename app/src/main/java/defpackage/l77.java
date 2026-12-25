package defpackage;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l77 extends uw3 {
    public z83 l0;
    public cz7 m0;

    @Override // defpackage.qw3, defpackage.ku4
    public final void P0() {
        View viewD = z99.d(this);
        WeakHashMap weakHashMap = cz7.w;
        cz7 cz7VarH = g68.h(viewD);
        cz7VarH.a(viewD);
        fy7 fy7Var = (fy7) this.l0.n(cz7VarH);
        if (!oz3.d(fy7Var, this.k0)) {
            this.k0 = fy7Var;
            Y0();
        }
        this.m0 = cz7VarH;
        super.P0();
    }

    @Override // defpackage.qw3, defpackage.ku4
    public final void Q0() {
        View viewD = z99.d(this);
        cz7 cz7Var = this.m0;
        if (cz7Var != null) {
            int i = cz7Var.u - 1;
            cz7Var.u = i;
            if (i == 0) {
                WeakHashMap weakHashMap = vt7.a;
                qt7.b(viewD, null);
                viewD.setWindowInsetsAnimationCallback(null);
                viewD.removeOnAttachStateChangeListener(cz7Var.v);
            }
        }
        super.Q0();
    }
}
