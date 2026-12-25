package defpackage;

import android.os.Build;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ee9 {
    public static final long a(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(x6 x6Var, ra3 ra3Var, int i) {
        int i2;
        int i3;
        oy4 oy4Var;
        boolean z;
        ra3 ra3Var2;
        boolean z2;
        Object obj;
        final x6 x6Var2 = x6Var;
        ra3 ra3Var3 = ra3Var;
        x6Var2.getClass();
        ra3Var3.c0(-1769052890);
        int i4 = 2;
        int i5 = i | (ra3Var3.h(x6Var2) ? 4 : 2);
        final int i6 = 1;
        if (ra3Var3.R(i5 & 1, (i5 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(x6Var2.p, ra3Var3);
            oy4 oy4VarC2 = a5a.c(x6Var2.l, ra3Var3);
            oy4 oy4VarC3 = a5a.c(x6Var2.o, ra3Var3);
            Object[] objArr = new Object[0];
            Object objO = ra3Var3.O();
            Object obj2 = wk1.a;
            Object obj3 = objO;
            if (objO == obj2) {
                Object ba5Var = new ba5(i4);
                ra3Var3.k0(ba5Var);
                obj3 = ba5Var;
            }
            oy4 oy4Var2 = (oy4) iw9.c(objArr, (x83) obj3, ra3Var3, 48);
            int i7 = 13;
            if (((Boolean) oy4Var2.getValue()).booleanValue()) {
                ra3Var3.a0(1689466192);
                k21 k21Var = ((y31) oy4VarC.getValue()).a;
                boolean z3 = ((n31) oy4VarC3.getValue()).b;
                boolean zBooleanValue = ((Boolean) oy4VarC2.getValue()).booleanValue();
                int i8 = i5 & 14;
                boolean z4 = i8 == 4 || ra3Var3.h(x6Var2);
                Object objO2 = ra3Var3.O();
                Object obj4 = objO2;
                if (z4 || objO2 == obj2) {
                    Object r6Var = new r6(x6Var2, 15);
                    ra3Var3.k0(r6Var);
                    obj4 = r6Var;
                }
                n93 n93Var = (n93) obj4;
                boolean z5 = i8 == 4 || ra3Var3.h(x6Var2);
                Object objO3 = ra3Var3.O();
                Object obj5 = objO3;
                if (z5 || objO3 == obj2) {
                    Object obj6 = new z83() { // from class: yd5
                        @Override // defpackage.z83
                        public final Object n(Object obj7) {
                            int i9 = i6;
                            x6 x6Var3 = x6Var2;
                            switch (i9) {
                                case 0:
                                    k21 k21Var2 = (k21) obj7;
                                    k21Var2.getClass();
                                    x6Var3.getClass();
                                    xq7.I(x6Var3, new i10(x6Var3, k21Var2, null, 1 == true ? 1 : 0));
                                    return mm7.a;
                                default:
                                    k21 k21Var3 = (k21) obj7;
                                    k21Var3.getClass();
                                    x6Var3.getClass();
                                    oo5 oo5Var = x6Var3.y;
                                    no5 no5Var = new no5(qz8.l(2L, 5L, 7L, 11L, 14L, 17L, 20L, 23L, 26L, 29L), Build.VERSION.SDK_INT >= 33);
                                    oo5Var.getClass();
                                    for (int i10 = 0; i10 < 5; i10++) {
                                        k21 k21VarB = oo5Var.b(k21Var3, no5Var);
                                        if (!qz8.l(k21VarB.e0, k21VarB.M, k21VarB.N, k21VarB.g0, k21VarB.f0, k21VarB.T0, k21VarB.m0, Long.valueOf(k21VarB.u)).equals(qz8.l(k21Var3.e0, k21Var3.M, k21Var3.N, k21Var3.g0, k21Var3.f0, k21Var3.T0, k21Var3.m0, Long.valueOf(k21Var3.u)))) {
                                            return k21VarB;
                                        }
                                    }
                                    return oo5Var.b(k21Var3, no5Var);
                            }
                        }
                    };
                    ra3Var3.k0(obj6);
                    obj5 = obj6;
                }
                z83 z83Var = (z83) obj5;
                boolean z6 = i8 == 4 || ra3Var3.h(x6Var2);
                Object objO4 = ra3Var3.O();
                Object obj7 = objO4;
                if (z6 || objO4 == obj2) {
                    Object b31Var = new b31(x6Var2, 26);
                    ra3Var3.k0(b31Var);
                    obj7 = b31Var;
                }
                z83 z83Var2 = (z83) obj7;
                boolean z7 = i8 == 4 || ra3Var3.h(x6Var2);
                Object objO5 = ra3Var3.O();
                Object obj8 = objO5;
                if (z7 || objO5 == obj2) {
                    Object w21Var = new w21(x6Var2, i7);
                    ra3Var3.k0(w21Var);
                    obj8 = w21Var;
                }
                x83 x83Var = (x83) obj8;
                boolean z8 = i8 == 4 || ra3Var3.h(x6Var2);
                Object objO6 = ra3Var3.O();
                Object obj9 = objO6;
                if (z8 || objO6 == obj2) {
                    Object b31Var2 = new b31(x6Var2, 27);
                    ra3Var3.k0(b31Var2);
                    obj9 = b31Var2;
                }
                z83 z83Var3 = (z83) obj9;
                boolean zF = ra3Var3.f(oy4Var2);
                Object objO7 = ra3Var3.O();
                if (zF || objO7 == obj2) {
                    Object l84Var = new l84(oy4Var2, 16);
                    ra3Var3.k0(l84Var);
                    obj = l84Var;
                } else {
                    obj = objO7;
                }
                g77 g77Var = k21.h1;
                i3 = 0;
                df9.g(k21Var, z3, zBooleanValue, n93Var, z83Var, z83Var2, x83Var, z83Var3, (x83) obj, ra3Var3, 8);
                ra3Var3.p(false);
            } else {
                i3 = 0;
                ra3Var3.a0(1689969756);
                ra3Var3.p(false);
            }
            Object[] objArr2 = new Object[i3];
            Object objO8 = ra3Var3.O();
            Object obj10 = objO8;
            if (objO8 == obj2) {
                Object ba5Var2 = new ba5(3);
                ra3Var3.k0(ba5Var2);
                obj10 = ba5Var2;
            }
            oy4 oy4Var3 = (oy4) iw9.c(objArr2, (x83) obj10, ra3Var3, 48);
            if (((Boolean) oy4Var3.getValue()).booleanValue()) {
                ra3Var3.a0(1690206844);
                String strC = p6a.c(R.string.player_mini_templates_title, ra3Var3);
                k21 k21Var2 = ((y31) oy4VarC.getValue()).a;
                boolean z9 = ((n31) oy4VarC3.getValue()).b;
                int size = so5.a.size();
                int i9 = i5 & 14;
                int i10 = (i9 == 4 || ra3Var3.h(x6Var2)) ? 1 : i3;
                Object objO9 = ra3Var3.O();
                Object obj11 = objO9;
                if (i10 != 0 || objO9 == obj2) {
                    Object r6Var2 = new r6(x6Var2, 13);
                    ra3Var3.k0(r6Var2);
                    obj11 = r6Var2;
                }
                n93 n93Var2 = (n93) obj11;
                int i11 = (i9 == 4 || ra3Var3.h(x6Var2)) ? 1 : i3;
                Object objO10 = ra3Var3.O();
                Object obj12 = objO10;
                if (i11 != 0 || objO10 == obj2) {
                    Object b31Var3 = new b31(x6Var2, 28);
                    ra3Var3.k0(b31Var3);
                    obj12 = b31Var3;
                }
                z83 z83Var4 = (z83) obj12;
                Object objO11 = ra3Var3.O();
                Object obj13 = objO11;
                if (objO11 == obj2) {
                    Object p75Var = new p75(6);
                    ra3Var3.k0(p75Var);
                    obj13 = p75Var;
                }
                z83 z83Var5 = (z83) obj13;
                boolean zF2 = ra3Var3.f(oy4VarC2);
                Object objO12 = ra3Var3.O();
                Object obj14 = objO12;
                if (zF2 || objO12 == obj2) {
                    Object yqVar = new yq(oy4VarC2, 12);
                    ra3Var3.k0(yqVar);
                    obj14 = yqVar;
                }
                z83 z83Var6 = (z83) obj14;
                boolean z10 = i9 == 4 || ra3Var3.h(x6Var2);
                Object objO13 = ra3Var3.O();
                Object obj15 = objO13;
                if (z10 || objO13 == obj2) {
                    Object w21Var2 = new w21(x6Var2, 16);
                    ra3Var3.k0(w21Var2);
                    obj15 = w21Var2;
                }
                x83 x83Var2 = (x83) obj15;
                boolean z11 = i9 == 4 || ra3Var3.h(x6Var2);
                Object objO14 = ra3Var3.O();
                Object obj16 = objO14;
                if (z11 || objO14 == obj2) {
                    final int i12 = 0;
                    Object obj17 = new z83() { // from class: yd5
                        @Override // defpackage.z83
                        public final Object n(Object obj18) {
                            int i13 = i12;
                            x6 x6Var3 = x6Var2;
                            switch (i13) {
                                case 0:
                                    k21 k21Var3 = (k21) obj18;
                                    k21Var3.getClass();
                                    x6Var3.getClass();
                                    xq7.I(x6Var3, new i10(x6Var3, k21Var3, null, 1 == true ? 1 : 0));
                                    return mm7.a;
                                default:
                                    k21 k21Var4 = (k21) obj18;
                                    k21Var4.getClass();
                                    x6Var3.getClass();
                                    oo5 oo5Var = x6Var3.y;
                                    no5 no5Var = new no5(qz8.l(2L, 5L, 7L, 11L, 14L, 17L, 20L, 23L, 26L, 29L), Build.VERSION.SDK_INT >= 33);
                                    oo5Var.getClass();
                                    for (int i14 = 0; i14 < 5; i14++) {
                                        k21 k21VarB = oo5Var.b(k21Var4, no5Var);
                                        if (!qz8.l(k21VarB.e0, k21VarB.M, k21VarB.N, k21VarB.g0, k21VarB.f0, k21VarB.T0, k21VarB.m0, Long.valueOf(k21VarB.u)).equals(qz8.l(k21Var4.e0, k21Var4.M, k21Var4.N, k21Var4.g0, k21Var4.f0, k21Var4.T0, k21Var4.m0, Long.valueOf(k21Var4.u)))) {
                                            return k21VarB;
                                        }
                                    }
                                    return oo5Var.b(k21Var4, no5Var);
                            }
                        }
                    };
                    ra3Var3.k0(obj17);
                    obj16 = obj17;
                }
                z83 z83Var7 = (z83) obj16;
                boolean zF3 = ra3Var3.f(oy4Var3);
                Object objO15 = ra3Var3.O();
                Object obj18 = objO15;
                if (zF3 || objO15 == obj2) {
                    Object l84Var2 = new l84(oy4Var3, 19);
                    ra3Var3.k0(l84Var2);
                    obj18 = l84Var2;
                }
                g77 g77Var2 = k21.h1;
                oy4Var = oy4VarC2;
                z = true;
                df9.b(strC, k21Var2, z9, size, n93Var2, z83Var4, z83Var5, z83Var6, x83Var2, z83Var7, (x83) obj18, e39.a, ra3Var3, 1572928, 48);
                ra3 ra3Var4 = ra3Var3;
                z2 = false;
                ra3Var4.p(false);
                ra3Var2 = ra3Var4;
            } else {
                boolean z12 = i3;
                oy4Var = oy4VarC2;
                z = true;
                ra3Var3.a0(1691006396);
                ra3Var3.p(z12);
                z2 = z12;
                ra3Var2 = ra3Var3;
            }
            lu4 lu4VarE = x79.e(nt6.c, 22.0f, 0.0f, 0.0f, ra3Var2, 14);
            int i13 = st6.a;
            wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var2) + 98.0f, 7);
            i2 = 14;
            boolean z13 = ((((ra3Var2.f(oy4VarC) ? 1 : 0) | (((i5 & 14) == 4 || ra3Var2.h(x6Var2)) ? z : z2)) | (ra3Var2.f(oy4Var) ? 1 : 0)) == true ? 1 : 0) | (ra3Var2.f(oy4Var2) ? 1 : 0) | (ra3Var2.f(oy4Var3) ? 1 : 0);
            Object objO16 = ra3Var2.O();
            if (z13 || objO16 == obj2) {
                Object i4Var = new i4(oy4Var2, oy4Var3, x6Var2, oy4VarC, oy4Var);
                ra3Var2.k0(i4Var);
                objO16 = i4Var;
            }
            s8a.a(lu4VarE, null, wf5VarD, null, null, null, false, null, (z83) objO16, ra3Var2, 0, 506);
        } else {
            i = i;
            x6Var2 = x6Var2;
            i2 = 14;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new r6(x6Var2, i, i2);
        }
    }

    public static final void c(k21 k21Var, boolean z, lu4 lu4Var, ra3 ra3Var, int i) {
        int i2;
        lu4 lu4Var2;
        k21Var.getClass();
        ra3Var.c0(1837592453);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? ra3Var.f(k21Var) : ra3Var.h(k21Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z) ? 32 : 16;
        }
        int i4 = i2 | 384;
        if (ra3Var.R(i4 & 1, (i4 & 147) != 146)) {
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            boolean zE = ra3Var.e(k21Var.u) | ra3Var.f(pg1Var);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zE || objO == obj) {
                objO = pg1Var.d(Long.valueOf(k21Var.u));
                ra3Var.k0(objO);
            }
            hf1 hf1Var = (hf1) objO;
            zn5 zn5Var = new zn5(hf1Var.c(z), hf1Var.d(z), hf1Var.b(z));
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = new gg1(i3);
                ra3Var.k0(objO2);
            }
            x83 x83Var = (x83) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == obj) {
                objO3 = new gg1(i3);
                ra3Var.k0(objO3);
            }
            x83 x83Var2 = (x83) objO3;
            Object objO4 = ra3Var.O();
            if (objO4 == obj) {
                objO4 = new gg1(i3);
                ra3Var.k0(objO4);
            }
            x83 x83Var3 = (x83) objO4;
            Object objO5 = ra3Var.O();
            if (objO5 == obj) {
                objO5 = new gg1(i3);
                ra3Var.k0(objO5);
            }
            tm5 tm5Var = new tm5(false, x83Var, x83Var2, x83Var3, (x83) objO5, null, null, true, true);
            yp5 yp5Var = new yp5(mz4.U, "", "", true, "Spotify", R.drawable.ic_small_spotify, p6a.c(R.string.add_player_song_name, ra3Var), p6a.c(R.string.add_player_album_name, ra3Var));
            ao5 ao5Var = new ao5();
            Object objO6 = ra3Var.O();
            if (objO6 == obj) {
                objO6 = new gg1(i3);
                ra3Var.k0(objO6);
            }
            iu4 iu4Var = iu4.b;
            e49.b(iu4Var, z, (x83) objO6, false, false, false, i29.c(-142568533, new c7(k21Var, tm5Var, yp5Var, ao5Var, zn5Var, 6), ra3Var), ra3Var, ((i4 >> 6) & 14) | 1600896 | (i4 & 112), 32);
            lu4Var2 = iu4Var;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fl((Object) k21Var, z, lu4Var2, i, 5);
        }
    }

    public static final void d(final int i, final int i2, final int i3, final mo6 mo6Var, final er3 er3Var, final x83 x83Var, final lu4 lu4Var, ra3 ra3Var, final int i4) {
        int i5;
        x83 x83Var2;
        ra3 ra3Var2 = ra3Var;
        x83Var.getClass();
        ra3Var2.c0(-2146945464);
        if ((i4 & 6) == 0) {
            i5 = (ra3Var2.d(i) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= ra3Var2.d(i2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= ra3Var2.d(i3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= ra3Var2.f(mo6Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= ra3Var2.d(er3Var.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= ra3Var2.g(false) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i4) == 0) {
            x83Var2 = x83Var;
            i5 |= ra3Var2.h(x83Var2) ? 1048576 : 524288;
        } else {
            x83Var2 = x83Var;
        }
        if ((12582912 & i4) == 0) {
            i5 |= ra3Var2.f(lu4Var) ? 8388608 : 4194304;
        }
        if (ra3Var2.R(i5 & 1, (4793491 & i5) != 4793490)) {
            lu4 lu4VarF = nt6.f(nt6.c(ln8.e(lu4Var, mo6Var), 1.0f), st6.c, Float.NaN);
            long j = p58.f(ra3Var2).D;
            il3 il3Var = ej9.a;
            lu4 lu4VarB = u58.b(r48.d(lu4VarF, j, il3Var), false, null, null, x83Var2, 15);
            b30 b30Var = ro3.Z;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarB);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(ze9.j(iu4Var, 16.0f, 16.0f), 1.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int i6 = i5;
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarC);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            lu4 lu4VarM = ze9.m(j33.e(ra3Var2, lu4VarD2, xj1Var4, 1.0f, true), 0.0f, 0.0f, 16.0f, 0.0f, 11);
            float f = gn1.a;
            lu4 lu4VarA = s1a.a(lu4VarM, 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 48);
            int iHashCode3 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL3 = ra3Var2.l();
            lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarA);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, hh1VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL3);
            hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD3);
            nc7.b(p6a.c(i, ra3Var2), nt6.p(iu4Var, 3), p58.f(ra3Var2).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var2).k, ra3Var, 48, 0, 131064);
            lu4 lu4VarP = nt6.p(ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 3);
            int i7 = i6 >> 3;
            nc7.b(p6a.c(i2, ra3Var), lu4VarP, p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            ra3Var2.a0(-369078698);
            lu4 lu4VarD4 = r48.d(ln8.e(nt6.i(iu4Var, 48.0f), wd5.b(er3Var, ra3Var2, (i6 >> 12) & 14)), p58.f(ra3Var2).a, il3Var);
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iHashCode4 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL4 = ra3Var2.l();
            lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarD4);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, sn4VarD2);
            t58.e(xj1Var2, ra3Var2, qk5VarL4);
            hi0.r(iHashCode4, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD5);
            uq3.a(no8.e(i3, ra3Var2, (i7 & 112) | 6), null, nt6.q(iu4Var, 3), p58.f(ra3Var2).b, ra3Var2, 432, 0);
            ra3Var2.p(true);
            ra3Var2.p(false);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: xd5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ee9.d(i, i2, i3, mo6Var, er3Var, x83Var, lu4Var, (ra3) obj, hv9.j(i4 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void e(boolean z, x83 x83Var, x83 x83Var2, ra3 ra3Var, int i) {
        x83 x83Var3;
        x83 x83Var4;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(485293982);
        int i2 = i | (ra3Var2.g(z) ? 4 : 2) | (ra3Var2.h(x83Var) ? 32 : 16) | (ra3Var2.h(x83Var2) ? 256 : 128);
        if (ra3Var2.R(i2 & 1, (i2 & 147) != 146)) {
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, hh1VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            wf7.a(ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.player_templates_section, kr2.U, null, null, ra3Var2, 384, 24);
            d(R.string.player_card_templates_title, R.string.player_card_templates_description, R.drawable.ic_mode_1, sq1.V.U, er3.X, x83Var, ze9.m(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f, 8), ra3Var, ((i2 << 15) & 3670016) | 221184);
            ra3Var2 = ra3Var;
            x83Var4 = x83Var2;
            x83Var3 = x83Var;
            d(R.string.player_mini_templates_title, z ? R.string.player_mini_templates_hint : R.string.player_mini_templates_hint_not_pro, R.drawable.ic_mode_0, sq1.X.U, er3.v0, x83Var4, ze9.m(iu4Var, 16.0f, 2.0f, 16.0f, 0.0f, 8), ra3Var2, ((i2 << 12) & 3670016) | 221184);
            ra3Var2.p(true);
        } else {
            x83Var3 = x83Var;
            x83Var4 = x83Var2;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new j8(z, x83Var3, x83Var4, i);
        }
    }
}
