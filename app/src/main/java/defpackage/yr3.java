package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yr3 extends tr3 {
    public final Executor p0;
    public final Object q0 = new Object();
    public us3 r0;
    public xr3 s0;

    public yr3(Executor executor) {
        this.p0 = executor;
    }

    @Override // defpackage.tr3
    public final us3 a(xs3 xs3Var) {
        return xs3Var.f();
    }

    @Override // defpackage.tr3
    public final void c() {
        synchronized (this.q0) {
            try {
                us3 us3Var = this.r0;
                if (us3Var != null) {
                    us3Var.close();
                    this.r0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.tr3
    public final void f(us3 us3Var) {
        synchronized (this.q0) {
            try {
                if (!this.o0) {
                    us3Var.close();
                    return;
                }
                if (this.s0 != null) {
                    if (us3Var.w().c() <= this.s0.V.w().c()) {
                        us3Var.close();
                    } else {
                        us3 us3Var2 = this.r0;
                        if (us3Var2 != null) {
                            us3Var2.close();
                        }
                        this.r0 = us3Var;
                    }
                    return;
                }
                xr3 xr3Var = new xr3(us3Var, this);
                this.s0 = xr3Var;
                le4 le4VarB = b(xr3Var);
                i36 i36Var = new i36(25, xr3Var);
                le4VarB.a(new ca3(0, le4VarB, i36Var), faa.c());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
