package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rk1 extends c0 {
    public final ji5 g0;
    public boolean h0;

    public rk1(Context context) {
        super(context);
        this.g0 = a5a.k(null);
    }

    @Override // defpackage.c0
    public final void a(int i, ra3 ra3Var) {
        ra3Var.c0(420213850);
        int i2 = (ra3Var.h(this) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            n93 n93Var = (n93) this.g0.getValue();
            if (n93Var == null) {
                ra3Var.a0(-1238823553);
            } else {
                ra3Var.a0(98585282);
                n93Var.k(ra3Var, 0);
            }
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new a0(this, i, 11);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return rk1.class.getName();
    }

    @Override // defpackage.c0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.h0;
    }

    public final void setContent(n93 n93Var) {
        this.h0 = true;
        this.g0.setValue(n93Var);
        if (isAttachedToWindow() || getComposeViewContext$ui() != null) {
            d();
        }
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }
}
