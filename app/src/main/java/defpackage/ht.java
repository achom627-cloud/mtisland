package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ht extends ku4 implements m64 {
    public float i0;
    public boolean j0;

    @Override // defpackage.m64
    public final int I(ah4 ah4Var, nn4 nn4Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.i0) : nn4Var.e0(i);
    }

    @Override // defpackage.m64
    public final int X(ah4 ah4Var, nn4 nn4Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.i0) : nn4Var.X(i);
    }

    public final long X0(long j, boolean z) {
        int iRound;
        int iG = in1.g(j);
        if (iG == Integer.MAX_VALUE || (iRound = Math.round(iG * this.i0)) <= 0) {
            return 0L;
        }
        if (!z || t18.d(iRound, iG, j)) {
            return (((long) iRound) << 32) | (((long) iG) & 4294967295L);
        }
        return 0L;
    }

    public final long Y0(long j, boolean z) {
        int iRound;
        int iH = in1.h(j);
        if (iH == Integer.MAX_VALUE || (iRound = Math.round(iH / this.i0)) <= 0) {
            return 0L;
        }
        if (!z || t18.d(iH, iRound, j)) {
            return (((long) iH) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    public final long Z0(long j, boolean z) {
        int i = in1.i(j);
        int iRound = Math.round(i * this.i0);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || t18.d(iRound, i, j)) {
            return (((long) iRound) << 32) | (((long) i) & 4294967295L);
        }
        return 0L;
    }

    public final long a1(long j, boolean z) {
        int iJ = in1.j(j);
        int iRound = Math.round(iJ / this.i0);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || t18.d(iJ, iRound, j)) {
            return (((long) iJ) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        long jX0;
        if (this.j0) {
            jX0 = X0(j, true);
            if (tx3.a(jX0, 0L)) {
                jX0 = Y0(j, true);
                if (tx3.a(jX0, 0L)) {
                    jX0 = Z0(j, true);
                    if (tx3.a(jX0, 0L)) {
                        jX0 = a1(j, true);
                        if (tx3.a(jX0, 0L)) {
                            jX0 = X0(j, false);
                            if (tx3.a(jX0, 0L)) {
                                jX0 = Y0(j, false);
                                if (tx3.a(jX0, 0L)) {
                                    jX0 = Z0(j, false);
                                    if (tx3.a(jX0, 0L)) {
                                        jX0 = a1(j, false);
                                        if (tx3.a(jX0, 0L)) {
                                            jX0 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            jX0 = Y0(j, true);
            if (tx3.a(jX0, 0L)) {
                jX0 = X0(j, true);
                if (tx3.a(jX0, 0L)) {
                    jX0 = a1(j, true);
                    if (tx3.a(jX0, 0L)) {
                        jX0 = Z0(j, true);
                        if (tx3.a(jX0, 0L)) {
                            jX0 = Y0(j, false);
                            if (tx3.a(jX0, 0L)) {
                                jX0 = X0(j, false);
                                if (tx3.a(jX0, 0L)) {
                                    jX0 = a1(j, false);
                                    if (tx3.a(jX0, 0L)) {
                                        jX0 = Z0(j, false);
                                        if (tx3.a(jX0, 0L)) {
                                            jX0 = 0;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!tx3.a(jX0, 0L)) {
            int i = (int) (jX0 >> 32);
            int i2 = (int) (4294967295L & jX0);
            if (!((i >= 0) & (i2 >= 0))) {
                xv3.a("width and height must be >= 0");
            }
            j = jn1.h(i, i, i2, i2);
        }
        tl5 tl5VarE = nn4Var.e(j);
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 2));
    }

    @Override // defpackage.m64
    public final int g(ah4 ah4Var, nn4 nn4Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.i0) : nn4Var.c0(i);
    }

    @Override // defpackage.m64
    public final int r(ah4 ah4Var, nn4 nn4Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.i0) : nn4Var.g(i);
    }
}
