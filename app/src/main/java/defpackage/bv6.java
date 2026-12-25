package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bv6 implements gj2 {
    public final int U;
    public x83 V;
    public final be1 W;
    public final fi5 X;
    public z83 Z;
    public final float[] b0;
    public final gi5 c0;
    public final gi5 d0;
    public boolean e0;
    public final ji5 f0;
    public final gi5 g0;
    public final gi5 h0;
    public final vd5 i0;
    public final ji5 j0;
    public final fa5 k0;
    public final fi5 l0;
    public final fi5 m0;
    public final eb n0;
    public final az4 o0;
    public final bv6 Y = this;
    public final boolean a0 = true;

    public bv6(float f, int i, x83 x83Var, be1 be1Var) {
        float[] fArr;
        this.U = i;
        this.V = x83Var;
        this.W = be1Var;
        this.X = new fi5(f);
        at7 at7Var = ru6.a;
        if (i == 0) {
            fArr = new float[0];
        } else {
            int i2 = i + 2;
            float[] fArr2 = new float[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                fArr2[i3] = i3 / (i + 1);
            }
            fArr = fArr2;
        }
        this.b0 = fArr;
        this.c0 = new gi5(0);
        this.d0 = new gi5(0);
        Boolean bool = Boolean.FALSE;
        this.f0 = a5a.k(bool);
        this.g0 = new gi5(0);
        this.h0 = new gi5(0);
        this.i0 = vd5.V;
        this.j0 = a5a.k(bool);
        this.k0 = new fa5(22, this);
        be1 be1Var2 = this.W;
        float f2 = be1Var2.a;
        float f3 = be1Var2.b - f2;
        this.l0 = new fi5(q58.e(0.0f, 0.0f, xu9.b(f3 == 0.0f ? 0.0f : (f - f2) / f3, 0.0f, 1.0f)));
        this.m0 = new fi5(0.0f);
        this.n0 = new eb(1, this);
        this.o0 = new az4();
    }

    @Override // defpackage.gj2
    public final Object a(hf hfVar, mi2 mi2Var) {
        Object objD = l69.d(new xi5(this, hfVar, (rp1) null, 15), mi2Var);
        return objD == hr1.U ? objD : mm7.a;
    }

    public final void b(float f) {
        float fMax;
        float fMin;
        if (e()) {
            float fA = this.d0.a();
            gi5 gi5Var = this.h0;
            fMax = Math.max(fA - (gi5Var.a() / 2.0f), 0.0f);
            fMin = Math.min(gi5Var.a() / 2.0f, fMax);
        } else {
            float fA2 = this.c0.a();
            gi5 gi5Var2 = this.g0;
            fMax = Math.max(fA2 - (gi5Var2.a() / 2.0f), 0.0f);
            fMin = Math.min(gi5Var2.a() / 2.0f, fMax);
        }
        fi5 fi5Var = this.l0;
        float fI = fi5Var.i() + f;
        fi5 fi5Var2 = this.m0;
        fi5Var.k(fi5Var2.i() + fI);
        fi5Var2.k(0.0f);
        float f2 = ru6.f(fi5Var.i(), this.b0, fMin, fMax);
        be1 be1Var = this.W;
        float f3 = fMax - fMin;
        float fE = q58.e(be1Var.a, be1Var.b, xu9.b(f3 == 0.0f ? 0.0f : (f2 - fMin) / f3, 0.0f, 1.0f));
        if (fE == this.X.i()) {
            return;
        }
        z83 z83Var = this.Z;
        if (z83Var != null) {
            z83Var.n(Float.valueOf(fE));
        } else {
            g(fE);
        }
    }

    public final float c() {
        be1 be1Var = this.W;
        float f = be1Var.a;
        float f2 = be1Var.b;
        float fB = xu9.b(this.X.i(), f, f2);
        at7 at7Var = ru6.a;
        float f3 = f2 - f;
        return xu9.b(f3 == 0.0f ? 0.0f : (fB - f) / f3, 0.0f, 1.0f);
    }

    public final boolean d() {
        return ((Boolean) this.j0.getValue()).booleanValue();
    }

    public final boolean e() {
        return this.i0 == vd5.U;
    }

    public final void f(long j) {
        float fA;
        if (e()) {
            fA = Float.intBitsToFloat((int) (j & 4294967295L));
        } else {
            fA = this.e0 ? this.c0.a() - Float.intBitsToFloat((int) (j >> 32)) : Float.intBitsToFloat((int) (j >> 32));
        }
        this.m0.k(fA - this.l0.i());
    }

    public final void g(float f) {
        if (this.a0) {
            be1 be1Var = this.W;
            float f2 = be1Var.b;
            float f3 = be1Var.a;
            f = ru6.f(xu9.b(f, f3, f2), this.b0, f3, f2);
        }
        this.X.k(f);
    }
}
