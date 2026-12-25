package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tu7 implements View.OnAttachStateChangeListener {
    public ru7 U;
    public dz6 V;
    public su7 W;
    public boolean X;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        su7 su7Var = this.W;
        if (su7Var == null) {
            return;
        }
        this.X = true;
        w06 w06Var = su7Var.U;
        ct3 ct3Var = su7Var.V;
        dv9.d(ct3Var, t7a.b(w06Var.b, (xq1) w06Var.a.c.getValue(), new u06(w06Var, ct3Var, null, 0), 2));
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        su7 su7Var = this.W;
        if (su7Var != null) {
            ic4 ic4Var = su7Var.X;
            su7Var.Y.m(null);
            pb3 pb3Var = su7Var.W;
            if (pb3Var != null && ic4Var != null) {
                ic4Var.f(pb3Var);
            }
            if (ic4Var != null) {
                ic4Var.f(su7Var);
            }
        }
    }
}
