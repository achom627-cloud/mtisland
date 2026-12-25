package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class we2 extends n87 {
    public int W;

    public we2(int i) {
        super(0L, false);
        this.W = i;
    }

    public abstract rp1 d();

    public Throwable e(Object obj) {
        hi1 hi1Var = obj instanceof hi1 ? (hi1) obj : null;
        if (hi1Var != null) {
            return hi1Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        j69.b(d().i(), new kr1("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object k();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            rp1 rp1VarD = d();
            rp1VarD.getClass();
            ue2 ue2Var = (ue2) rp1VarD;
            sp1 sp1Var = ue2Var.Y;
            Object obj = ue2Var.a0;
            xq1 xq1VarI = sp1Var.i();
            Object objE = bu9.e(xq1VarI, obj);
            t04 t04Var = null;
            cm7 cm7VarF = objE != bu9.a ? g69.f(sp1Var, xq1VarI, objE) : null;
            try {
                xq1 xq1VarI2 = sp1Var.i();
                Object objK = k();
                Throwable thE = e(objK);
                if (thE == null) {
                    int i = this.W;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        t04Var = (t04) xq1VarI2.Q(m7a.d0);
                    }
                }
                if (t04Var != null && !t04Var.h()) {
                    CancellationException cancellationExceptionU = t04Var.U();
                    c(cancellationExceptionU);
                    sp1Var.j(fy9.c(cancellationExceptionU));
                } else if (thE != null) {
                    sp1Var.j(new g66(thE));
                } else {
                    sp1Var.j(g(objK));
                }
            } finally {
                if (cm7VarF == null || cm7VarF.C0()) {
                    bu9.c(xq1VarI, objE);
                }
            }
        } catch (te2 e) {
            j69.b(d().i(), e.U);
        } catch (Throwable th) {
            h(th);
        }
    }

    public void c(CancellationException cancellationException) {
    }

    public Object g(Object obj) {
        return obj;
    }
}
