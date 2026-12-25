package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cm4 extends ku4 implements m64, kj2, x33 {
    public int i0;
    public float j0;
    public dz6 n0;
    public tg3 o0;
    public final ji5 p0;
    public final mc2 s0;
    public final gi5 k0 = new gi5(0);
    public final gi5 l0 = new gi5(0);
    public final ji5 m0 = a5a.k(Boolean.FALSE);
    public final ji5 q0 = a5a.k(new zl4());
    public final lj r0 = pk4.a(0.0f);

    public cm4(int i, e83 e83Var, float f) {
        this.i0 = i;
        this.j0 = f;
        this.p0 = a5a.k(e83Var);
        this.s0 = a5a.e(new zy2(18, e83Var, this));
    }

    @Override // defpackage.m64
    public final int I(ah4 ah4Var, nn4 nn4Var, int i) {
        return nn4Var.e0(Integer.MAX_VALUE);
    }

    @Override // defpackage.ku4
    public final void P0() {
        tg3 tg3Var = this.o0;
        rg3 graphicsContext = ((uc) x99.i(this)).getGraphicsContext();
        if (tg3Var != null) {
            graphicsContext.a(tg3Var);
        }
        this.o0 = graphicsContext.b();
        Y0();
    }

    @Override // defpackage.ku4
    public final void Q0() {
        dz6 dz6Var = this.n0;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.n0 = null;
        tg3 tg3Var = this.o0;
        if (tg3Var != null) {
            ((uc) x99.i(this)).getGraphicsContext().a(tg3Var);
            this.o0 = null;
        }
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        float fA;
        float fFloatValue;
        int iA;
        long j;
        cm0 cm0Var = w64Var.U;
        int iA2 = ch2.a(this.j0, 0.0f);
        gi5 gi5Var = this.l0;
        lj ljVar = this.r0;
        gi5 gi5Var2 = this.k0;
        if (iA2 > 0) {
            int iOrdinal = w64Var.getLayoutDirection().ordinal();
            if (iOrdinal == 0) {
                fA = ((Number) ljVar.e()).floatValue();
            } else if (iOrdinal != 1) {
                ev2.m();
                return;
            } else {
                fFloatValue = (-((Number) ljVar.e()).floatValue()) + (gi5Var2.a() * 2) + X0();
                iA = gi5Var.a();
                fA = fFloatValue - iA;
            }
        } else {
            int iOrdinal2 = w64Var.getLayoutDirection().ordinal();
            if (iOrdinal2 == 0) {
                fA = (-((Number) ljVar.e()).floatValue()) + gi5Var2.a() + X0();
            } else if (iOrdinal2 != 1) {
                ev2.m();
                return;
            } else {
                fFloatValue = ((Number) ljVar.e()).floatValue() + gi5Var2.a();
                iA = gi5Var.a();
                fA = fFloatValue - iA;
            }
        }
        boolean z = fA < ((float) gi5Var2.a());
        boolean z2 = ((float) gi5Var.a()) + fA > ((float) (X0() + gi5Var2.a()));
        float fX0 = X0() + gi5Var2.a();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L));
        tg3 tg3Var = this.o0;
        if (tg3Var != null) {
            j = 4294967295L;
            w64Var.e((((long) ln4.i(fIntBitsToFloat)) & 4294967295L) | (((long) gi5Var2.a()) << 32), new bm4(w64Var, 0), tg3Var);
        } else {
            j = 4294967295L;
        }
        float fA2 = gi5Var.a();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cm0Var.d() & j));
        ic1 ic1Var = cm0Var.V;
        long jY = ic1Var.y();
        ic1Var.q().m();
        try {
            ((i36) ic1Var.V).F(0.0f, 0.0f, fA2, fIntBitsToFloat2, 1);
            float f = -fA;
            ((i36) cm0Var.V.V).U(f, 0.0f);
            try {
                tg3 tg3Var2 = this.o0;
                if (tg3Var2 != null) {
                    if (z) {
                        g2a.b(w64Var, tg3Var2);
                    }
                    if (z2) {
                        ((i36) cm0Var.V.V).U(fX0, 0.0f);
                        try {
                            g2a.b(w64Var, tg3Var2);
                            ((i36) cm0Var.V.V).U(-fX0, -0.0f);
                        } catch (Throwable th) {
                            ((i36) cm0Var.V.V).U(-fX0, -0.0f);
                            throw th;
                        }
                    }
                } else {
                    if (z) {
                        w64Var.a();
                    }
                    if (z2) {
                        ((i36) cm0Var.V.V).U(fX0, 0.0f);
                        try {
                            w64Var.a();
                            ((i36) cm0Var.V.V).U(-fX0, -0.0f);
                        } catch (Throwable th2) {
                            ((i36) cm0Var.V.V).U(-fX0, -0.0f);
                            throw th2;
                        }
                    }
                }
                ((i36) cm0Var.V.V).U(-f, -0.0f);
                uq1.r(ic1Var, jY);
            } catch (Throwable th3) {
                ((i36) cm0Var.V.V).U(-f, -0.0f);
                throw th3;
            }
        } catch (Throwable th4) {
            uq1.r(ic1Var, jY);
            throw th4;
        }
    }

    @Override // defpackage.m64
    public final int X(ah4 ah4Var, nn4 nn4Var, int i) {
        return 0;
    }

    public final int X0() {
        return ((Number) this.s0.getValue()).intValue();
    }

    public final void Y0() {
        dz6 dz6Var = this.n0;
        rp1 rp1Var = null;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        if (this.h0) {
            this.n0 = t7a.e(L0(), null, null, new hn3(dz6Var, this, rp1Var, 8), 3);
        }
    }

    @Override // defpackage.x33
    public final void c0(x43 x43Var) {
        this.m0.setValue(Boolean.valueOf(x43Var.a()));
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        tl5 tl5VarE = nn4Var.e(in1.a(j, 0, Integer.MAX_VALUE, 0, 0, 13));
        int iG = jn1.g(tl5VarE.U, j);
        gi5 gi5Var = this.l0;
        gi5Var.i(iG);
        this.k0.i(tl5VarE.U);
        return vn4Var.p0(gi5Var.a(), tl5VarE.V, lr2.U, new d0(tl5VarE, 9));
    }

    @Override // defpackage.m64
    public final int g(ah4 ah4Var, nn4 nn4Var, int i) {
        return nn4Var.c0(i);
    }

    @Override // defpackage.m64
    public final int r(ah4 ah4Var, nn4 nn4Var, int i) {
        return nn4Var.g(Integer.MAX_VALUE);
    }
}
