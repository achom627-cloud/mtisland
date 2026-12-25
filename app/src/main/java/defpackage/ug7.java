package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ug7 {
    public static final wf5 a = new wf5(8.0f, 4.0f, 8.0f, 4.0f);

    public static final void a(wg7 wg7Var, lu4 lu4Var, final float f, mo6 mo6Var, final long j, long j2, final ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        long j3;
        ra3Var.c0(-343758958);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(wg7Var) : ra3Var.h(wg7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(null) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.c(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.f(mo6Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.e(j) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            j3 = j2;
            i2 |= ra3Var.e(j3) ? 1048576 : 524288;
        } else {
            j3 = j2;
        }
        if ((i & 12582912) == 0) {
            i2 |= ra3Var.c(0.0f) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= ra3Var.c(0.0f) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 536870912 : 268435456;
        }
        if (ra3Var.R(i2 & 1, (306783379 & i2) != 306783378)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            ra3Var.a0(-1719803223);
            ra3Var.p(false);
            int i3 = 12582912 | ((i2 >> 12) & 896);
            int i4 = i2 >> 9;
            l57.a(lu4Var, mo6Var, j3, 0L, 0.0f, 0.0f, null, i29.c(-1573998995, new n93() { // from class: rg7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ra3 ra3Var2 = (ra3) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        lu4 lu4VarH = ze9.h(nt6.m(iu4.b, 40.0f, f, 8), ug7.a);
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL = ra3Var2.l();
                        lu4 lu4VarD = x29.d(ra3Var2, lu4VarH);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(u64.M0);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(m7a.a0, ra3Var2, sn4VarD);
                        t58.e(m7a.Z, ra3Var2, qk5VarL);
                        t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                        t58.d(ra3Var2);
                        t58.e(m7a.Y, ra3Var2, lu4VarD);
                        e39.b(new gx5[]{ao1.a.a(new ef1(j)), nc7.a.a(xu9.g(2, ra3Var2))}, ij1Var, ra3Var2, 8);
                        ra3Var2.p(true);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, i3 | (57344 & i4) | (i4 & 458752), 72);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new hg2(wg7Var, lu4Var, f, mo6Var, j, j2, ij1Var, i);
        }
    }

    public static final void b(final wg7 wg7Var, final String str, lu4 lu4Var, float f, mo6 mo6Var, long j, long j2, final ij1 ij1Var, ra3 ra3Var, final int i) {
        int i2;
        final lu4 lu4Var2;
        final float f2;
        final mo6 mo6Var2;
        final long j3;
        final long j4;
        int i3;
        mo6 mo6Var3;
        float f3;
        long jE;
        long j5;
        lu4 lu4Var3;
        ra3Var.c0(1931523930);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? ra3Var.f(wg7Var) : ra3Var.h(wg7Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(str) ? 32 : 16;
        }
        int i4 = i2 | 28032;
        if ((i & 196608) == 0) {
            i4 = 93568 | i2;
        }
        if ((i & 1572864) == 0) {
            i4 |= 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= 4194304;
        }
        int i5 = 905969664 | i4;
        if (ra3Var.R(i5 & 1, (306783379 & i5) != 306783378)) {
            ra3Var.W();
            int i6 = i & 1;
            iu4 iu4Var = iu4.b;
            if (i6 == 0 || ra3Var.A()) {
                float f4 = qg7.a;
                mo6 mo6VarB = vp6.b(4, ra3Var);
                long jE2 = hg1.e(3, ra3Var);
                i3 = i5 & (-33488897);
                mo6Var3 = mo6VarB;
                f3 = f4;
                jE = hg1.e(5, ra3Var);
                j5 = jE2;
                lu4Var3 = iu4Var;
            } else {
                ra3Var.U();
                i3 = i5 & (-33488897);
                lu4Var3 = lu4Var;
                f3 = f;
                mo6Var3 = mo6Var;
                j5 = j;
                jE = j2;
            }
            ra3Var.q();
            boolean z = (i3 & 112) == 32;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new bq5(str, 9);
                ra3Var.k0(objO);
            }
            lu4 lu4VarC = pk6.b(iu4Var, false, (z83) objO).c(lu4Var3);
            int i7 = i3 & 14;
            int i8 = i3 >> 3;
            long j6 = j5;
            long j7 = jE;
            a(wg7Var, lu4VarC, f3, mo6Var3, j6, j7, ij1Var, ra3Var, (i8 & 234881024) | i7 | (i8 & 896) | (i8 & 7168) | (29360128 & i8) | 805306368);
            j4 = j7;
            j3 = j6;
            f2 = f3;
            mo6Var2 = mo6Var3;
            lu4Var2 = lu4Var3;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            f2 = f;
            mo6Var2 = mo6Var;
            j3 = j;
            j4 = j2;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: sg7
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ug7.b(wg7Var, str, lu4Var2, f2, mo6Var2, j3, j4, ij1Var, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(or5 or5Var, ij1 ij1Var, xg7 xg7Var, lu4 lu4Var, boolean z, n93 n93Var, ra3 ra3Var, int i) {
        int i2;
        ij1 ij1Var2;
        lu4 lu4Var2;
        boolean z2;
        p00 p00Var;
        Object objU;
        boolean z3;
        Object objE;
        Object obj;
        boolean z4;
        Object objU2;
        dw6 dw6VarD;
        z83 z83VarE;
        dw6 dw6VarE;
        ra3Var.c0(-293753984);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(or5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            ij1Var2 = ij1Var;
            i2 |= ra3Var.h(ij1Var2) ? 32 : 16;
        } else {
            ij1Var2 = ij1Var;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(xg7Var) : ra3Var.h(xg7Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            lu4Var2 = lu4Var;
            i2 |= ra3Var.f(lu4Var2) ? 2048 : 1024;
        } else {
            lu4Var2 = lu4Var;
        }
        int i3 = i2 | 14376960;
        if ((100663296 & i) == 0) {
            i3 |= ra3Var.h(n93Var) ? 67108864 : 33554432;
        }
        if (ra3Var.R(i3 & 1, (38347923 & i3) != 38347922)) {
            fi7 fi7VarM = lu9.m(xg7Var.b, "tooltip transition", ra3Var, 48);
            Object objO = ra3Var.O();
            Object obj2 = wk1.a;
            if (objO == obj2) {
                objO = a5a.k(null);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == obj2) {
                new tn6(oy4Var, 6);
                objO2 = new wg7();
                ra3Var.k0(objO2);
            }
            wg7 wg7Var = (wg7) objO2;
            ij1 ij1VarC = i29.c(-23901870, new ds6(10, oy4Var, n93Var), ra3Var);
            Object objO3 = ra3Var.O();
            if (objO3 == obj2) {
                objO3 = a5a.k(null);
                ra3Var.k0(objO3);
            }
            oy4 oy4Var2 = (oy4) objO3;
            Object objO4 = ra3Var.O();
            if (objO4 == obj2) {
                objO4 = a5a.e(new nh4(oy4Var, oy4Var2, 3));
                ra3Var.k0(objO4);
            }
            qz6 qz6Var = (qz6) objO4;
            d03 d03VarD = ox8.d(1, ra3Var);
            d03 d03VarD2 = ox8.d(4, ra3Var);
            boolean zH = fi7VarM.h();
            p00 p00Var2 = fi7VarM.a;
            if (zH) {
                p00Var = p00Var2;
                ra3Var.a0(1666827533);
                ra3Var.p(false);
                objU = p00Var.u();
            } else {
                ra3Var.a0(1666573488);
                boolean zF = ra3Var.f(fi7VarM);
                objU = ra3Var.O();
                if (zF || objU == obj2) {
                    dw6 dw6VarD2 = x4a.d();
                    z83 z83VarE2 = dw6VarD2 != null ? dw6VarD2.e() : null;
                    p00Var = p00Var2;
                    dw6 dw6VarE2 = x4a.e(dw6VarD2);
                    try {
                        Object objU3 = p00Var.u();
                        x4a.g(dw6VarD2, dw6VarE2, z83VarE2);
                        ra3Var.k0(objU3);
                        objU = objU3;
                    } catch (Throwable th) {
                        x4a.g(dw6VarD2, dw6VarE2, z83VarE2);
                        throw th;
                    }
                } else {
                    p00Var = p00Var2;
                }
                ra3Var.p(false);
            }
            boolean zBooleanValue = ((Boolean) objU).booleanValue();
            ra3Var.a0(838300572);
            float f = zBooleanValue ? 1.0f : 0.8f;
            ra3Var.p(false);
            Float fValueOf = Float.valueOf(f);
            boolean zF2 = ra3Var.f(fi7VarM);
            Object objO5 = ra3Var.O();
            if (zF2 || objO5 == obj2) {
                objO5 = a5a.e(new tg7(fi7VarM, 0));
                ra3Var.k0(objO5);
            }
            boolean zBooleanValue2 = ((Boolean) ((qz6) objO5).getValue()).booleanValue();
            ra3Var.a0(838300572);
            float f2 = zBooleanValue2 ? 1.0f : 0.8f;
            ra3Var.p(false);
            Float fValueOf2 = Float.valueOf(f2);
            boolean zF3 = ra3Var.f(fi7VarM);
            Object objO6 = ra3Var.O();
            if (zF3 || objO6 == obj2) {
                z3 = true;
                objE = a5a.e(new tg7(fi7VarM, 1));
                ra3Var.k0(objE);
            } else {
                objE = objO6;
                z3 = true;
            }
            ra3Var.a0(-1664496585);
            ra3Var.p(false);
            oj7 oj7Var = hv9.a;
            boolean z5 = z3;
            di7 di7VarL = lu9.l(fi7VarM, fValueOf, fValueOf2, d03VarD, oj7Var, ra3Var, 196608);
            if (fi7VarM.h()) {
                obj = obj2;
                z4 = false;
                ra3Var.a0(1666827533);
                ra3Var.p(false);
                objU2 = p00Var.u();
            } else {
                ra3Var.a0(1666573488);
                boolean zF4 = ra3Var.f(fi7VarM);
                objU2 = ra3Var.O();
                try {
                    if (zF4) {
                        obj = obj2;
                    } else {
                        obj = obj2;
                        if (objU2 == obj) {
                        }
                        z4 = false;
                        ra3Var.p(false);
                    }
                    Object objU4 = p00Var.u();
                    x4a.g(dw6VarD, dw6VarE, z83VarE);
                    ra3Var.k0(objU4);
                    objU2 = objU4;
                    z4 = false;
                    ra3Var.p(false);
                } catch (Throwable th2) {
                    x4a.g(dw6VarD, dw6VarE, z83VarE);
                    throw th2;
                }
                dw6VarD = x4a.d();
                z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                dw6VarE = x4a.e(dw6VarD);
            }
            boolean zBooleanValue3 = ((Boolean) objU2).booleanValue();
            ra3Var.a0(-1903393104);
            float f3 = zBooleanValue3 ? 1.0f : 0.0f;
            ra3Var.p(z4);
            Float fValueOf3 = Float.valueOf(f3);
            boolean zF5 = ra3Var.f(fi7VarM);
            Object objO7 = ra3Var.O();
            if (zF5 || objO7 == obj) {
                objO7 = a5a.e(new tg7(fi7VarM, 2));
                ra3Var.k0(objO7);
            }
            boolean zBooleanValue4 = ((Boolean) ((qz6) objO7).getValue()).booleanValue();
            ra3Var.a0(-1903393104);
            float f4 = zBooleanValue4 ? 1.0f : 0.0f;
            ra3Var.p(false);
            Float fValueOf4 = Float.valueOf(f4);
            boolean zF6 = ra3Var.f(fi7VarM);
            Object objO8 = ra3Var.O();
            if (zF6 || objO8 == obj) {
                objO8 = a5a.e(new tg7(fi7VarM, 3));
                ra3Var.k0(objO8);
            }
            ra3Var.a0(-111222965);
            ra3Var.p(false);
            j5a.a(or5Var, i29.c(-527401546, new l21(oy4Var2, di7VarL, lu9.l(fi7VarM, fValueOf3, fValueOf4, d03VarD2, oj7Var, ra3Var, 196608), qz6Var, ij1Var2, wg7Var), ra3Var), xg7Var, lu4Var2, ij1VarC, ra3Var, (i3 & 14) | 100663344 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (i3 & 29360128));
            z2 = z5;
        } else {
            ra3Var.U();
            z2 = z;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new k20(or5Var, ij1Var, xg7Var, lu4Var, z2, n93Var, i);
        }
    }
}
