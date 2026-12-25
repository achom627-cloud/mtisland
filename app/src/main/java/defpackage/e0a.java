package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e0a {
    public static final void a(e6 e6Var, final q05 q05Var, ra3 ra3Var, int i) {
        int i2;
        final e6 e6Var2;
        int i3;
        ra3Var.c0(-585194076);
        int i4 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i5 = 0;
        if (ra3Var.R(i4 & 1, (i4 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i3 = i4 & (-15);
                    e6Var2 = (e6) fz8.c(m26.a(e6.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i3 = i4 & (-15);
                e6Var2 = e6Var;
            }
            ra3Var.q();
            final oy4 oy4VarC = a5a.c(e6Var2.l, ra3Var);
            final oy4 oy4VarC2 = a5a.c(e6Var2.o, ra3Var);
            final oy4 oy4VarC3 = a5a.c(e6Var2.p, ra3Var);
            final pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            final long j = ((hn4) ra3Var.j(jn4.a)).a.F;
            boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            boolean zH = ra3Var.h(e6Var2) | ra3Var.g(zBooleanValue);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new b6(e6Var2, zBooleanValue, null, i5);
                ra3Var.k0(objO);
            }
            f79.c((n93) objO, ra3Var, mm7.a);
            boolean zH2 = ra3Var.h(q05Var) | ra3Var.h(e6Var2);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == lo8Var) {
                objO2 = new p3(1, q05Var, e6Var2);
                ra3Var.k0(objO2);
            }
            xq7.c((x83) objO2, ra3Var, 0);
            b4 b4Var = new b4(3);
            boolean zH3 = ra3Var.h(e6Var2);
            Object objO3 = ra3Var.O();
            if (zH3 || objO3 == lo8Var) {
                objO3 = new x5(e6Var2, i5);
                ra3Var.k0(objO3);
            }
            final cl4 cl4VarQ = pz9.q(b4Var, (z83) objO3, ra3Var, 0);
            xl4.b(e6Var2.r, q05Var, ra3Var, i3 & 112);
            if (((n31) oy4VarC2.getValue()).e) {
                ra3Var.a0(269241174);
                boolean zH4 = ra3Var.h(e6Var2);
                Object objO4 = ra3Var.O();
                if (zH4 || objO4 == lo8Var) {
                    objO4 = new t5(e6Var2, 6);
                    ra3Var.k0(objO4);
                }
                x83 x83Var = (x83) objO4;
                boolean zH5 = ra3Var.h(e6Var2);
                Object objO5 = ra3Var.O();
                if (zH5 || objO5 == lo8Var) {
                    objO5 = new t5(e6Var2, 7);
                    ra3Var.k0(objO5);
                }
                n04 n04VarC = lb9.c(x83Var, (x83) objO5);
                boolean zH6 = ra3Var.h(e6Var2);
                Object objO6 = ra3Var.O();
                if (zH6 || objO6 == lo8Var) {
                    objO6 = new t5(e6Var2, 8);
                    ra3Var.k0(objO6);
                }
                s6a.b(n04VarC, (x83) objO6, ra3Var, 0);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-243256386);
                ra3Var.p(false);
            }
            ij1 ij1VarC = i29.c(1686456774, new o93() { // from class: z5
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    s70 s70Var = (s70) obj;
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    s70Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var2.f(s70Var) ? 4 : 2;
                    }
                    int i6 = iIntValue;
                    if (ra3Var2.R(i6 & 1, (i6 & 19) != 18)) {
                        xz2 xz2Var = nt6.c;
                        oy4 oy4Var = oy4VarC2;
                        boolean z = ((n31) oy4Var.getValue()).f;
                        e6 e6Var3 = e6Var2;
                        gf5.e(xz2Var, z, null, i29.c(1473656678, new ud0(7, oy4Var, e6Var3), ra3Var2), i29.c(1079252839, new s5(oy4Var, j, oy4VarC3, e6Var3, cl4VarQ, oy4VarC, pg1Var), ra3Var2), ra3Var2, 27654, 4);
                        cs9.a(s70Var, i29.c(1993547123, new a6(o69.c(ra3Var2), q05Var, 0), ra3Var2), ra3Var2, (i6 & 14) | 48);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var);
            i2 = 6;
            g69.a(ij1VarC, ra3Var, 6);
        } else {
            i2 = 6;
            ra3Var.U();
            e6Var2 = e6Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ud0(i, e6Var2, q05Var, i2);
        }
    }

    public static final void b(lu4 lu4Var, final ks ksVar, final ms msVar, a30 a30Var, int i, int i2, final ij1 ij1Var, ra3 ra3Var, final int i3, final int i4) {
        int i5;
        final lu4 lu4Var2;
        final a30 a30Var2;
        final int i6;
        final int i7;
        ra3Var.c0(-1303174015);
        int i8 = i4 & 1;
        if (i8 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (ra3Var.f(lu4Var) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= ra3Var.f(ksVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= ra3Var.f(msVar) ? 256 : 128;
        }
        int i9 = i4 & 8;
        if (i9 != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= ra3Var.f(a30Var) ? 2048 : 1024;
        }
        int i10 = i5 | 221184;
        if ((i3 & 1572864) == 0) {
            i10 |= ra3Var.h(ij1Var) ? 1048576 : 524288;
        }
        if (ra3Var.R(i10 & 1, (599187 & i10) != 599186)) {
            if (i8 != 0) {
                lu4Var = iu4.b;
            }
            lu4 lu4Var3 = lu4Var;
            a30 a30Var3 = i9 != 0 ? ro3.e0 : a30Var;
            c(lu4Var3, ksVar, msVar, a30Var3, g68.Y, ij1Var, ra3Var, 1572864 | (i10 & 14) | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | ((i10 << 3) & 29360128));
            i6 = Integer.MAX_VALUE;
            i7 = Integer.MAX_VALUE;
            lu4Var2 = lu4Var3;
            a30Var2 = a30Var3;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            a30Var2 = a30Var;
            i6 = i;
            i7 = i2;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: i33
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    e0a.b(lu4Var2, ksVar, msVar, a30Var2, i6, i7, ij1Var, (ra3) obj, hv9.j(i3 | 1), i4);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(lu4 lu4Var, ks ksVar, ms msVar, a30 a30Var, g68 g68Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        Object obj;
        boolean z;
        Object obj2;
        ra3Var.c0(-1956591841);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(ksVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(msVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(a30Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.d(Integer.MAX_VALUE) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.d(Integer.MAX_VALUE) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            obj = g68Var;
            i2 |= ra3Var.f(obj) ? 1048576 : 524288;
        } else {
            obj = g68Var;
        }
        if ((i & 12582912) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (i3 & 4793491) != 4793490)) {
            int i4 = i3 & 3670016;
            boolean z2 = i4 == 1048576;
            Object objO = ra3Var.O();
            Object obj3 = wk1.a;
            if (z2 || objO == obj3) {
                obj.getClass();
                objO = new m33();
                ra3Var.k0(objO);
            }
            m33 m33Var = (m33) objO;
            int i5 = i3 >> 3;
            boolean zF = ((((57344 & i5) ^ 24576) > 16384 && ra3Var.d(Integer.MAX_VALUE)) || (i5 & 24576) == 16384) | ((((i5 & 14) ^ 6) > 4 && ra3Var.f(ksVar)) || (i5 & 6) == 4) | ((((i5 & 112) ^ 48) > 32 && ra3Var.f(msVar)) || (i5 & 48) == 32) | ((((i5 & 896) ^ 384) > 256 && ra3Var.f(a30Var)) || (i5 & 384) == 256) | ((((i5 & 7168) ^ 3072) > 2048 && ra3Var.d(Integer.MAX_VALUE)) || (i5 & 3072) == 2048) | ra3Var.f(m33Var);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == obj3) {
                Object o33Var = new o33(ksVar, msVar, ksVar.b(), new gs1(a30Var), msVar.b(), m33Var);
                ra3Var.k0(o33Var);
                objO2 = o33Var;
            }
            o33 o33Var2 = (o33) objO2;
            boolean z3 = (i4 == 1048576) | ((i3 & 29360128) == 8388608) | ((i3 & 458752) == 131072);
            Object objO3 = ra3Var.O();
            if (z3 || objO3 == obj3) {
                ArrayList arrayList = new ArrayList();
                z = true;
                arrayList.add(new ij1(-1192950673, true, new g60(ij1Var, 8)));
                g68Var.getClass();
                ra3Var.k0(arrayList);
                obj2 = arrayList;
            } else {
                z = true;
                obj2 = objO3;
            }
            ij1 ij1Var2 = new ij1(1271844412, z, new j64(0, (List) obj2));
            boolean zF2 = ra3Var.f(o33Var2);
            Object objO4 = ra3Var.O();
            if (zF2 || objO4 == obj3) {
                objO4 = new qv4(o33Var2);
                ra3Var.k0(objO4);
            }
            sn4 sn4Var = (sn4) objO4;
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4Var);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            j33.r(0, ij1Var2, ra3Var, true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new gj1(lu4Var, ksVar, msVar, a30Var, g68Var, ij1Var, i);
        }
    }

    public static final void d(lu4 lu4Var, final int i, final float f, final float f2, final float f3, final float f4, final float f5, String str, final z83 z83Var, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        int i5;
        String str2;
        final lu4 lu4Var2;
        final String str3;
        Object obj;
        float f6;
        z83 z83Var2;
        float f7;
        ra3Var.c0(329110129);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var.c(f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var.c(f2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ra3Var.c(f3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= ra3Var.c(f4) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        int i7 = i4;
        if ((i2 & 1572864) == 0) {
            i5 = i7 | (ra3Var.c(f5) ? 1048576 : 524288);
        } else {
            i5 = i7;
        }
        int i8 = i3 & 128;
        if (i8 != 0) {
            i5 |= 12582912;
            str2 = str;
        } else {
            str2 = str;
            if ((i2 & 12582912) == 0) {
                i5 |= ra3Var.f(str2) ? 8388608 : 4194304;
            }
        }
        if ((i2 & 100663296) == 0) {
            i5 |= ra3Var.h(z83Var) ? 67108864 : 33554432;
        }
        if (ra3Var.R(i5 & 1, (i5 & 38347923) != 38347922)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4Var3 = i6 != 0 ? iu4Var : lu4Var;
            String str4 = i8 != 0 ? null : str2;
            lu4 lu4VarP = nt6.p(nt6.c(lu4Var3, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarP);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            boolean z2 = !(f == f2);
            lu4 lu4Var4 = lu4Var3;
            int i9 = i5 & 234881024;
            boolean z3 = (i9 == 67108864) | ((i5 & 7168) == 2048);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z3 || objO == lo8Var) {
                objO = new g81(z83Var, f2, 3);
                ra3Var.k0(objO);
            }
            int i10 = i5;
            wf7.a(lu4VarM, i, hi0.q(z2, R.string.edit_screen_btn_reset, (x83) objO, false), null, str4, ra3Var, (i5 & 112) | ((i5 >> 9) & 57344), 8);
            lu4 lu4VarM2 = ze9.m(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f, 8);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarM2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            int i11 = i10 & 896;
            int i12 = i10 & 3670016;
            int i13 = i10 & 57344;
            boolean z4 = (i11 == 256) | (i9 == 67108864) | (i12 == 1048576) | (i13 == 16384);
            Object objO2 = ra3Var.O();
            if (z4 || objO2 == lo8Var) {
                final int i14 = 0;
                obj = new x83() { // from class: mb6
                    @Override // defpackage.x83
                    public final Object c() {
                        int i15 = i14;
                        mm7 mm7Var = mm7.a;
                        float f8 = f3;
                        float f9 = f5;
                        float f10 = f;
                        z83 z83Var3 = z83Var;
                        switch (i15) {
                            case 0:
                                float f11 = f10 - f9;
                                if (f11 >= f8) {
                                    f8 = f11;
                                }
                                z83Var3.n(Float.valueOf(f8));
                                break;
                            default:
                                float f12 = f10 + f9;
                                if (f12 <= f8) {
                                    f8 = f12;
                                }
                                z83Var3.n(Float.valueOf(f8));
                                break;
                        }
                        return mm7Var;
                    }
                };
                f6 = f5;
                z83Var2 = z83Var;
                f7 = f3;
                ra3Var.k0(obj);
            } else {
                f7 = f3;
                z83Var2 = z83Var;
                obj = objO2;
                f6 = f5;
            }
            s79.a(R.drawable.ic_minus, R.string.accessibility_decrease, (x83) obj, ra3Var, 0);
            lu4 lu4VarC = hi0.c(1.0f, ze9.k(iu4Var, 14.0f, 0.0f, 2), true);
            be1 be1Var = new be1(f7, f4);
            int i15 = ln4.i((f4 - f7) / f6) - 1;
            boolean z5 = (i9 == 67108864) | (i12 == 1048576) | (i13 == 16384);
            int i16 = 458752 & i10;
            boolean z6 = z5 | (i16 == 131072);
            Object objO3 = ra3Var.O();
            if (z6 || objO3 == lo8Var) {
                objO3 = new iz4(z83Var2, f6, f7, f4);
                ra3Var.k0(objO3);
            }
            ru6.a(f, (z83) objO3, lu4VarC, false, be1Var, i15, null, null, ra3Var, (i10 >> 6) & 14, 456);
            boolean z7 = (i11 == 256) | (i9 == 67108864) | (i12 == 1048576) | (i16 == 131072);
            Object objO4 = ra3Var.O();
            if (z7 || objO4 == lo8Var) {
                final int i17 = 1;
                x83 x83Var = new x83() { // from class: mb6
                    @Override // defpackage.x83
                    public final Object c() {
                        int i18 = i17;
                        mm7 mm7Var = mm7.a;
                        float f8 = f4;
                        float f9 = f5;
                        float f10 = f;
                        z83 z83Var3 = z83Var;
                        switch (i18) {
                            case 0:
                                float f11 = f10 - f9;
                                if (f11 >= f8) {
                                    f8 = f11;
                                }
                                z83Var3.n(Float.valueOf(f8));
                                break;
                            default:
                                float f12 = f10 + f9;
                                if (f12 <= f8) {
                                    f8 = f12;
                                }
                                z83Var3.n(Float.valueOf(f8));
                                break;
                        }
                        return mm7Var;
                    }
                };
                ra3Var.k0(x83Var);
                objO4 = x83Var;
            }
            s79.a(R.drawable.ic_plus, R.string.accessibility_increase, (x83) objO4, ra3Var, 0);
            ra3Var.p(true);
            ra3Var.p(true);
            str3 = str4;
            lu4Var2 = lu4Var4;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            str3 = str2;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: nb6
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    e0a.d(lu4Var2, i, f, f2, f3, f4, f5, str3, z83Var, (ra3) obj2, hv9.j(i2 | 1), i3);
                    return mm7.a;
                }
            };
        }
    }

    public static final void e(nn4 nn4Var, o33 o33Var, long j, z83 z83Var) {
        if (ty9.e(ty9.d(nn4Var)) != 0.0f) {
            o33Var.getClass();
            nn4Var.e0(nn4Var.X(Integer.MAX_VALUE));
            return;
        }
        ty9.d(nn4Var);
        tl5 tl5VarE = nn4Var.e(j);
        z83Var.n(tl5VarE);
        o33Var.getClass();
        tl5VarE.l0();
        tl5VarE.j0();
    }
}
