package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class za9 {
    public static kt3 a;
    public static kt3 b;

    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x0107  */
    /* JADX WARN: Code duplicated, block: B:71:0x010d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0141  */
    /* JADX WARN: Code duplicated, block: B:76:0x0145  */
    /* JADX WARN: Code duplicated, block: B:78:0x015f  */
    /* JADX WARN: Code duplicated, block: B:81:0x016a  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void a(final float f, final int i, final lu4 lu4Var, final a01 a01Var, ef1 ef1Var, float f2, ra3 ra3Var, final int i2, final int i3) {
        float f3;
        int i4;
        ef1 ef1Var2;
        int i5;
        float f4;
        int i6;
        boolean z;
        final ef1 ef1Var3;
        final float f5;
        m16 m16VarT;
        ef1 ef1Var4;
        float f6;
        qz6 qz6VarB;
        boolean zF;
        Object objO;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        a01Var.getClass();
        ra3Var2.c0(733825727);
        if ((i2 & 6) == 0) {
            f3 = f;
            i4 = (ra3Var2.c(f3) ? 4 : 2) | i2;
        } else {
            f3 = f;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var2.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var2.f(lu4Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? ra3Var2.f(a01Var) : ra3Var2.h(a01Var) ? 2048 : 1024;
        }
        int i7 = i3 & 16;
        if (i7 == 0) {
            if ((i2 & 24576) == 0) {
                ef1Var2 = ef1Var;
                i4 |= ra3Var2.f(ef1Var2) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                if ((196608 & i2) == 0) {
                    f4 = f2;
                    if (ra3Var2.c(f4)) {
                        i6 = 131072;
                    } else {
                        i6 = ShadeBlockUserService.DISABLE_EXPAND;
                    }
                    i4 |= i6;
                }
                if ((74899 & i4) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (ra3Var2.R(i4 & 1, z)) {
                    if (i7 != 0) {
                        ef1Var4 = null;
                    } else {
                        ef1Var4 = ef1Var2;
                    }
                    if (i5 != 0) {
                        f6 = 0.0f;
                    } else {
                        f6 = f4;
                    }
                    oy4 oy4VarF = kw9.f(i, ra3Var2, (i4 >> 3) & 14);
                    qz6VarB = wj.b(f3, null, null, ra3Var, i4 & 14, 30);
                    long jC = a01Var.c(ef1Var4);
                    ef1 ef1Var5 = ef1Var4;
                    lu4 lu4VarB = c2a.b(lu4Var, a01Var, ef1Var5, ra3Var, (i4 >> 6) & 1022, 0);
                    ui4 ui4VarF = r48.f(jC, ra3Var);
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
                    ji4 ji4Var = (ji4) oy4VarF.getValue();
                    lu4 lu4VarD2 = ny9.d(nt6.c, f6);
                    zF = ra3Var.f(qz6VarB);
                    objO = ra3Var.O();
                    if (zF || objO == wk1.a) {
                        objO = new fq0(qz6VarB, 17);
                        ra3Var.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    ra3Var2 = ra3Var;
                    q48.b(ji4Var, x83Var, lu4VarD2, ui4VarF, ra3Var2, 1073741824);
                    ra3Var2.p(true);
                    ef1Var3 = ef1Var5;
                    f5 = f6;
                } else {
                    ra3Var2.U();
                    ef1Var3 = ef1Var2;
                    f5 = f4;
                }
                m16VarT = ra3Var2.t();
                if (m16VarT != null) {
                    m16VarT.d = new n93() { // from class: aj4
                        @Override // defpackage.n93
                        public final Object k(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            za9.a(f, i, lu4Var, a01Var, ef1Var3, f5, (ra3) obj, hv9.j(i2 | 1), i3);
                            return mm7.a;
                        }
                    };
                }
            }
            i4 |= 196608;
            f4 = f2;
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var2.R(i4 & 1, z)) {
                if (i7 != 0) {
                    ef1Var4 = null;
                } else {
                    ef1Var4 = ef1Var2;
                }
                if (i5 != 0) {
                    f6 = 0.0f;
                } else {
                    f6 = f4;
                }
                oy4 oy4VarF2 = kw9.f(i, ra3Var2, (i4 >> 3) & 14);
                qz6VarB = wj.b(f3, null, null, ra3Var, i4 & 14, 30);
                long jC2 = a01Var.c(ef1Var4);
                ef1 ef1Var6 = ef1Var4;
                lu4 lu4VarB2 = c2a.b(lu4Var, a01Var, ef1Var6, ra3Var, (i4 >> 6) & 1022, 0);
                ui4 ui4VarF2 = r48.f(jC2, ra3Var);
                sn4 sn4VarD2 = o70.d(ro3.Z, false);
                int iHashCode2 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL2 = ra3Var.l();
                lu4 lu4VarD3 = x29.d(ra3Var, lu4VarB2);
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
                t58.e(m7a.Y, ra3Var, lu4VarD3);
                ji4 ji4Var2 = (ji4) oy4VarF2.getValue();
                lu4 lu4VarD4 = ny9.d(nt6.c, f6);
                zF = ra3Var.f(qz6VarB);
                objO = ra3Var.O();
                if (zF) {
                    objO = new fq0(qz6VarB, 17);
                    ra3Var.k0(objO);
                } else {
                    objO = new fq0(qz6VarB, 17);
                    ra3Var.k0(objO);
                }
                x83 x83Var2 = (x83) objO;
                ra3Var2 = ra3Var;
                q48.b(ji4Var2, x83Var2, lu4VarD4, ui4VarF2, ra3Var2, 1073741824);
                ra3Var2.p(true);
                ef1Var3 = ef1Var6;
                f5 = f6;
            } else {
                ra3Var2.U();
                ef1Var3 = ef1Var2;
                f5 = f4;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: aj4
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        za9.a(f, i, lu4Var, a01Var, ef1Var3, f5, (ra3) obj, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i4 |= 24576;
        ef1Var2 = ef1Var;
        i5 = i3 & 32;
        if (i5 != 0) {
            if ((196608 & i2) == 0) {
                f4 = f2;
                if (ra3Var2.c(f4)) {
                    i6 = 131072;
                } else {
                    i6 = ShadeBlockUserService.DISABLE_EXPAND;
                }
                i4 |= i6;
            }
            if ((74899 & i4) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var2.R(i4 & 1, z)) {
                if (i7 != 0) {
                    ef1Var4 = null;
                } else {
                    ef1Var4 = ef1Var2;
                }
                if (i5 != 0) {
                    f6 = 0.0f;
                } else {
                    f6 = f4;
                }
                oy4 oy4VarF3 = kw9.f(i, ra3Var2, (i4 >> 3) & 14);
                qz6VarB = wj.b(f3, null, null, ra3Var, i4 & 14, 30);
                long jC3 = a01Var.c(ef1Var4);
                ef1 ef1Var7 = ef1Var4;
                lu4 lu4VarB3 = c2a.b(lu4Var, a01Var, ef1Var7, ra3Var, (i4 >> 6) & 1022, 0);
                ui4 ui4VarF3 = r48.f(jC3, ra3Var);
                sn4 sn4VarD3 = o70.d(ro3.Z, false);
                int iHashCode3 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL3 = ra3Var.l();
                lu4 lu4VarD5 = x29.d(ra3Var, lu4VarB3);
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
                t58.e(m7a.Y, ra3Var, lu4VarD5);
                ji4 ji4Var3 = (ji4) oy4VarF3.getValue();
                lu4 lu4VarD6 = ny9.d(nt6.c, f6);
                zF = ra3Var.f(qz6VarB);
                objO = ra3Var.O();
                if (zF) {
                    objO = new fq0(qz6VarB, 17);
                    ra3Var.k0(objO);
                } else {
                    objO = new fq0(qz6VarB, 17);
                    ra3Var.k0(objO);
                }
                x83 x83Var3 = (x83) objO;
                ra3Var2 = ra3Var;
                q48.b(ji4Var3, x83Var3, lu4VarD6, ui4VarF3, ra3Var2, 1073741824);
                ra3Var2.p(true);
                ef1Var3 = ef1Var7;
                f5 = f6;
            } else {
                ra3Var2.U();
                ef1Var3 = ef1Var2;
                f5 = f4;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: aj4
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        za9.a(f, i, lu4Var, a01Var, ef1Var3, f5, (ra3) obj, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i4 |= 196608;
        f4 = f2;
        if ((74899 & i4) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (ra3Var2.R(i4 & 1, z)) {
            if (i7 != 0) {
                ef1Var4 = null;
            } else {
                ef1Var4 = ef1Var2;
            }
            if (i5 != 0) {
                f6 = 0.0f;
            } else {
                f6 = f4;
            }
            oy4 oy4VarF4 = kw9.f(i, ra3Var2, (i4 >> 3) & 14);
            qz6VarB = wj.b(f3, null, null, ra3Var, i4 & 14, 30);
            long jC4 = a01Var.c(ef1Var4);
            ef1 ef1Var8 = ef1Var4;
            lu4 lu4VarB4 = c2a.b(lu4Var, a01Var, ef1Var8, ra3Var, (i4 >> 6) & 1022, 0);
            ui4 ui4VarF4 = r48.f(jC4, ra3Var);
            sn4 sn4VarD4 = o70.d(ro3.Z, false);
            int iHashCode4 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL4 = ra3Var.l();
            lu4 lu4VarD7 = x29.d(ra3Var, lu4VarB4);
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
            t58.e(m7a.Y, ra3Var, lu4VarD7);
            ji4 ji4Var4 = (ji4) oy4VarF4.getValue();
            lu4 lu4VarD8 = ny9.d(nt6.c, f6);
            zF = ra3Var.f(qz6VarB);
            objO = ra3Var.O();
            if (zF) {
                objO = new fq0(qz6VarB, 17);
                ra3Var.k0(objO);
            } else {
                objO = new fq0(qz6VarB, 17);
                ra3Var.k0(objO);
            }
            x83 x83Var4 = (x83) objO;
            ra3Var2 = ra3Var;
            q48.b(ji4Var4, x83Var4, lu4VarD8, ui4VarF4, ra3Var2, 1073741824);
            ra3Var2.p(true);
            ef1Var3 = ef1Var8;
            f5 = f6;
        } else {
            ra3Var2.U();
            ef1Var3 = ef1Var2;
            f5 = f4;
        }
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: aj4
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    za9.a(f, i, lu4Var, a01Var, ef1Var3, f5, (ra3) obj, hv9.j(i2 | 1), i3);
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.DeviceHub", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(17.0f, 16.0f);
        bj5Var.i(-4.0f, -4.0f);
        bj5Var.n(8.82f);
        bj5Var.e(1.35f, -0.49f, 2.26f, -1.89f, 1.93f, -3.46f);
        bj5Var.e(-0.25f, -1.18f, -1.23f, -2.12f, -2.42f, -2.32f);
        bj5Var.d(10.63f, 2.73f, 9.0f, 4.17f, 9.0f, 6.0f);
        bj5Var.e(0.0f, 1.3f, 0.84f, 2.4f, 2.0f, 2.82f);
        bj5Var.n(12.0f);
        bj5Var.i(-4.0f, 4.0f);
        bj5Var.f(4.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(3.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.g(3.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.o(-2.05f);
        bj5Var.i(4.0f, -4.2f);
        bj5Var.i(4.0f, 4.2f);
        bj5Var.n(20.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.g(3.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.o(-3.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.g(-3.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.PersonPinCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 11.0f);
        bj5VarI.e(1.33f, 0.0f, 4.0f, 0.67f, 4.0f, 2.0f);
        bj5VarI.o(0.16f);
        bj5VarI.e(-0.97f, 1.12f, -2.4f, 1.84f, -4.0f, 1.84f);
        bj5VarI.m(-3.03f, -0.72f, -4.0f, -1.84f);
        bj5VarI.h(8.0f, 13.0f);
        bj5VarI.e(0.0f, -1.33f, 2.67f, -2.0f, 4.0f, -2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 10.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.m(0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.m(2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarI.m(-0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(18.0f, 10.2f);
        bj5VarI.d(18.0f, 6.57f, 15.35f, 4.0f, 12.0f, 4.0f);
        bj5VarI.m(-6.0f, 2.57f, -6.0f, 6.2f);
        bj5VarI.e(0.0f, 2.34f, 1.95f, 5.44f, 6.0f, 9.14f);
        bj5VarI.e(4.05f, -3.7f, 6.0f, -6.8f, 6.0f, -9.14f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 2.0f);
        bj5VarI.e(4.2f, 0.0f, 8.0f, 3.22f, 8.0f, 8.2f);
        bj5VarI.e(0.0f, 3.32f, -2.67f, 7.25f, -8.0f, 11.8f);
        bj5VarI.e(-5.33f, -4.55f, -8.0f, -8.48f, -8.0f, -11.8f);
        bj5VarI.d(4.0f, 5.22f, 7.8f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
