package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ze9 {
    public static final void a(v94 v94Var, lu4 lu4Var, long j, ra3 ra3Var, int i) {
        v94Var.getClass();
        ra3Var.c0(-513860370);
        int i2 = 2;
        int i3 = i | (ra3Var.f(v94Var) ? 4 : 2) | (ra3Var.f(lu4Var) ? 32 : 16) | (ra3Var.e(j) ? 256 : 128);
        int i4 = 0;
        int i5 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = Float.valueOf(0.08f);
                ra3Var.k0(objO);
            }
            float fFloatValue = ((Number) objO).floatValue();
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = a5a.e(new fj2(v94Var, i4));
                ra3Var.k0(objO2);
            }
            qz6 qz6VarB = wj.b(((Boolean) ((qz6) objO2).getValue()).booleanValue() ? 1.0f : 0.1f, null, null, ra3Var, 0, 30);
            Object objO3 = ra3Var.O();
            if (objO3 == obj) {
                objO3 = a5a.e(new fj2(v94Var, i5));
                ra3Var.k0(objO3);
            }
            qz6 qz6Var = (qz6) objO3;
            Object objO4 = ra3Var.O();
            if (objO4 == obj) {
                objO4 = a5a.e(new fj2(v94Var, i2));
                ra3Var.k0(objO4);
            }
            qz6 qz6VarB2 = wj.b((1.0f - fFloatValue) * ((Number) qz6Var.getValue()).intValue() * ((Number) ((qz6) objO4).getValue()).floatValue(), null, null, ra3Var, 0, 30);
            lu4 lu4VarN = nt6.n(s1a.a(lu4Var, ((Number) qz6VarB.getValue()).floatValue()), 4.0f);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarN);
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
            lu4 lu4VarB = nt6.b(nt6.n(iu4.b, 4.0f), fFloatValue);
            boolean zF = ra3Var.f(qz6VarB2);
            Object objO5 = ra3Var.O();
            if (zF || objO5 == obj) {
                objO5 = new yq(qz6VarB2, 6);
                ra3Var.k0(objO5);
            }
            o70.a(r48.d(ln8.e(bd9.c(lu4VarB, (z83) objO5), t86.a(100)), ef1.b(0.7f, j), ej9.a), ra3Var, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new qd(v94Var, lu4Var, j, i, 2);
        }
    }

    public static wf5 b(int i, float f) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        return new wf5(f, 0.0f, f, 0.0f);
    }

    public static final wf5 c(float f, float f2, float f3, float f4) {
        return new wf5(f, f2, f3, f4);
    }

    public static wf5 d(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        return new wf5(f, f2, f3, f4);
    }

    public static final void e(final lu4 lu4Var, final int i, final int i2, final int i3, final String str, final String str2, final int i4, final long j, final long j2, ra3 ra3Var, final int i5) {
        int i6;
        final int i7;
        ra3 ra3Var2;
        lu4Var.getClass();
        ra3Var.c0(1636671989);
        if ((i5 & 6) == 0) {
            i6 = (ra3Var.f(lu4Var) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= ra3Var.d(i) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= ra3Var.d(i2) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= ra3Var.d(i3) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= ra3Var.f(str) ? 16384 : 8192;
        }
        if ((196608 & i5) == 0) {
            i6 |= ra3Var.f(str2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i5) == 0) {
            i6 |= ra3Var.d(i4) ? 1048576 : 524288;
        }
        if ((12582912 & i5) == 0) {
            i6 |= ra3Var.e(j) ? 8388608 : 4194304;
        }
        if ((100663296 & i5) == 0) {
            i6 |= ra3Var.e(j2) ? 67108864 : 33554432;
        }
        int i8 = i6;
        if (ra3Var.R(i8 & 1, (38347923 & i8) != 38347922)) {
            boolean z = (3670016 & i8) == 1048576;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = Integer.valueOf(ln4.i(i4 * 1.5f));
                ra3Var.k0(objO);
            }
            int iIntValue = ((Number) objO).intValue();
            i07 i07Var = jn4.a;
            final hd7 hd7VarN = n(((hn4) ra3Var.j(i07Var)).b.j, i2);
            final hd7 hd7VarN2 = n(((hn4) ra3Var.j(i07Var)).b.h, i2);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z2 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z2) {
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
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(nt6.p(iu4Var, 3), 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.i0, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            i7 = i;
            int i9 = i8 >> 12;
            ra3Var2 = ra3Var;
            a89.a(str, nt6.c(nt6.q(iu4Var, 3), 1.0f), i4, i29.c(1608916299, new p93() { // from class: hp5
                @Override // defpackage.p93
                public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
                    String str3 = (String) obj2;
                    ra3 ra3Var3 = (ra3) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    ((lk) obj).getClass();
                    if ((iIntValue2 & 48) == 0) {
                        iIntValue2 |= ra3Var3.f(str3) ? 32 : 16;
                    }
                    if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                        lu4 lu4VarP = nt6.p(iu4.b, 3);
                        if (str3 == null) {
                            str3 = "";
                        }
                        nc7.b(str3, lu4VarP, j, null, 0L, null, null, 0L, new z87(i), 0L, 2, false, i3, 0, hd7VarN, ra3Var3, 48, 384, 109560);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var2, (i9 & 14) | 3120 | (i9 & 896));
            a89.a(str2, iu4Var, iIntValue, i29.c(1528551746, new p93() { // from class: ip5
                @Override // defpackage.p93
                public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
                    String str3 = (String) obj2;
                    ra3 ra3Var3 = (ra3) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    ((lk) obj).getClass();
                    if ((iIntValue2 & 48) == 0) {
                        iIntValue2 |= ra3Var3.f(str3) ? 32 : 16;
                    }
                    if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                        lu4 lu4VarC2 = nt6.c(nt6.p(ze9.m(iu4.b, 0.0f, str3 != null ? 4.0f : 0.0f, 0.0f, 0.0f, 13), 3), 1.0f);
                        if (str3 == null) {
                            str3 = "";
                        }
                        nc7.b(str3, lu4VarC2, j2, null, 0L, n63.a0, null, 0L, new z87(i7), 0L, 2, false, 1, 0, hd7VarN2, ra3Var3, 1572864, 24960, 109496);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            }, ra3Var2), ra3Var2, ((i8 >> 15) & 14) | 3120);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            i7 = i;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final int i10 = i7;
            m16VarT.d = new n93() { // from class: jp5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ze9.e(lu4Var, i10, i2, i3, str, str2, i4, j, j2, (ra3) obj, hv9.j(i5 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final float f(wf5 wf5Var, d64 d64Var) {
        return d64Var == d64.U ? wf5Var.c(d64Var) : wf5Var.b(d64Var);
    }

    public static final float g(wf5 wf5Var, d64 d64Var) {
        return d64Var == d64.U ? wf5Var.b(d64Var) : wf5Var.c(d64Var);
    }

    public static final lu4 h(lu4 lu4Var, wf5 wf5Var) {
        return lu4Var.c(new vf5(wf5Var));
    }

    public static final lu4 i(lu4 lu4Var, float f) {
        return lu4Var.c(new tf5(f, f, f, f));
    }

    public static final lu4 j(lu4 lu4Var, float f, float f2) {
        return lu4Var.c(new tf5(f, f2, f, f2));
    }

    public static lu4 k(lu4 lu4Var, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return j(lu4Var, f, f2);
    }

    public static final lu4 l(lu4 lu4Var, float f, float f2, float f3, float f4) {
        return lu4Var.c(new tf5(f, f2, f3, f4));
    }

    public static lu4 m(lu4 lu4Var, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        return l(lu4Var, f, f2, f3, f4);
    }

    public static final hd7 n(hd7 hd7Var, int i) {
        hd7Var.getClass();
        yh5 yh5Var = hd7Var.b;
        px6 px6Var = hd7Var.a;
        if (i == 0 || !kd7.e(px6Var.b)) {
            return hd7Var;
        }
        float fC = xu9.c(i, -1, 1) * 2.0f;
        long jG = jaa.g(kd7.c(px6Var.b) + fC, 4294967296L);
        boolean zE = kd7.e(yh5Var.c);
        long jG2 = yh5Var.c;
        if (zE) {
            jG2 = jaa.g(kd7.c(jG2) + fC, 4294967296L);
        }
        return hd7.a(hd7Var, 0L, jG, null, null, 0L, jG2, null, null, 0, 16646141);
    }
}
