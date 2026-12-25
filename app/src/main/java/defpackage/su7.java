package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class su7 implements u46, r92 {
    public final w06 U;
    public final ct3 V;
    public final pb3 W;
    public final ic4 X;
    public final t04 Y;

    public su7(w06 w06Var, ct3 ct3Var, pb3 pb3Var, ic4 ic4Var, t04 t04Var) {
        this.U = w06Var;
        this.V = ct3Var;
        this.W = pb3Var;
        this.X = ic4Var;
        this.Y = t04Var;
    }

    @Override // defpackage.u46
    public final Object a(v06 v06Var) {
        ic4 ic4Var = this.X;
        return ic4Var != null ? baa.a(ic4Var, v06Var) : mm7.a;
    }

    @Override // defpackage.u46
    public final void c() {
        pb3 pb3Var = this.W;
        if (pb3Var.getView().isAttachedToWindow()) {
            return;
        }
        tu7 tu7VarI = p09.i(pb3Var.getView());
        su7 su7Var = tu7VarI.W;
        if (su7Var != null) {
            ic4 ic4Var = su7Var.X;
            su7Var.Y.m(null);
            pb3 pb3Var2 = su7Var.W;
            if (pb3Var2 != null && ic4Var != null) {
                ic4Var.f(pb3Var2);
            }
            if (ic4Var != null) {
                ic4Var.f(su7Var);
            }
        }
        tu7VarI.W = this;
        throw new CancellationException("'ViewTarget.view' must be attached to a window.");
    }

    @Override // defpackage.r92
    public final void onDestroy(fc4 fc4Var) {
        tu7 tu7VarI = p09.i(this.W.getView());
        synchronized (tu7VarI) {
            try {
                dz6 dz6Var = tu7VarI.V;
                rp1 rp1Var = null;
                if (dz6Var != null) {
                    dz6Var.m(null);
                }
                me3 me3Var = me3.U;
                da2 da2Var = af2.a;
                tu7VarI.V = t7a.e(me3Var, yj4.a.Z, null, new i7(tu7VarI, rp1Var, 22), 2);
                tu7VarI.U = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.u46
    public final void start() {
        ic4 ic4Var = this.X;
        if (ic4Var != null) {
            ic4Var.a(this);
        }
        pb3 pb3Var = this.W;
        if (pb3Var != null && ic4Var != null) {
            ic4Var.f(pb3Var);
            ic4Var.a(pb3Var);
        }
        tu7 tu7VarI = p09.i(pb3Var.getView());
        su7 su7Var = tu7VarI.W;
        if (su7Var != null) {
            ic4 ic4Var2 = su7Var.X;
            su7Var.Y.m(null);
            pb3 pb3Var2 = su7Var.W;
            if (pb3Var2 != null && ic4Var2 != null) {
                ic4Var2.f(pb3Var2);
            }
            if (ic4Var2 != null) {
                ic4Var2.f(su7Var);
            }
        }
        tu7VarI.W = this;
    }
}
