package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jj8 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ rj8 V;

    public jj8(rj8 rj8Var) {
        this.U = 0;
        Objects.requireNonNull(rj8Var);
        this.V = rj8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.U) {
            case 0:
                rj8 rj8Var = this.V;
                rj8Var.p = null;
                rj8Var.i.a("CONNECTING after backoff", 2);
                rj8Var.i(db8.U);
                rj8Var.h();
                break;
            case 1:
                rj8 rj8Var2 = this.V;
                if (rj8Var2.w.a == db8.X) {
                    rj8Var2.i.a("CONNECTING as requested", 2);
                    rj8Var2.i(db8.U);
                    rj8Var2.h();
                }
                break;
            default:
                rj8 rj8Var3 = this.V;
                rj8Var3.i.a("Terminated", 2);
                rk8 rk8Var = rj8Var3.c.b.i;
                rk8Var.z.remove(rj8Var3);
                rk8Var.n();
                break;
        }
    }

    public /* synthetic */ jj8(rj8 rj8Var, int i) {
        this.U = i;
        this.V = rj8Var;
    }
}
