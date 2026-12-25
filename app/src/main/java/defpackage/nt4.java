package defpackage;

import android.content.Context;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nt4 extends c0 implements be2 {
    public final Window g0;
    public final ji5 h0;
    public boolean i0;

    public nt4(Context context, Window window) {
        super(context);
        this.g0 = window;
        this.h0 = a5a.k(d29.a);
    }

    @Override // defpackage.c0
    public final void a(int i, ra3 ra3Var) {
        ra3Var.c0(576708319);
        int i2 = (ra3Var.h(this) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            ((n93) this.h0.getValue()).k(ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new a0(this, i, 27);
        }
    }

    @Override // defpackage.c0
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.i0;
    }

    @Override // defpackage.be2
    public final Window getWindow() {
        return this.g0;
    }
}
