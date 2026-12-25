package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m79 {
    public static final ms1 a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return new ms1(new float[]{f, f2, f3, f4, f5, f6, f7, f8});
    }

    public static final void b(lu4 lu4Var, boolean z, a01 a01Var, ef1 ef1Var, ra3 ra3Var, int i) {
        lu4Var.getClass();
        ra3Var.c0(-1791932379);
        int i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i | (ra3Var.g(z) ? 32 : 16) | (ra3Var.f(a01Var) ? 256 : 128) | (ra3Var.f(ef1Var) ? 2048 : 1024);
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            c(lu4Var, z, a01Var, ef1Var, 4, 2.6f, 2.2f, ra3Var, (i2 & 14) | 1794048 | (i2 & 112) | (i2 & 896) | (i2 & 7168), 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new g71(lu4Var, z, a01Var, ef1Var, i, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:70:0x014a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0155  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void c(final lu4 lu4Var, final boolean z, final a01 a01Var, final ef1 ef1Var, int i, float f, float f2, ra3 ra3Var, final int i2, final int i3) {
        final int i4;
        int i5;
        float f3;
        int i6;
        int i7;
        float f4;
        int i8;
        int i9;
        boolean z2;
        final float f5;
        final float f6;
        m16 m16VarT;
        int i10;
        lu4Var.getClass();
        ra3Var.c0(780674368);
        int i11 = (ra3Var.f(lu4Var) ? 4 : 2) | i2 | (ra3Var.g(z) ? 32 : 16) | (ra3Var.f(a01Var) ? 256 : 128) | (ra3Var.f(ef1Var) ? 2048 : 1024);
        int i12 = i3 & 16;
        if (i12 == 0) {
            if ((i2 & 24576) == 0) {
                i4 = i;
                i11 |= ra3Var.d(i4) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                if ((196608 & i2) == 0) {
                    f3 = f;
                    if (ra3Var.c(f3)) {
                        i6 = 131072;
                    } else {
                        i6 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i11 |= i6;
                }
                i7 = i3 & 64;
                if (i7 != 0) {
                    if ((1572864 & i2) == 0) {
                        f4 = f2;
                        if (ra3Var.c(f4)) {
                            i8 = 1048576;
                        } else {
                            i8 = 524288;
                        }
                        i11 |= i8;
                    }
                    i9 = i11;
                    if ((599187 & i9) != 599186) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (ra3Var.R(i9 & 1, z2)) {
                        if (i12 != 0) {
                            i10 = 5;
                        } else {
                            i10 = i4;
                        }
                        if (i5 != 0) {
                            f3 = 2.1f;
                        }
                        if (i7 != 0) {
                            f4 = 1.5f;
                        }
                        long jC = a01Var.c(ef1Var);
                        int i13 = i9 >> 3;
                        lu4 lu4VarB = c2a.b(lu4Var, a01Var, ef1Var, ra3Var, (i13 & 896) | (i9 & 14) | (i13 & 112), 0);
                        sn4 sn4VarD = o70.d(ro3.Z, false);
                        int iHashCode = Long.hashCode(ra3Var.T);
                        qk5 qk5VarL = ra3Var.l();
                        lu4 lu4VarD = x29.d(ra3Var, lu4VarB);
                        qk1.h.getClass();
                        ra3Var.e0();
                        if (ra3Var.S) {
                            ra3Var.k(u64.M0);
                        } else {
                            ra3Var.n0();
                        }
                        t58.e(m7a.a0, ra3Var, sn4VarD);
                        t58.e(m7a.Z, ra3Var, qk5VarL);
                        t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                        t58.d(ra3Var);
                        t58.e(m7a.Y, ra3Var, lu4VarD);
                        int i14 = i9 >> 6;
                        int i15 = 818086272 | (i13 & 14) | ((i9 >> 9) & 112) | (i14 & 7168) | (i14 & 57344);
                        int i16 = i10;
                        float f7 = f3;
                        float f8 = f4;
                        gt9.a(z, i16, f7, f8, jC, nt6.c, 0, true, 0.75f, 0.0f, null, ra3Var, i15, 6, 6400);
                        ra3Var.p(true);
                        i4 = i16;
                        f5 = f7;
                        f6 = f8;
                    } else {
                        ra3Var.U();
                        f5 = f3;
                        f6 = f4;
                    }
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new n93() { // from class: lt2
                            @Override // defpackage.n93
                            public final Object k(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                m79.c(lu4Var, z, a01Var, ef1Var, i4, f5, f6, (ra3) obj, hv9.j(i2 | 1), i3);
                                return mm7.a;
                            }
                        };
                    }
                }
                i11 |= 1572864;
                f4 = f2;
                i9 = i11;
                if ((599187 & i9) != 599186) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (ra3Var.R(i9 & 1, z2)) {
                    if (i12 != 0) {
                        i10 = 5;
                    } else {
                        i10 = i4;
                    }
                    if (i5 != 0) {
                        f3 = 2.1f;
                    }
                    if (i7 != 0) {
                        f4 = 1.5f;
                    }
                    long jC2 = a01Var.c(ef1Var);
                    int i17 = i9 >> 3;
                    lu4 lu4VarB2 = c2a.b(lu4Var, a01Var, ef1Var, ra3Var, (i17 & 896) | (i9 & 14) | (i17 & 112), 0);
                    sn4 sn4VarD2 = o70.d(ro3.Z, false);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarB2);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4VarD2);
                    t58.e(m7a.Z, ra3Var, qk5VarL2);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode2));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD2);
                    int i18 = i9 >> 6;
                    int i19 = 818086272 | (i17 & 14) | ((i9 >> 9) & 112) | (i18 & 7168) | (i18 & 57344);
                    int i110 = i10;
                    float f9 = f3;
                    float f10 = f4;
                    gt9.a(z, i110, f9, f10, jC2, nt6.c, 0, true, 0.75f, 0.0f, null, ra3Var, i19, 6, 6400);
                    ra3Var.p(true);
                    i4 = i110;
                    f5 = f9;
                    f6 = f10;
                } else {
                    ra3Var.U();
                    f5 = f3;
                    f6 = f4;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: lt2
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            m79.c(lu4Var, z, a01Var, ef1Var, i4, f5, f6, (ra3) obj, hv9.j(i2 | 1), i3);
                            return mm7.a;
                        }
                    };
                }
            }
            i11 |= 196608;
            f3 = f;
            i7 = i3 & 64;
            if (i7 != 0) {
                if ((1572864 & i2) == 0) {
                    f4 = f2;
                    if (ra3Var.c(f4)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i11 |= i8;
                }
                i9 = i11;
                if ((599187 & i9) != 599186) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (ra3Var.R(i9 & 1, z2)) {
                    if (i12 != 0) {
                        i10 = 5;
                    } else {
                        i10 = i4;
                    }
                    if (i5 != 0) {
                        f3 = 2.1f;
                    }
                    if (i7 != 0) {
                        f4 = 1.5f;
                    }
                    long jC3 = a01Var.c(ef1Var);
                    int i111 = i9 >> 3;
                    lu4 lu4VarB3 = c2a.b(lu4Var, a01Var, ef1Var, ra3Var, (i111 & 896) | (i9 & 14) | (i111 & 112), 0);
                    sn4 sn4VarD3 = o70.d(ro3.Z, false);
                    int iHashCode3 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL3 = ra3Var.l();
                    lu4 lu4VarD3 = x29.d(ra3Var, lu4VarB3);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4VarD3);
                    t58.e(m7a.Z, ra3Var, qk5VarL3);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode3));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD3);
                    int i112 = i9 >> 6;
                    int i113 = 818086272 | (i111 & 14) | ((i9 >> 9) & 112) | (i112 & 7168) | (i112 & 57344);
                    int i114 = i10;
                    float f11 = f3;
                    float f12 = f4;
                    gt9.a(z, i114, f11, f12, jC3, nt6.c, 0, true, 0.75f, 0.0f, null, ra3Var, i113, 6, 6400);
                    ra3Var.p(true);
                    i4 = i114;
                    f5 = f11;
                    f6 = f12;
                } else {
                    ra3Var.U();
                    f5 = f3;
                    f6 = f4;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: lt2
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            m79.c(lu4Var, z, a01Var, ef1Var, i4, f5, f6, (ra3) obj, hv9.j(i2 | 1), i3);
                            return mm7.a;
                        }
                    };
                }
            }
            i11 |= 1572864;
            f4 = f2;
            i9 = i11;
            if ((599187 & i9) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i9 & 1, z2)) {
                if (i12 != 0) {
                    i10 = 5;
                } else {
                    i10 = i4;
                }
                if (i5 != 0) {
                    f3 = 2.1f;
                }
                if (i7 != 0) {
                    f4 = 1.5f;
                }
                long jC4 = a01Var.c(ef1Var);
                int i115 = i9 >> 3;
                lu4 lu4VarB4 = c2a.b(lu4Var, a01Var, ef1Var, ra3Var, (i115 & 896) | (i9 & 14) | (i115 & 112), 0);
                sn4 sn4VarD4 = o70.d(ro3.Z, false);
                int iHashCode4 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL4 = ra3Var.l();
                lu4 lu4VarD4 = x29.d(ra3Var, lu4VarB4);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, sn4VarD4);
                t58.e(m7a.Z, ra3Var, qk5VarL4);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode4));
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD4);
                int i116 = i9 >> 6;
                int i117 = 818086272 | (i115 & 14) | ((i9 >> 9) & 112) | (i116 & 7168) | (i116 & 57344);
                int i118 = i10;
                float f13 = f3;
                float f14 = f4;
                gt9.a(z, i118, f13, f14, jC4, nt6.c, 0, true, 0.75f, 0.0f, null, ra3Var, i117, 6, 6400);
                ra3Var.p(true);
                i4 = i118;
                f5 = f13;
                f6 = f14;
            } else {
                ra3Var.U();
                f5 = f3;
                f6 = f4;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: lt2
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        m79.c(lu4Var, z, a01Var, ef1Var, i4, f5, f6, (ra3) obj, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i11 |= 24576;
        i4 = i;
        i5 = i3 & 32;
        if (i5 != 0) {
            if ((196608 & i2) == 0) {
                f3 = f;
                if (ra3Var.c(f3)) {
                    i6 = 131072;
                } else {
                    i6 = ShadeBlockUserService.DISABLE_EXPAND;
                }
                i11 |= i6;
            }
            i7 = i3 & 64;
            if (i7 != 0) {
                if ((1572864 & i2) == 0) {
                    f4 = f2;
                    if (ra3Var.c(f4)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i11 |= i8;
                }
                i9 = i11;
                if ((599187 & i9) != 599186) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (ra3Var.R(i9 & 1, z2)) {
                    if (i12 != 0) {
                        i10 = 5;
                    } else {
                        i10 = i4;
                    }
                    if (i5 != 0) {
                        f3 = 2.1f;
                    }
                    if (i7 != 0) {
                        f4 = 1.5f;
                    }
                    long jC5 = a01Var.c(ef1Var);
                    int i119 = i9 >> 3;
                    lu4 lu4VarB5 = c2a.b(lu4Var, a01Var, ef1Var, ra3Var, (i119 & 896) | (i9 & 14) | (i119 & 112), 0);
                    sn4 sn4VarD5 = o70.d(ro3.Z, false);
                    int iHashCode5 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL5 = ra3Var.l();
                    lu4 lu4VarD5 = x29.d(ra3Var, lu4VarB5);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4VarD5);
                    t58.e(m7a.Z, ra3Var, qk5VarL5);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode5));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD5);
                    int i1110 = i9 >> 6;
                    int i1111 = 818086272 | (i119 & 14) | ((i9 >> 9) & 112) | (i1110 & 7168) | (i1110 & 57344);
                    int i1112 = i10;
                    float f15 = f3;
                    float f16 = f4;
                    gt9.a(z, i1112, f15, f16, jC5, nt6.c, 0, true, 0.75f, 0.0f, null, ra3Var, i1111, 6, 6400);
                    ra3Var.p(true);
                    i4 = i1112;
                    f5 = f15;
                    f6 = f16;
                } else {
                    ra3Var.U();
                    f5 = f3;
                    f6 = f4;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: lt2
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            m79.c(lu4Var, z, a01Var, ef1Var, i4, f5, f6, (ra3) obj, hv9.j(i2 | 1), i3);
                            return mm7.a;
                        }
                    };
                }
            }
            i11 |= 1572864;
            f4 = f2;
            i9 = i11;
            if ((599187 & i9) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i9 & 1, z2)) {
                if (i12 != 0) {
                    i10 = 5;
                } else {
                    i10 = i4;
                }
                if (i5 != 0) {
                    f3 = 2.1f;
                }
                if (i7 != 0) {
                    f4 = 1.5f;
                }
                long jC6 = a01Var.c(ef1Var);
                int i1113 = i9 >> 3;
                lu4 lu4VarB6 = c2a.b(lu4Var, a01Var, ef1Var, ra3Var, (i1113 & 896) | (i9 & 14) | (i1113 & 112), 0);
                sn4 sn4VarD6 = o70.d(ro3.Z, false);
                int iHashCode6 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL6 = ra3Var.l();
                lu4 lu4VarD6 = x29.d(ra3Var, lu4VarB6);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, sn4VarD6);
                t58.e(m7a.Z, ra3Var, qk5VarL6);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode6));
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD6);
                int i1114 = i9 >> 6;
                int i1115 = 818086272 | (i1113 & 14) | ((i9 >> 9) & 112) | (i1114 & 7168) | (i1114 & 57344);
                int i1116 = i10;
                float f17 = f3;
                float f18 = f4;
                gt9.a(z, i1116, f17, f18, jC6, nt6.c, 0, true, 0.75f, 0.0f, null, ra3Var, i1115, 6, 6400);
                ra3Var.p(true);
                i4 = i1116;
                f5 = f17;
                f6 = f18;
            } else {
                ra3Var.U();
                f5 = f3;
                f6 = f4;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: lt2
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        m79.c(lu4Var, z, a01Var, ef1Var, i4, f5, f6, (ra3) obj, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i11 |= 196608;
        f3 = f;
        i7 = i3 & 64;
        if (i7 != 0) {
            if ((1572864 & i2) == 0) {
                f4 = f2;
                if (ra3Var.c(f4)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i11 |= i8;
            }
            i9 = i11;
            if ((599187 & i9) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i9 & 1, z2)) {
                if (i12 != 0) {
                    i10 = 5;
                } else {
                    i10 = i4;
                }
                if (i5 != 0) {
                    f3 = 2.1f;
                }
                if (i7 != 0) {
                    f4 = 1.5f;
                }
                long jC7 = a01Var.c(ef1Var);
                int i1117 = i9 >> 3;
                lu4 lu4VarB7 = c2a.b(lu4Var, a01Var, ef1Var, ra3Var, (i1117 & 896) | (i9 & 14) | (i1117 & 112), 0);
                sn4 sn4VarD7 = o70.d(ro3.Z, false);
                int iHashCode7 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL7 = ra3Var.l();
                lu4 lu4VarD7 = x29.d(ra3Var, lu4VarB7);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, sn4VarD7);
                t58.e(m7a.Z, ra3Var, qk5VarL7);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode7));
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD7);
                int i1118 = i9 >> 6;
                int i1119 = 818086272 | (i1117 & 14) | ((i9 >> 9) & 112) | (i1118 & 7168) | (i1118 & 57344);
                int i11110 = i10;
                float f19 = f3;
                float f110 = f4;
                gt9.a(z, i11110, f19, f110, jC7, nt6.c, 0, true, 0.75f, 0.0f, null, ra3Var, i1119, 6, 6400);
                ra3Var.p(true);
                i4 = i11110;
                f5 = f19;
                f6 = f110;
            } else {
                ra3Var.U();
                f5 = f3;
                f6 = f4;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: lt2
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        m79.c(lu4Var, z, a01Var, ef1Var, i4, f5, f6, (ra3) obj, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i11 |= 1572864;
        f4 = f2;
        i9 = i11;
        if ((599187 & i9) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ra3Var.R(i9 & 1, z2)) {
            if (i12 != 0) {
                i10 = 5;
            } else {
                i10 = i4;
            }
            if (i5 != 0) {
                f3 = 2.1f;
            }
            if (i7 != 0) {
                f4 = 1.5f;
            }
            long jC8 = a01Var.c(ef1Var);
            int i11111 = i9 >> 3;
            lu4 lu4VarB8 = c2a.b(lu4Var, a01Var, ef1Var, ra3Var, (i11111 & 896) | (i9 & 14) | (i11111 & 112), 0);
            sn4 sn4VarD8 = o70.d(ro3.Z, false);
            int iHashCode8 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL8 = ra3Var.l();
            lu4 lu4VarD8 = x29.d(ra3Var, lu4VarB8);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD8);
            t58.e(m7a.Z, ra3Var, qk5VarL8);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode8));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD8);
            int i11112 = i9 >> 6;
            int i11113 = 818086272 | (i11111 & 14) | ((i9 >> 9) & 112) | (i11112 & 7168) | (i11112 & 57344);
            int i11114 = i10;
            float f111 = f3;
            float f112 = f4;
            gt9.a(z, i11114, f111, f112, jC8, nt6.c, 0, true, 0.75f, 0.0f, null, ra3Var, i11113, 6, 6400);
            ra3Var.p(true);
            i4 = i11114;
            f5 = f111;
            f6 = f112;
        } else {
            ra3Var.U();
            f5 = f3;
            f6 = f4;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: lt2
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    m79.c(lu4Var, z, a01Var, ef1Var, i4, f5, f6, (ra3) obj, hv9.j(i2 | 1), i3);
                    return mm7.a;
                }
            };
        }
    }

    public static final void d(lu4 lu4Var, o9 o9Var, float f, boolean z, a01 a01Var, ef1 ef1Var, ra3 ra3Var, int i) {
        lu4Var.getClass();
        o9Var.getClass();
        ra3Var.c0(-813328808);
        int i2 = i | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.f(o9Var) ? 32 : 16) | (ra3Var.c(f) ? 256 : 128) | (ra3Var.g(z) ? 2048 : 1024) | (ra3Var.f(a01Var) ? 16384 : 8192) | (ra3Var.f(ef1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            er3 er3Var = a01Var.c;
            boolean z2 = er3Var != er3.U;
            mo6 mo6VarA = ns4.a(er3Var);
            sn4 sn4VarD = o70.d(o9Var, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z3 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z3) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            lu4 lu4VarB = iu4.b;
            lu4 lu4VarC = t18.b(2.0f, ze9.i(nt6.b(lu4VarB, 1.0f), f), true).c(z2 ? ln8.e(r48.d(lu4VarB, a01Var.b(ef1Var), mo6VarA), mo6VarA) : lu4VarB);
            sn4 sn4VarD2 = o70.d(ro3.Z, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            long jC = a01Var.c(ef1Var);
            xz2 xz2Var = nt6.c;
            if (z2) {
                float f2 = gn1.a;
                lu4VarB = g0a.b(lu4VarB, 0.813f, 0.813f);
            }
            gt9.a(z, 11, 2.1f, 1.9f, jC, xz2Var.c(lu4VarB), 0, false, 0.0f, 0.5f, Float.valueOf(0.45f), ra3Var, ((i2 >> 9) & 14) | 224688, 432, 1792);
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new kt2(lu4Var, o9Var, f, z, a01Var, ef1Var, i);
        }
    }

    public static int e(int i, int i2) {
        if (i2 < 0) {
            ev2.o("cannot store more than Integer.MAX_VALUE elements");
            return 0;
        }
        if (i2 <= i) {
            return i;
        }
        int i3 = i + (i >> 1) + 1;
        if (i3 < i2) {
            int iHighestOneBit = Integer.highestOneBit(i2 - 1);
            i3 = iHighestOneBit + iHighestOneBit;
        }
        if (i3 < 0) {
            return Integer.MAX_VALUE;
        }
        return i3;
    }
}
