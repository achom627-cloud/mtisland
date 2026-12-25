package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v54 implements c36, ar1 {
    public final xq1 U;
    public final n93 V;
    public final lc0 W;
    public dz6 X;

    public v54(xq1 xq1Var, n93 n93Var) {
        this.U = xq1Var;
        this.V = n93Var;
        this.W = l69.a(xq1Var.F(this));
    }

    @Override // defpackage.xq1
    public final xq1 F(xq1 xq1Var) {
        return e69.h(this, xq1Var);
    }

    @Override // defpackage.xq1
    public final vq1 Q(wq1 wq1Var) {
        return e69.f(this, wq1Var);
    }

    @Override // defpackage.ar1
    public final void R(xq1 xq1Var, Throwable th) throws Throwable {
        gl1 gl1Var = (gl1) xq1Var.Q(gl1.V);
        if (gl1Var != null) {
            t29.c(th, new up0(13, gl1Var, this));
        }
        ar1 ar1Var = (ar1) this.U.Q(g68.X);
        if (ar1Var == null) {
            throw th;
        }
        ar1Var.R(xq1Var, th);
    }

    @Override // defpackage.xq1
    public final Object V(n93 n93Var, Object obj) {
        return n93Var.k(obj, this);
    }

    @Override // defpackage.c36
    public final void a() {
        dz6 dz6Var = this.X;
        if (dz6Var != null) {
            dz6Var.m(dv9.b("Old job was still running!", null));
        }
        this.X = t7a.e(this.W, null, null, this.V, 3);
    }

    @Override // defpackage.c36
    public final void b() {
        dz6 dz6Var = this.X;
        if (dz6Var != null) {
            dz6Var.w(new s63(1));
        }
        this.X = null;
    }

    @Override // defpackage.c36
    public final void c() {
        dz6 dz6Var = this.X;
        if (dz6Var != null) {
            dz6Var.w(new s63(1));
        }
        this.X = null;
    }

    @Override // defpackage.xq1
    public final xq1 d0(wq1 wq1Var) {
        return e69.g(this, wq1Var);
    }

    @Override // defpackage.vq1
    public final wq1 getKey() {
        return g68.X;
    }
}
