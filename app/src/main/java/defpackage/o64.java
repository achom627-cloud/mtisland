package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o64 extends z35 {
    public static final sf Y0;
    public m64 W0;
    public n64 X0;

    static {
        sf sfVarB = j2a.b();
        int i = ef1.k;
        sfVarB.h(ef1.h);
        sfVarB.n(1.0f);
        sfVarB.o(1);
        Y0 = sfVarB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o64(u64 u64Var, m64 m64Var) {
        super(u64Var);
        this.W0 = m64Var;
        this.X0 = u64Var.b0 != null ? new n64(this) : null;
        if ((((ku4) m64Var).U.W & 512) == 0) {
            return;
        }
        e83.s();
        throw null;
    }

    public final void I1() {
        if (this.h0) {
            return;
        }
        r1();
        z35 z35Var = this.p0;
        z35Var.getClass();
        boolean z = z35Var.i0;
        z35Var.i0 = this.i0;
        M0().d();
        z35Var.i0 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J1(m64 m64Var) {
        if (m64Var.equals(this.W0) || (((ku4) m64Var).U.W & 512) == 0) {
            this.W0 = m64Var;
        } else {
            e83.s();
        }
    }

    @Override // defpackage.nn4
    public final int X(int i) {
        m64 m64Var = this.W0;
        z35 z35Var = this.p0;
        z35Var.getClass();
        return m64Var.X(this, z35Var, i);
    }

    @Override // defpackage.z35
    public final void a1() {
        if (this.X0 == null) {
            this.X0 = new n64(this);
        }
    }

    @Override // defpackage.nn4
    public final int c0(int i) {
        m64 m64Var = this.W0;
        z35 z35Var = this.p0;
        z35Var.getClass();
        return m64Var.g(this, z35Var, i);
    }

    @Override // defpackage.z35
    public final ch4 d1() {
        return this.X0;
    }

    @Override // defpackage.nn4
    public final tl5 e(long j) {
        u0(j);
        m64 m64Var = this.W0;
        z35 z35Var = this.p0;
        z35Var.getClass();
        z1(m64Var.e(this, z35Var, j));
        q1();
        return this;
    }

    @Override // defpackage.nn4
    public final int e0(int i) {
        m64 m64Var = this.W0;
        z35 z35Var = this.p0;
        z35Var.getClass();
        return m64Var.I(this, z35Var, i);
    }

    @Override // defpackage.z35
    public final ku4 f1() {
        return ((ku4) this.W0).U;
    }

    @Override // defpackage.nn4
    public final int g(int i) {
        m64 m64Var = this.W0;
        z35 z35Var = this.p0;
        z35Var.getClass();
        return m64Var.r(this, z35Var, i);
    }

    @Override // defpackage.tl5
    public final void n0(long j, float f, z83 z83Var) {
        w1(j, f, z83Var, null);
        I1();
    }

    @Override // defpackage.z35, defpackage.tl5
    public final void o0(long j, float f, tg3 tg3Var) {
        w1(j, f, null, tg3Var);
        I1();
    }

    @Override // defpackage.z35
    public final void v1(am0 am0Var, tg3 tg3Var) {
        z35 z35Var;
        z35 z35Var2 = this.p0;
        z35Var2.getClass();
        z35Var2.Y0(am0Var, tg3Var);
        if (!((uc) x64.a(this.o0)).getShowLayoutBounds() || (z35Var = this.p0) == null) {
            return;
        }
        if (tx3.a(this.W, z35Var.W) && lx3.b(z35Var.z0, 0L)) {
            return;
        }
        long j = this.W;
        am0Var.q(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, Y0);
    }

    @Override // defpackage.ah4
    public final int w0(p9 p9Var) {
        n64 n64Var = this.X0;
        if (n64Var == null) {
            return i8a.a(this, p9Var);
        }
        ux4 ux4Var = n64Var.t0;
        int iD = ux4Var.d(p9Var);
        if (iD >= 0) {
            return ux4Var.c[iD];
        }
        return Integer.MIN_VALUE;
    }
}
