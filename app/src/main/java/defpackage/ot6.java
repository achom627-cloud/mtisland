package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ot6 extends ku4 implements m64 {
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public boolean m0;

    @Override // defpackage.m64
    public final int I(ah4 ah4Var, nn4 nn4Var, int i) {
        long jX0 = X0(ah4Var);
        if (in1.e(jX0)) {
            return in1.g(jX0);
        }
        if (!this.m0) {
            i = jn1.g(i, jX0);
        }
        return jn1.f(nn4Var.e0(i), jX0);
    }

    @Override // defpackage.m64
    public final int X(ah4 ah4Var, nn4 nn4Var, int i) {
        long jX0 = X0(ah4Var);
        if (in1.f(jX0)) {
            return in1.h(jX0);
        }
        if (!this.m0) {
            i = jn1.f(i, jX0);
        }
        return jn1.g(nn4Var.X(i), jX0);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    public final long X0(vn4 vn4Var) {
        int iW;
        int iW2;
        int iW3;
        int i = 0;
        if (Float.isNaN(this.k0)) {
            iW = Integer.MAX_VALUE;
        } else {
            iW = vn4Var.W(this.k0);
            if (iW < 0) {
                iW = 0;
            }
        }
        if (Float.isNaN(this.l0)) {
            iW2 = Integer.MAX_VALUE;
        } else {
            iW2 = vn4Var.W(this.l0);
            if (iW2 < 0) {
                iW2 = 0;
            }
        }
        if (Float.isNaN(this.i0)) {
            iW3 = 0;
        } else {
            iW3 = vn4Var.W(this.i0);
            if (iW3 < 0) {
                iW3 = 0;
            }
            if (iW3 > iW) {
                iW3 = iW;
            }
            if (iW3 == Integer.MAX_VALUE) {
                iW3 = 0;
            }
        }
        if (!Float.isNaN(this.j0)) {
            int iW4 = vn4Var.W(this.j0);
            if (iW4 < 0) {
                iW4 = 0;
            }
            if (iW4 > iW2) {
                iW4 = iW2;
            }
            if (iW4 != Integer.MAX_VALUE) {
                i = iW4;
            }
        }
        return jn1.a(iW3, iW, i, iW2);
    }

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        int iJ;
        int iH;
        int i;
        int iG;
        long jA;
        long jX0 = X0(vn4Var);
        if (this.m0) {
            jA = jn1.e(j, jX0);
        } else {
            if (Float.isNaN(this.i0)) {
                iJ = in1.j(j);
                int iH2 = in1.h(jX0);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = in1.j(jX0);
            }
            if (Float.isNaN(this.k0)) {
                iH = in1.h(j);
                int iJ2 = in1.j(jX0);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = in1.h(jX0);
            }
            if (Float.isNaN(this.j0)) {
                i = in1.i(j);
                int iG2 = in1.g(jX0);
                if (i > iG2) {
                    i = iG2;
                }
            } else {
                i = in1.i(jX0);
            }
            if (Float.isNaN(this.l0)) {
                iG = in1.g(j);
                int i2 = in1.i(jX0);
                if (iG < i2) {
                    iG = i2;
                }
            } else {
                iG = in1.g(jX0);
            }
            jA = jn1.a(iJ, iH, i, iG);
        }
        tl5 tl5VarE = nn4Var.e(jA);
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 19));
    }

    @Override // defpackage.m64
    public final int g(ah4 ah4Var, nn4 nn4Var, int i) {
        long jX0 = X0(ah4Var);
        if (in1.f(jX0)) {
            return in1.h(jX0);
        }
        if (!this.m0) {
            i = jn1.f(i, jX0);
        }
        return jn1.g(nn4Var.c0(i), jX0);
    }

    @Override // defpackage.m64
    public final int r(ah4 ah4Var, nn4 nn4Var, int i) {
        long jX0 = X0(ah4Var);
        if (in1.e(jX0)) {
            return in1.g(jX0);
        }
        if (!this.m0) {
            i = jn1.g(i, jX0);
        }
        return jn1.f(nn4Var.g(i), jX0);
    }
}
