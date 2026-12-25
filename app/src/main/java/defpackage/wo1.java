package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wo1 extends ku4 implements kj2, m64, qk6 {
    public o9 i0;
    public zo1 j0;
    public float k0 = 1.0f;
    public boolean l0 = true;
    public ln1 m0;
    public final zt n0;

    public wo1(zt ztVar, o9 o9Var, zo1 zo1Var, ln1 ln1Var) {
        this.i0 = o9Var;
        this.j0 = zo1Var;
        this.m0 = ln1Var;
        this.n0 = ztVar;
    }

    @Override // defpackage.m64
    public final int I(ah4 ah4Var, nn4 nn4Var, int i) {
        long jB = jn1.b(0, i, 0, 0, 13);
        ln1 ln1Var = this.m0;
        if (ln1Var != null) {
            ln1Var.g(jB);
        }
        if (this.n0.i() == 9205357640488583168L) {
            return nn4Var.e0(i);
        }
        long jY0 = Y0(jB);
        return Math.max(in1.i(jY0), nn4Var.e0(i));
    }

    @Override // defpackage.ku4
    public final boolean M0() {
        return false;
    }

    @Override // defpackage.ku4
    public final void P0() {
        gr1 gr1VarL0 = L0();
        zt ztVar = this.n0;
        ztVar.f0 = gr1VarL0;
        ztVar.a();
    }

    @Override // defpackage.ku4
    public final void Q0() {
        this.n0.c();
    }

    @Override // defpackage.ku4
    public final void R0() {
        this.n0.o(null);
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        cm0 cm0Var = w64Var.U;
        long jX0 = X0(cm0Var.d());
        long jA = this.i0.a(vq7.b(jX0), vq7.b(cm0Var.d()), w64Var.getLayoutDirection());
        int i = (int) (jA >> 32);
        int i2 = (int) (jA & 4294967295L);
        ic1 ic1Var = cm0Var.V;
        long jY = ic1Var.y();
        ic1Var.q().m();
        try {
            i36 i36Var = (i36) ic1Var.V;
            if (this.l0) {
                i36.G(i36Var, 0.0f, 0.0f, 31);
            }
            i36Var.U(i, i2);
            this.n0.g(w64Var, jX0, this.k0, null);
            ic1Var.q().j();
            ic1Var.H(jY);
            w64Var.a();
        } catch (Throwable th) {
            uq1.r(ic1Var, jY);
            throw th;
        }
    }

    @Override // defpackage.m64
    public final int X(ah4 ah4Var, nn4 nn4Var, int i) {
        long jB = jn1.b(0, 0, 0, i, 7);
        ln1 ln1Var = this.m0;
        if (ln1Var != null) {
            ln1Var.g(jB);
        }
        if (this.n0.i() == 9205357640488583168L) {
            return nn4Var.X(i);
        }
        long jY0 = Y0(jB);
        return Math.max(in1.j(jY0), nn4Var.X(i));
    }

    public final long X0(long j) {
        if (ht6.f(j)) {
            return 0L;
        }
        long jI = this.n0.i();
        if (jI != 9205357640488583168L) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> 32));
            if (Math.abs(fIntBitsToFloat) > Float.MAX_VALUE) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            }
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI & 4294967295L));
            if (Math.abs(fIntBitsToFloat2) > Float.MAX_VALUE) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
            long jE = this.j0.e(jFloatToRawIntBits, j);
            if (Math.abs(Float.intBitsToFloat((int) (jE >> 32))) <= Float.MAX_VALUE && Math.abs(Float.intBitsToFloat((int) (4294967295L & jE))) <= Float.MAX_VALUE) {
                return f0a.b(jFloatToRawIntBits, jE);
            }
        }
        return j;
    }

    public final long Y0(long j) {
        float fJ;
        int i;
        float f;
        boolean zF = in1.f(j);
        boolean zE = in1.e(j);
        if (!zF || !zE) {
            boolean z = in1.d(j) && in1.c(j);
            zt ztVar = this.n0;
            long jI = ztVar.i();
            if (jI != 9205357640488583168L) {
                if (!z || (!zF && !zE)) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI & 4294967295L));
                    if (Math.abs(fIntBitsToFloat) <= Float.MAX_VALUE) {
                        int i2 = vq7.b;
                        float fJ2 = in1.j(j);
                        float fH = in1.h(j);
                        if (fIntBitsToFloat < fJ2) {
                            fIntBitsToFloat = fJ2;
                        }
                        if (fIntBitsToFloat <= fH) {
                            fH = fIntBitsToFloat;
                        }
                        fJ = fH;
                    } else {
                        fJ = in1.j(j);
                    }
                    if (Math.abs(fIntBitsToFloat2) <= Float.MAX_VALUE) {
                        int i3 = vq7.b;
                        float fI = in1.i(j);
                        float fG = in1.g(j);
                        if (fIntBitsToFloat2 < fI) {
                            fIntBitsToFloat2 = fI;
                        }
                        if (fIntBitsToFloat2 <= fG) {
                            fG = fIntBitsToFloat2;
                        }
                        f = fG;
                    } else {
                        i = in1.i(j);
                    }
                    long jX0 = X0((((long) Float.floatToRawIntBits(f)) & 4294967295L) | (((long) Float.floatToRawIntBits(fJ)) << 32));
                    return in1.a(j, jn1.g(ln4.i(Float.intBitsToFloat((int) (jX0 >> 32))), j), 0, jn1.f(ln4.i(Float.intBitsToFloat((int) (jX0 & 4294967295L))), j), 0, 10);
                }
                fJ = in1.h(j);
                i = in1.g(j);
                f = i;
                long jX1 = X0((((long) Float.floatToRawIntBits(f)) & 4294967295L) | (((long) Float.floatToRawIntBits(fJ)) << 32));
                return in1.a(j, jn1.g(ln4.i(Float.intBitsToFloat((int) (jX1 >> 32))), j), 0, jn1.f(ln4.i(Float.intBitsToFloat((int) (jX1 & 4294967295L))), j), 0, 10);
            }
            if (z && ((yt) ztVar.n0.U.getValue()).a() != null) {
                return in1.a(j, in1.h(j), 0, in1.g(j), 0, 10);
            }
        }
        return j;
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        ln1 ln1Var = this.m0;
        if (ln1Var != null) {
            ln1Var.g(j);
        }
        tl5 tl5VarE = nn4Var.e(Y0(j));
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 0));
    }

    @Override // defpackage.m64
    public final int g(ah4 ah4Var, nn4 nn4Var, int i) {
        long jB = jn1.b(0, 0, 0, i, 7);
        ln1 ln1Var = this.m0;
        if (ln1Var != null) {
            ln1Var.g(jB);
        }
        if (this.n0.i() == 9205357640488583168L) {
            return nn4Var.c0(i);
        }
        long jY0 = Y0(jB);
        return Math.max(in1.j(jY0), nn4Var.c0(i));
    }

    @Override // defpackage.m64
    public final int r(ah4 ah4Var, nn4 nn4Var, int i) {
        long jB = jn1.b(0, i, 0, 0, 13);
        ln1 ln1Var = this.m0;
        if (ln1Var != null) {
            ln1Var.g(jB);
        }
        if (this.n0.i() == 9205357640488583168L) {
            return nn4Var.g(i);
        }
        long jY0 = Y0(jB);
        return Math.max(in1.i(jY0), nn4Var.g(i));
    }

    @Override // defpackage.qk6
    public final void m0(zk6 zk6Var) {
    }
}
