package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pc2 extends qb2 {
    public lj A0;
    public dz6 B0;
    public final nc0 C0;
    public long k0;
    public long l0;
    public a37 m0;
    public a37 n0;
    public float o0;
    public float p0;
    public float q0;
    public lj u0;
    public dz6 v0;
    public x83 x0;
    public z83 y0;
    public final lb1 r0 = new lb1();
    public final kb1 s0 = new kb1();
    public final fi5 t0 = new fi5(0.0f);
    public int w0 = -1;
    public final fi5 z0 = new fi5(0.0f);

    public pc2(float f, float f2, float f3, long j, long j2, x83 x83Var, z83 z83Var, a37 a37Var, a37 a37Var2) {
        this.k0 = j;
        this.l0 = j2;
        this.m0 = a37Var;
        this.n0 = a37Var2;
        this.o0 = f;
        this.p0 = f2;
        this.q0 = f3;
        this.x0 = x83Var;
        this.y0 = z83Var;
        nc0 nc0Var = new nc0(new oc0(), new r00(this, 1));
        X0(nc0Var);
        this.C0 = nc0Var;
    }

    @Override // defpackage.ku4
    public final void Q0() {
        this.A0 = null;
        this.w0 = -1;
    }

    public final void a1() {
        int i;
        dz6 dz6Var = this.v0;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.v0 = null;
        this.u0 = null;
        if (this.h0 && l69.f(L0()) && this.z0.i() > 0.0f) {
            int iA = ch2.a(this.q0, 0.0f);
            fi5 fi5Var = this.t0;
            if (iA <= 0 || ch2.a(this.p0, 0.0f) <= 0 || (i = this.w0) <= 0) {
                fi5Var.k(0.0f);
                return;
            }
            int iRound = Math.round((this.p0 / this.q0) * 1000.0f * i);
            if (iRound < 50) {
                iRound = 50;
            }
            float fI = fi5Var.i();
            this.u0 = pk4.a(fI);
            this.v0 = t7a.e(L0(), null, null, new s00(this, fI, iRound, null), 3);
        }
    }

    @Override // defpackage.ku4
    public final void P0() {
    }
}
