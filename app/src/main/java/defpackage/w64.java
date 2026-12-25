package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w64 implements lj2 {
    public final cm0 U = new cm0();
    public kj2 V;

    @Override // defpackage.dc2
    public final long A(float f) {
        return this.U.A(f);
    }

    @Override // defpackage.dc2
    public final float A0(int i) {
        return this.U.A0(i);
    }

    @Override // defpackage.dc2
    public final long B(long j) {
        return this.U.B(j);
    }

    @Override // defpackage.dc2
    public final float C(float f) {
        return this.U.b() * f;
    }

    @Override // defpackage.dc2
    public final float F0(float f) {
        return f / this.U.b();
    }

    @Override // defpackage.lj2
    public final void G(go6 go6Var, float f, long j, int i) {
        this.U.G(go6Var, f, j, i);
    }

    @Override // defpackage.lj2
    public final void H(ye yeVar, long j, float f, o40 o40Var, int i) {
        this.U.H(yeVar, j, f, o40Var, i);
    }

    @Override // defpackage.lj2
    public final void I0(long j, float f, float f2, long j2, long j3, mj2 mj2Var) {
        this.U.I0(j, f, f2, j2, j3, mj2Var);
    }

    @Override // defpackage.lj2
    public final ic1 J() {
        return this.U.V;
    }

    @Override // defpackage.dc2
    public final float P(long j) {
        return this.U.P(j);
    }

    @Override // defpackage.lj2
    public final void V(ye yeVar, long j, long j2, long j3, float f, o40 o40Var, int i) {
        this.U.V(yeVar, j, j2, j3, f, o40Var, i);
    }

    @Override // defpackage.dc2
    public final int W(float f) {
        return this.U.W(f);
    }

    public final void a() {
        cm0 cm0Var = this.U;
        am0 am0VarQ = cm0Var.V.q();
        ob2 ob2Var = this.V;
        if (ob2Var == null) {
            throw uq1.f("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        ku4 ku4Var = (ku4) ob2Var;
        ku4 ku4VarB = ku4Var.U.Z;
        if (ku4VarB != null && (ku4VarB.X & 4) != 0) {
            while (true) {
                if (ku4VarB != null) {
                    int i = ku4VarB.W;
                    if ((i & 2) == 0) {
                        if ((i & 4) != 0) {
                            break;
                        } else {
                            ku4VarB = ku4VarB.Z;
                        }
                    }
                }
                ku4VarB = null;
                break;
            }
        } else {
            ku4VarB = null;
            break;
        }
        if (ku4VarB == null) {
            z35 z35VarF = x99.f(ob2Var, 4);
            if (z35VarF.f1() == ku4Var.U) {
                z35VarF = z35VarF.p0;
                z35VarF.getClass();
            }
            z35VarF.v1(am0VarQ, (tg3) cm0Var.V.W);
            return;
        }
        ty4 ty4Var = null;
        while (ku4VarB != null) {
            if (ku4VarB instanceof kj2) {
                kj2 kj2Var = (kj2) ku4VarB;
                tg3 tg3Var = (tg3) cm0Var.V.W;
                z35 z35VarF2 = x99.f(kj2Var, 4);
                long jF = m6a.f(z35VarF2.W);
                u64 u64Var = z35VarF2.o0;
                u64Var.getClass();
                ((uc) x64.a(u64Var)).getSharedDrawScope().c(am0VarQ, jF, z35VarF2, kj2Var, tg3Var);
            } else if ((ku4VarB.W & 4) != 0 && (ku4VarB instanceof qb2)) {
                int i2 = 0;
                for (ku4 ku4Var2 = ((qb2) ku4VarB).j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                    if ((ku4Var2.W & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            ku4VarB = ku4Var2;
                        } else {
                            if (ty4Var == null) {
                                ty4Var = new ty4(new ku4[16]);
                            }
                            if (ku4VarB != null) {
                                ty4Var.c(ku4VarB);
                                ku4VarB = null;
                            }
                            ty4Var.c(ku4Var2);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            ku4VarB = x99.b(ty4Var);
        }
    }

    @Override // defpackage.lj2
    public final void a0(long j, float f, long j2, mj2 mj2Var, int i) {
        this.U.a0(j, f, j2, mj2Var, i);
    }

    @Override // defpackage.dc2
    public final float b() {
        return this.U.b();
    }

    public final void c(am0 am0Var, long j, z35 z35Var, kj2 kj2Var, tg3 tg3Var) {
        kj2 kj2Var2 = this.V;
        this.V = kj2Var;
        d64 d64Var = z35Var.o0.t0;
        cm0 cm0Var = this.U;
        dc2 dc2VarS = cm0Var.V.s();
        ic1 ic1Var = cm0Var.V;
        d64 d64VarU = ic1Var.u();
        am0 am0VarQ = ic1Var.q();
        long jY = ic1Var.y();
        tg3 tg3Var2 = (tg3) ic1Var.W;
        ic1Var.F(z35Var);
        ic1Var.G(d64Var);
        ic1Var.E(am0Var);
        ic1Var.H(j);
        ic1Var.W = tg3Var;
        am0Var.m();
        try {
            kj2Var.T(this);
            am0Var.j();
            ic1Var.F(dc2VarS);
            ic1Var.G(d64VarU);
            ic1Var.E(am0VarQ);
            ic1Var.H(jY);
            ic1Var.W = tg3Var2;
            this.V = kj2Var2;
        } catch (Throwable th) {
            am0Var.j();
            ic1Var.F(dc2VarS);
            ic1Var.G(d64VarU);
            ic1Var.E(am0VarQ);
            ic1Var.H(jY);
            ic1Var.W = tg3Var2;
            throw th;
        }
    }

    @Override // defpackage.lj2
    public final long d() {
        return this.U.d();
    }

    @Override // defpackage.lj2
    public final long d0() {
        return this.U.d0();
    }

    public final void e(long j, z83 z83Var, tg3 tg3Var) {
        tg3Var.e(this, getLayoutDirection(), j, new ni(22, this, this.V, z83Var));
    }

    @Override // defpackage.lj2
    public final void f(x80 x80Var, long j, long j2, float f, mj2 mj2Var, int i) {
        this.U.f(x80Var, j, j2, f, mj2Var, i);
    }

    @Override // defpackage.lj2
    public final void f0(long j, long j2, long j3, float f, o40 o40Var, int i) {
        this.U.f0(j, j2, j3, f, o40Var, i);
    }

    @Override // defpackage.dc2
    public final long g0(long j) {
        return this.U.g0(j);
    }

    @Override // defpackage.lj2
    public final d64 getLayoutDirection() {
        return this.U.U.b;
    }

    @Override // defpackage.lj2
    public final void h(zf zfVar, x80 x80Var, float f, mj2 mj2Var, int i) {
        this.U.h(zfVar, x80Var, f, mj2Var, i);
    }

    @Override // defpackage.dc2
    public final float k0(long j) {
        return this.U.k0(j);
    }

    @Override // defpackage.lj2
    public final void n(zf zfVar, long j, float f, mj2 mj2Var, int i) {
        this.U.n(zfVar, j, f, mj2Var, i);
    }

    @Override // defpackage.dc2
    public final float o() {
        return this.U.o();
    }

    @Override // defpackage.lj2
    public final void q(long j, long j2, long j3, long j4, mj2 mj2Var, float f, int i) {
        this.U.q(j, j2, j3, j4, mj2Var, f, i);
    }

    @Override // defpackage.lj2
    public final void r0(long j, long j2, long j3, float f, int i, int i2) {
        this.U.r0(j, j2, j3, f, i, i2);
    }

    @Override // defpackage.dc2
    public final long s0(float f) {
        return this.U.s0(f);
    }

    @Override // defpackage.lj2
    public final void t0(x80 x80Var, long j, long j2, float f, int i, float f2) {
        this.U.t0(x80Var, j, j2, f, i, f2);
    }

    @Override // defpackage.lj2
    public final void y(x80 x80Var, long j, long j2, long j3, float f, mj2 mj2Var) {
        this.U.y(x80Var, j, j2, j3, f, mj2Var);
    }
}
