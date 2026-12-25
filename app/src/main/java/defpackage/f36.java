package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f36 implements gr1, c36 {
    public static final zl0 X = new zl0(0);
    public final xq1 U;
    public final f36 V = this;
    public volatile xq1 W;

    public f36(xq1 xq1Var) {
        this.U = xq1Var;
    }

    @Override // defpackage.c36
    public final void b() {
        d();
    }

    @Override // defpackage.c36
    public final void c() {
        d();
    }

    public final void d() {
        synchronized (this.V) {
            try {
                xq1 xq1Var = this.W;
                if (xq1Var == null) {
                    this.W = X;
                } else {
                    u6a.a(xq1Var, new s63(0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.gr1
    public final xq1 g() {
        xq1 xq1VarF;
        xq1 xq1Var = this.W;
        if (xq1Var == null || xq1Var == X) {
            gl1 gl1Var = (gl1) this.U.Q(gl1.V);
            xq1 e36Var = gl1Var != null ? new e36(gl1Var, this) : gr2.U;
            synchronized (this.V) {
                try {
                    xq1 xq1Var2 = this.W;
                    if (xq1Var2 == null) {
                        xq1 xq1Var3 = this.U;
                        xq1VarF = xq1Var3.F(new v04((t04) xq1Var3.Q(m7a.d0))).F(gr2.U).F(e36Var);
                    } else if (xq1Var2 == X) {
                        xq1 xq1Var4 = this.U;
                        v04 v04Var = new v04((t04) xq1Var4.Q(m7a.d0));
                        v04Var.u(new s63(0));
                        xq1VarF = xq1Var4.F(v04Var).F(gr2.U).F(e36Var);
                    } else {
                        xq1VarF = xq1Var2;
                    }
                    this.W = xq1VarF;
                } catch (Throwable th) {
                    throw th;
                }
            }
            xq1Var = xq1VarF;
        }
        xq1Var.getClass();
        return xq1Var;
    }

    @Override // defpackage.c36
    public final void a() {
    }
}
