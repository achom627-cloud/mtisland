package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bp8 {
    public static final ij1 a = new ij1(-1814367373, false, new sj1(29));
    public static kt3 b;
    public static kt3 c;

    /* JADX WARN: Code duplicated, block: B:101:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x011a  */
    /* JADX WARN: Code duplicated, block: B:62:0x011d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0127  */
    /* JADX WARN: Code duplicated, block: B:73:0x0140  */
    /* JADX WARN: Code duplicated, block: B:75:0x0146 A[PHI: r37
      0x0146: PHI (r37v4 x83) = (r37v1 x83), (r37v5 x83) binds: [B:74:0x0144, B:72:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0149  */
    /* JADX WARN: Code duplicated, block: B:79:0x0153  */
    /* JADX WARN: Code duplicated, block: B:80:0x0156  */
    /* JADX WARN: Code duplicated, block: B:83:0x015e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0160  */
    /* JADX WARN: Code duplicated, block: B:87:0x01af  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d4  */
    public static final void a(final x83 x83Var, lu4 lu4Var, sq6 sq6Var, float f, boolean z, mo6 mo6Var, final long j, long j2, long j3, n93 n93Var, n93 n93Var2, au4 au4Var, final ij1 ij1Var, ra3 ra3Var, final int i) {
        int i2;
        final lu4 lu4Var2;
        final float f2;
        final boolean z2;
        final mo6 mo6Var2;
        final long j4;
        final long j5;
        final n93 n93Var3;
        final n93 n93Var4;
        final au4 au4Var2;
        n93 n93Var5;
        int i3;
        long j6;
        au4 au4Var3;
        final n93 n93Var6;
        final long j7;
        final lu4 lu4Var3;
        final float f3;
        final mo6 mo6Var3;
        final boolean z3;
        long j8;
        boolean z4;
        int i4;
        boolean z5;
        boolean z6;
        Object objO;
        x83 x83Var2;
        x83 x83Var3;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objO2;
        Object objO3;
        final sq6 sq6Var2 = sq6Var;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(1904798512);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.h(x83Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i5 = i2 | 48;
        if ((i & 384) == 0) {
            i5 |= ra3Var2.f(sq6Var2) ? 256 : 128;
        }
        int i6 = i5 | 27648;
        if ((196608 & i) == 0) {
            i6 = 93184 | i5;
        }
        if ((1572864 & i) == 0) {
            i6 |= ra3Var2.e(j) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i6 |= 4194304;
        }
        int i7 = 100663296 | i6;
        if ((805306368 & i) == 0) {
            i7 = 369098752 | i6;
        }
        boolean z10 = true;
        byte b2 = 0;
        if (ra3Var2.R(i7 & 1, (306783379 & i7) != 306783378)) {
            ra3Var2.W();
            if ((i & 1) == 0 || ra3Var2.A()) {
                mo6 mo6VarB = vp6.b(3, ra3Var2);
                long jB = hg1.b(j, ra3Var2);
                long jB2 = ef1.b(0.32f, hg1.e(29, ra3Var2));
                xj1 xj1Var = new xj1(27, b2);
                au4 au4Var4 = new au4();
                iu4 iu4Var = iu4.b;
                n93Var5 = z19.a;
                i3 = i7 & (-1908867073);
                j6 = jB2;
                au4Var3 = au4Var4;
                n93Var6 = xj1Var;
                j7 = jB;
                lu4Var3 = iu4Var;
                f3 = 640.0f;
                mo6Var3 = mo6VarB;
                z3 = true;
            } else {
                ra3Var2.U();
                lu4Var3 = lu4Var;
                f3 = f;
                z3 = z;
                j7 = j2;
                n93Var5 = n93Var;
                au4Var3 = au4Var;
                i3 = i7 & (-1908867073);
                mo6Var3 = mo6Var;
                j6 = j3;
                n93Var6 = n93Var2;
            }
            ra3Var2.q();
            Object objO4 = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO4 == lo8Var) {
                objO4 = f79.j(ra3Var2);
                ra3Var2.k0(objO4);
            }
            gr1 gr1Var = (gr1) objO4;
            int i8 = (i3 & 896) ^ 384;
            final au4 au4Var5 = au4Var3;
            if (i8 <= 256 || !ra3Var2.f(sq6Var2)) {
                j8 = j6;
                if ((i3 & 384) != 256) {
                    z4 = false;
                }
                boolean zH = z4 | ra3Var2.h(gr1Var);
                i4 = i3 & 14;
                if (i4 == 4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = zH | z5;
                objO = ra3Var2.O();
                if (z6 || objO == lo8Var) {
                    objO = new n60(sq6Var2, gr1Var, x83Var, 2);
                    ra3Var2.k0(objO);
                }
                x83Var2 = (x83) objO;
                if (i8 > 256 || !ra3Var2.f(sq6Var2)) {
                    x83Var3 = x83Var2;
                    if ((i3 & 384) != 256) {
                        z7 = false;
                    }
                    boolean zH2 = z7 | ra3Var2.h(gr1Var);
                    if (i4 == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | zH2;
                    objO2 = ra3Var2.O();
                    if (z9 || objO2 == lo8Var) {
                        objO2 = new n60(sq6Var2, gr1Var, x83Var, 3);
                        ra3Var2.k0(objO2);
                    }
                    x83 x83Var4 = (x83) objO2;
                    final long j9 = j8;
                    int i9 = i3;
                    final n93 n93Var7 = n93Var5;
                    final x83 x83Var5 = x83Var3;
                    n93 n93Var8 = new n93() { // from class: rt4
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ra3 ra3Var3 = (ra3) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (ra3Var3.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                                xz2 xz2Var = nt6.c;
                                Object objO5 = ra3Var3.O();
                                lo8 lo8Var2 = wk1.a;
                                if (objO5 == lo8Var2) {
                                    objO5 = new ib4(14);
                                    ra3Var3.k0(objO5);
                                }
                                lu4 lu4VarB = pk6.b(xz2Var, false, (z83) objO5);
                                sn4 sn4VarD = o70.d(ro3.V, false);
                                int iHashCode = Long.hashCode(ra3Var3.T);
                                qk5 qk5VarL = ra3Var3.l();
                                lu4 lu4VarD = x29.d(ra3Var3, lu4VarB);
                                qk1.h.getClass();
                                ra3Var3.e0();
                                if (ra3Var3.S) {
                                    ra3Var3.k(u64.M0);
                                } else {
                                    ra3Var3.n0();
                                }
                                t58.e(m7a.a0, ra3Var3, sn4VarD);
                                t58.e(m7a.Z, ra3Var3, qk5VarL);
                                t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                                t58.d(ra3Var3);
                                t58.e(m7a.Y, ra3Var3, lu4VarD);
                                sq6 sq6Var3 = sq6Var2;
                                boolean zF = ra3Var3.f(sq6Var3);
                                Object objO6 = ra3Var3.O();
                                if (zF || objO6 == lo8Var2) {
                                    objO6 = new uq6(sq6Var3);
                                    ra3Var3.k0(objO6);
                                }
                                uq6 uq6Var = (uq6) objO6;
                                Object objO7 = ra3Var3.O();
                                if (objO7 == lo8Var2) {
                                    objO7 = a5a.e(new nz2(21, sq6Var3));
                                    ra3Var3.k0(objO7);
                                }
                                qz6 qz6VarB = wj.b(((Boolean) ((qz6) objO7).getValue()).booleanValue() ? 1.0f : 0.0f, ox8.d(3, ra3Var3), "ScrimAlphaAnimation", ra3Var3, 3072, 20);
                                String strB = w6a.b(R.string.close_sheet, ra3Var3);
                                au4 au4Var6 = au4Var5;
                                x83 x83Var6 = au4Var6.c ? x83Var5 : null;
                                boolean zF2 = ra3Var3.f(qz6VarB);
                                Object objO8 = ra3Var3.O();
                                if (zF2 || objO8 == lo8Var2) {
                                    objO8 = new fq0(qz6VarB, 19);
                                    ra3Var3.k0(objO8);
                                }
                                xj9.a(strB, null, x83Var6, (x83) objO8, j9, ra3Var3, 0);
                                z6a.a(t70.a.a(lu4Var3, ro3.W).c(new km7(uq6Var)), sq6Var3, x83Var, f3, z3, au4Var6.b, n93Var7, n93Var6, mo6Var3, j, j7, 0.0f, ij1Var, ra3Var3, 0);
                                ra3Var3.p(true);
                            } else {
                                ra3Var3.U();
                            }
                            return mm7.a;
                        }
                    };
                    sq6Var2 = sq6Var2;
                    ep8.a(x83Var4, j7, au4Var5, i29.c(-1328793519, n93Var8, ra3Var), ra3Var, 3456);
                    ra3Var2 = ra3Var;
                    if (sq6Var2.e.g().c(tq6.V)) {
                        ra3Var2.a0(748189566);
                        if ((i8 > 256 || !ra3Var2.f(sq6Var2)) && (i9 & 384) != 256) {
                        }
                        objO3 = ra3Var2.O();
                        if (z10 || objO3 == lo8Var) {
                            objO3 = new w60(sq6Var2, null, 7);
                            ra3Var2.k0(objO3);
                        }
                        f79.c((n93) objO3, ra3Var2, sq6Var2);
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(748547058);
                        ra3Var2.p(false);
                    }
                    n93Var3 = n93Var7;
                    n93Var4 = n93Var6;
                    long j10 = j7;
                    au4Var2 = au4Var5;
                    lu4Var2 = lu4Var3;
                    mo6Var2 = mo6Var3;
                    j5 = j9;
                    f2 = f3;
                    z2 = z3;
                    j4 = j10;
                } else {
                    x83Var3 = x83Var2;
                }
                z7 = true;
                boolean zH3 = z7 | ra3Var2.h(gr1Var);
                if (i4 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z8 | zH3;
                objO2 = ra3Var2.O();
                if (z9) {
                    objO2 = new n60(sq6Var2, gr1Var, x83Var, 3);
                    ra3Var2.k0(objO2);
                } else {
                    objO2 = new n60(sq6Var2, gr1Var, x83Var, 3);
                    ra3Var2.k0(objO2);
                }
                x83 x83Var6 = (x83) objO2;
                final long j11 = j8;
                int i10 = i3;
                final n93 n93Var9 = n93Var5;
                final x83 x83Var7 = x83Var3;
                n93 n93Var10 = new n93() { // from class: rt4
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ra3 ra3Var3 = (ra3) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (ra3Var3.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                            xz2 xz2Var = nt6.c;
                            Object objO5 = ra3Var3.O();
                            lo8 lo8Var2 = wk1.a;
                            if (objO5 == lo8Var2) {
                                objO5 = new ib4(14);
                                ra3Var3.k0(objO5);
                            }
                            lu4 lu4VarB = pk6.b(xz2Var, false, (z83) objO5);
                            sn4 sn4VarD = o70.d(ro3.V, false);
                            int iHashCode = Long.hashCode(ra3Var3.T);
                            qk5 qk5VarL = ra3Var3.l();
                            lu4 lu4VarD = x29.d(ra3Var3, lu4VarB);
                            qk1.h.getClass();
                            ra3Var3.e0();
                            if (ra3Var3.S) {
                                ra3Var3.k(u64.M0);
                            } else {
                                ra3Var3.n0();
                            }
                            t58.e(m7a.a0, ra3Var3, sn4VarD);
                            t58.e(m7a.Z, ra3Var3, qk5VarL);
                            t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                            t58.d(ra3Var3);
                            t58.e(m7a.Y, ra3Var3, lu4VarD);
                            sq6 sq6Var3 = sq6Var2;
                            boolean zF = ra3Var3.f(sq6Var3);
                            Object objO6 = ra3Var3.O();
                            if (zF || objO6 == lo8Var2) {
                                objO6 = new uq6(sq6Var3);
                                ra3Var3.k0(objO6);
                            }
                            uq6 uq6Var = (uq6) objO6;
                            Object objO7 = ra3Var3.O();
                            if (objO7 == lo8Var2) {
                                objO7 = a5a.e(new nz2(21, sq6Var3));
                                ra3Var3.k0(objO7);
                            }
                            qz6 qz6VarB = wj.b(((Boolean) ((qz6) objO7).getValue()).booleanValue() ? 1.0f : 0.0f, ox8.d(3, ra3Var3), "ScrimAlphaAnimation", ra3Var3, 3072, 20);
                            String strB = w6a.b(R.string.close_sheet, ra3Var3);
                            au4 au4Var6 = au4Var5;
                            x83 x83Var8 = au4Var6.c ? x83Var7 : null;
                            boolean zF2 = ra3Var3.f(qz6VarB);
                            Object objO8 = ra3Var3.O();
                            if (zF2 || objO8 == lo8Var2) {
                                objO8 = new fq0(qz6VarB, 19);
                                ra3Var3.k0(objO8);
                            }
                            xj9.a(strB, null, x83Var8, (x83) objO8, j11, ra3Var3, 0);
                            z6a.a(t70.a.a(lu4Var3, ro3.W).c(new km7(uq6Var)), sq6Var3, x83Var, f3, z3, au4Var6.b, n93Var9, n93Var6, mo6Var3, j, j7, 0.0f, ij1Var, ra3Var3, 0);
                            ra3Var3.p(true);
                        } else {
                            ra3Var3.U();
                        }
                        return mm7.a;
                    }
                };
                sq6Var2 = sq6Var2;
                ep8.a(x83Var6, j7, au4Var5, i29.c(-1328793519, n93Var10, ra3Var), ra3Var, 3456);
                ra3Var2 = ra3Var;
                if (sq6Var2.e.g().c(tq6.V)) {
                    ra3Var2.a0(748189566);
                    z10 = i8 > 256 ? false : false;
                    objO3 = ra3Var2.O();
                    if (z10) {
                        objO3 = new w60(sq6Var2, null, 7);
                        ra3Var2.k0(objO3);
                    } else {
                        objO3 = new w60(sq6Var2, null, 7);
                        ra3Var2.k0(objO3);
                    }
                    f79.c((n93) objO3, ra3Var2, sq6Var2);
                    ra3Var2.p(false);
                } else {
                    ra3Var2.a0(748547058);
                    ra3Var2.p(false);
                }
                n93Var3 = n93Var9;
                n93Var4 = n93Var6;
                long j12 = j7;
                au4Var2 = au4Var5;
                lu4Var2 = lu4Var3;
                mo6Var2 = mo6Var3;
                j5 = j11;
                f2 = f3;
                z2 = z3;
                j4 = j12;
            } else {
                j8 = j6;
            }
            z4 = true;
            boolean zH4 = z4 | ra3Var2.h(gr1Var);
            i4 = i3 & 14;
            if (i4 == 4) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = zH4 | z5;
            objO = ra3Var2.O();
            if (z6) {
                objO = new n60(sq6Var2, gr1Var, x83Var, 2);
                ra3Var2.k0(objO);
            } else {
                objO = new n60(sq6Var2, gr1Var, x83Var, 2);
                ra3Var2.k0(objO);
            }
            x83Var2 = (x83) objO;
            if (i8 > 256) {
                x83Var3 = x83Var2;
                if ((i3 & 384) != 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            } else {
                x83Var3 = x83Var2;
                if ((i3 & 384) != 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            }
            boolean zH5 = z7 | ra3Var2.h(gr1Var);
            if (i4 == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z8 | zH5;
            objO2 = ra3Var2.O();
            if (z9) {
                objO2 = new n60(sq6Var2, gr1Var, x83Var, 3);
                ra3Var2.k0(objO2);
            } else {
                objO2 = new n60(sq6Var2, gr1Var, x83Var, 3);
                ra3Var2.k0(objO2);
            }
            x83 x83Var8 = (x83) objO2;
            final long j13 = j8;
            int i11 = i3;
            final n93 n93Var11 = n93Var5;
            final x83 x83Var9 = x83Var3;
            n93 n93Var12 = new n93() { // from class: rt4
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ra3 ra3Var3 = (ra3) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (ra3Var3.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        xz2 xz2Var = nt6.c;
                        Object objO5 = ra3Var3.O();
                        lo8 lo8Var2 = wk1.a;
                        if (objO5 == lo8Var2) {
                            objO5 = new ib4(14);
                            ra3Var3.k0(objO5);
                        }
                        lu4 lu4VarB = pk6.b(xz2Var, false, (z83) objO5);
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode = Long.hashCode(ra3Var3.T);
                        qk5 qk5VarL = ra3Var3.l();
                        lu4 lu4VarD = x29.d(ra3Var3, lu4VarB);
                        qk1.h.getClass();
                        ra3Var3.e0();
                        if (ra3Var3.S) {
                            ra3Var3.k(u64.M0);
                        } else {
                            ra3Var3.n0();
                        }
                        t58.e(m7a.a0, ra3Var3, sn4VarD);
                        t58.e(m7a.Z, ra3Var3, qk5VarL);
                        t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                        t58.d(ra3Var3);
                        t58.e(m7a.Y, ra3Var3, lu4VarD);
                        sq6 sq6Var3 = sq6Var2;
                        boolean zF = ra3Var3.f(sq6Var3);
                        Object objO6 = ra3Var3.O();
                        if (zF || objO6 == lo8Var2) {
                            objO6 = new uq6(sq6Var3);
                            ra3Var3.k0(objO6);
                        }
                        uq6 uq6Var = (uq6) objO6;
                        Object objO7 = ra3Var3.O();
                        if (objO7 == lo8Var2) {
                            objO7 = a5a.e(new nz2(21, sq6Var3));
                            ra3Var3.k0(objO7);
                        }
                        qz6 qz6VarB = wj.b(((Boolean) ((qz6) objO7).getValue()).booleanValue() ? 1.0f : 0.0f, ox8.d(3, ra3Var3), "ScrimAlphaAnimation", ra3Var3, 3072, 20);
                        String strB = w6a.b(R.string.close_sheet, ra3Var3);
                        au4 au4Var6 = au4Var5;
                        x83 x83Var10 = au4Var6.c ? x83Var9 : null;
                        boolean zF2 = ra3Var3.f(qz6VarB);
                        Object objO8 = ra3Var3.O();
                        if (zF2 || objO8 == lo8Var2) {
                            objO8 = new fq0(qz6VarB, 19);
                            ra3Var3.k0(objO8);
                        }
                        xj9.a(strB, null, x83Var10, (x83) objO8, j13, ra3Var3, 0);
                        z6a.a(t70.a.a(lu4Var3, ro3.W).c(new km7(uq6Var)), sq6Var3, x83Var, f3, z3, au4Var6.b, n93Var11, n93Var6, mo6Var3, j, j7, 0.0f, ij1Var, ra3Var3, 0);
                        ra3Var3.p(true);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            };
            sq6Var2 = sq6Var2;
            ep8.a(x83Var8, j7, au4Var5, i29.c(-1328793519, n93Var12, ra3Var), ra3Var, 3456);
            ra3Var2 = ra3Var;
            if (sq6Var2.e.g().c(tq6.V)) {
                ra3Var2.a0(748189566);
                if (i8 > 256) {
                }
                objO3 = ra3Var2.O();
                if (z10) {
                    objO3 = new w60(sq6Var2, null, 7);
                    ra3Var2.k0(objO3);
                } else {
                    objO3 = new w60(sq6Var2, null, 7);
                    ra3Var2.k0(objO3);
                }
                f79.c((n93) objO3, ra3Var2, sq6Var2);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(748547058);
                ra3Var2.p(false);
            }
            n93Var3 = n93Var11;
            n93Var4 = n93Var6;
            long j14 = j7;
            au4Var2 = au4Var5;
            lu4Var2 = lu4Var3;
            mo6Var2 = mo6Var3;
            j5 = j13;
            f2 = f3;
            z2 = z3;
            j4 = j14;
        } else {
            ra3Var2.U();
            lu4Var2 = lu4Var;
            f2 = f;
            z2 = z;
            mo6Var2 = mo6Var;
            j4 = j2;
            j5 = j3;
            n93Var3 = n93Var;
            n93Var4 = n93Var2;
            au4Var2 = au4Var;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: st4
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i | 1);
                    bp8.a(x83Var, lu4Var2, sq6Var2, f2, z2, mo6Var2, j, j4, j5, n93Var3, n93Var4, au4Var2, ij1Var, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(19.0f, 6.41f, 17.59f, 5.0f);
        bj5VarK.h(12.0f, 10.59f);
        bj5VarK.h(6.41f, 5.0f);
        bj5VarK.h(5.0f, 6.41f);
        bj5VarK.h(10.59f, 12.0f);
        bj5VarK.h(5.0f, 17.59f);
        bj5VarK.h(6.41f, 19.0f);
        bj5VarK.h(12.0f, 13.41f);
        bj5VarK.h(17.59f, 19.0f);
        bj5VarK.h(19.0f, 17.59f);
        hi0.A(bj5VarK, 13.41f, 12.0f, 19.0f, 6.41f);
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.VideoLibrary", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(4.0f, 6.0f);
        bj5Var.h(2.0f, 6.0f);
        bj5Var.o(14.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        hi0.u(bj5Var, 14.0f, -2.0f, 4.0f, 20.0f);
        hi0.z(bj5Var, 4.0f, 6.0f, 20.0f, 2.0f);
        bj5Var.h(8.0f, 2.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(12.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(12.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(22.0f, 4.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5Var, 20.0f, 16.0f, 8.0f, 16.0f);
        uq1.A(bj5Var, 8.0f, 4.0f, 12.0f, 12.0f);
        bj5Var.j(12.0f, 5.5f);
        bj5Var.o(9.0f);
        bj5Var.i(6.0f, -4.5f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
