package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rc2 extends qb2 {
    public final nc0 A0;
    public long k0;
    public long l0;
    public a37 m0;
    public a37 n0;
    public float o0;
    public float p0;
    public float q0;
    public dz6 s0;
    public lj t0;
    public dz6 u0;
    public x83 w0;
    public z83 x0;
    public float y0;
    public final fi5 r0 = new fi5(0.0f);
    public final hd4 v0 = new hd4();
    public final float[] z0 = {0.0f, 0.0f};

    public rc2(float f, float f2, float f3, float f4, long j, long j2, x83 x83Var, z83 z83Var, a37 a37Var, a37 a37Var2) {
        this.k0 = j;
        this.l0 = j2;
        this.m0 = a37Var;
        this.n0 = a37Var2;
        this.o0 = f2;
        this.p0 = f3;
        this.q0 = f4;
        this.w0 = x83Var;
        this.x0 = z83Var;
        this.y0 = f;
        nc0 nc0Var = new nc0(new oc0(), new d10(this, 1));
        X0(nc0Var);
        this.A0 = nc0Var;
    }

    @Override // defpackage.ku4
    public final void P0() {
        b1();
    }

    @Override // defpackage.ku4
    public final void Q0() {
        this.t0 = null;
    }

    public final float[] a1() {
        float[] fArr = this.z0;
        fArr[0] = 0.0f;
        float fFloatValue = ((Number) this.w0.c()).floatValue();
        float f = fFloatValue >= 0.0f ? fFloatValue : 0.0f;
        if (f > 1.0f) {
            f = 1.0f;
        }
        fArr[1] = f;
        return fArr;
    }

    public final void b1() {
        dz6 dz6Var = this.s0;
        rp1 rp1Var = null;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.s0 = null;
        if (this.h0) {
            if (ch2.a(this.q0, 0.0f) <= 0 || ch2.a(this.p0, 0.0f) <= 0) {
                this.r0.k(0.0f);
                return;
            }
            int iRound = Math.round((this.p0 / this.q0) * 1000.0f);
            if (iRound < 50) {
                iRound = 50;
            }
            this.s0 = t7a.e(L0(), null, null, new e10(this, iRound, rp1Var, 0), 3);
        }
    }
}
