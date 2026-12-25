package defpackage;

import android.content.res.Configuration;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lj9 {
    public static final x76 a = new x76();

    public static final void a(jo2 jo2Var, q05 q05Var, ra3 ra3Var, int i) {
        final jo2 jo2Var2;
        int i2;
        ra3Var.c0(324334805);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i4 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-15);
                    jo2Var2 = (jo2) fz8.c(m26.a(jo2.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                jo2Var2 = jo2Var;
            }
            ra3Var.q();
            final sd6 sd6Var = (sd6) ra3Var.j(xq7.d);
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            final dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            float fC = dc2Var.C(0.0f);
            float f = sd6Var.k;
            final float f2 = f < fC ? f : fC;
            final float fC2 = dc2Var.C(85.0f);
            final oy4 oy4VarC = a5a.c(jo2Var2.e, ra3Var);
            vd6 vd6Var = (vd6) oy4VarC.getValue();
            final qz6 qz6VarC = wj.c(vd6Var != null ? vd6Var.m : 0, null, ra3Var, 14);
            xl4.b(jo2Var2.d, q05Var, ra3Var, i2 & 112);
            g69.a(i29.c(-1789774857, new o93() { // from class: go2
                /* JADX WARN: Code duplicated, block: B:41:0x0236  */
                /* JADX WARN: Code duplicated, block: B:44:0x027a  */
                /* JADX WARN: Code duplicated, block: B:46:0x0282  */
                /* JADX WARN: Code duplicated, block: B:50:0x0317  */
                /* JADX WARN: Code duplicated, block: B:54:0x032f  */
                /* JADX WARN: Code duplicated, block: B:57:0x0364  */
                /* JADX WARN: Code duplicated, block: B:58:0x0367  */
                /* JADX WARN: Code duplicated, block: B:62:0x03ab  */
                /* JADX WARN: Code duplicated, block: B:65:0x03be  */
                /* JADX WARN: Code duplicated, block: B:68:0x0402  */
                /* JADX WARN: Code duplicated, block: B:69:0x0407  */
                /* JADX WARN: Code duplicated, block: B:74:0x042e  */
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    lo8 lo8Var;
                    boolean zH;
                    Object objO;
                    lo8 lo8Var2;
                    boolean z;
                    boolean zH2;
                    Object objO2;
                    boolean zH3;
                    Object objO3;
                    float f3;
                    boolean zH4;
                    Object objO4;
                    Object objO5;
                    float f4;
                    boolean zH5;
                    Object objO6;
                    s70 s70Var = (s70) obj;
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    s70Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var2.f(s70Var) ? 4 : 2;
                    }
                    final int i5 = 0;
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                        int iHashCode = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL = ra3Var2.l();
                        iu4 iu4Var = iu4.b;
                        lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        boolean z2 = ra3Var2.S;
                        e04 e04Var = u64.M0;
                        if (z2) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        xj1 xj1Var = m7a.a0;
                        t58.e(xj1Var, ra3Var2, hh1VarA);
                        xj1 xj1Var2 = m7a.Z;
                        t58.e(xj1Var2, ra3Var2, qk5VarL);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        xj1 xj1Var3 = m7a.b0;
                        t58.e(xj1Var3, ra3Var2, numValueOf);
                        t58.d(ra3Var2);
                        xj1 xj1Var4 = m7a.Y;
                        t58.e(xj1Var4, ra3Var2, lu4VarD);
                        int i6 = st6.a;
                        lu4 lu4VarE = nt6.e(iu4Var, 56.0f);
                        a30 a30Var = ro3.f0;
                        is isVar = i18.a;
                        f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 48);
                        int iHashCode2 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL2 = ra3Var2.l();
                        lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarE);
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(xj1Var, ra3Var2, f96VarA);
                        t58.e(xj1Var2, ra3Var2, qk5VarL2);
                        hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                        t58.e(xj1Var4, ra3Var2, lu4VarD2);
                        lu4 lu4VarF = j33.f(ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                        final jo2 jo2Var3 = jo2Var2;
                        boolean zH6 = ra3Var2.h(jo2Var3);
                        Object objO7 = ra3Var2.O();
                        lo8 lo8Var3 = wk1.a;
                        if (zH6 || objO7 == lo8Var3) {
                            objO7 = new x83() { // from class: ho2
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i7 = i5;
                                    mm7 mm7Var = mm7.a;
                                    jo2 jo2Var4 = jo2Var3;
                                    switch (i7) {
                                        case 0:
                                            xq7.I(jo2Var4, new r3(jo2Var4, null, 19));
                                            break;
                                        default:
                                            xq7.I(jo2Var4, new r3(jo2Var4, null, 19));
                                            break;
                                    }
                                    return mm7Var;
                                }
                            };
                            ra3Var2.k0(objO7);
                        }
                        kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO7, ra3Var2, 0);
                        lu4 lu4VarP = nt6.p(ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 20.0f, 0.0f, 0.0f, 0.0f, 14), 2);
                        String strC = p6a.c(R.string.edit_screen_title_screen_radius, ra3Var2);
                        i07 i07Var = jn4.a;
                        nc7.b(strC, lu4VarP, ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.g, ra3Var2, 1572864, 0, 131000);
                        ra3Var2.p(true);
                        wf7.a(ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.use_custom_settings, kr2.U, null, null, ra3Var2, 384, 24);
                        vd6 vd6Var2 = (vd6) oy4VarC.getValue();
                        boolean z3 = vd6Var2 != null ? vd6Var2.l : false;
                        lu4 lu4VarD3 = r48.d(ln8.e(nt6.f(nt6.p(nt6.c(ze9.m(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f, 8), 1.0f), 3), 72.0f, Float.NaN), t86.a(100)), ((hn4) ra3Var2.j(i07Var)).a.c, ej9.a);
                        dt7 dt7Var2 = dt7Var;
                        boolean zH7 = ra3Var2.h(dt7Var2);
                        Object objO8 = ra3Var2.O();
                        if (zH7) {
                            lo8Var = lo8Var3;
                        } else {
                            lo8Var = lo8Var3;
                            if (objO8 == lo8Var) {
                            }
                            lu4 lu4VarK = x79.k(lu4VarD3, (x83) objO8);
                            zH = ra3Var2.h(dt7Var2) | ra3Var2.h(jo2Var3) | ra3Var2.g(z3);
                            objO = ra3Var2.O();
                            if (zH || objO == lo8Var) {
                                objO = new lq0(dt7Var2, jo2Var3, z3, 3);
                                ra3Var2.k0(objO);
                            }
                            lu4 lu4VarM = ze9.m(u58.b(lu4VarK, false, null, null, (x83) objO, 15), 32.0f, 0.0f, 20.0f, 0.0f, 10);
                            f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var2, 48);
                            int iHashCode3 = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL3 = ra3Var2.l();
                            lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarM);
                            ra3Var2.e0();
                            if (ra3Var2.S) {
                                ra3Var2.k(e04Var);
                            } else {
                                ra3Var2.n0();
                            }
                            t58.e(xj1Var, ra3Var2, f96VarA2);
                            t58.e(xj1Var2, ra3Var2, qk5VarL3);
                            hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
                            lo8Var2 = lo8Var;
                            z = z3;
                            nc7.b(p6a.c(R.string.use_custom_settings, ra3Var2), nt6.p(j33.e(ra3Var2, lu4VarD4, xj1Var4, 1.0f, true), 2), ((hn4) ra3Var2.j(i07Var)).a.d, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var2, 0, 0, 131064);
                            zH2 = ra3Var2.h(jo2Var3) | ra3Var2.h(dt7Var2);
                            objO2 = ra3Var2.O();
                            if (zH2 || objO2 == lo8Var2) {
                                objO2 = new s61(15, jo2Var3, dt7Var2);
                                ra3Var2.k0(objO2);
                            }
                            z83 z83Var = (z83) objO2;
                            zH3 = ra3Var2.h(dt7Var2);
                            objO3 = ra3Var2.O();
                            if (zH3 || objO3 == lo8Var2) {
                                objO3 = new a51(dt7Var2, 7);
                                ra3Var2.k0(objO3);
                            }
                            et9.a(z, z83Var, x79.k(iu4Var, (x83) objO3), i29.c(1003899778, new io2(0, z), ra3Var2), false, null, ra3Var2, 3072);
                            ra3Var2.p(true);
                            float f5 = gn1.a;
                            if (z) {
                                f3 = 1.0f;
                            } else {
                                f3 = 0.5f;
                            }
                            lu4 lu4VarP2 = nt6.p(nt6.c(s1a.a(iu4Var, ((Number) wj.b(f3, null, null, ra3Var2, 0, 30).getValue()).floatValue()), 1.0f), 3);
                            float fIntValue = ((Number) qz6VarC.getValue()).intValue();
                            zH4 = ra3Var2.h(jo2Var3);
                            objO4 = ra3Var2.O();
                            if (zH4 || objO4 == lo8Var2) {
                                objO4 = new ip1(10, jo2Var3);
                                ra3Var2.k0(objO4);
                            }
                            z83 z83Var2 = (z83) objO4;
                            objO5 = ra3Var2.O();
                            if (objO5 == lo8Var2) {
                                objO5 = new gg1(2);
                                ra3Var2.k0(objO5);
                            }
                            q4a.b(lu4VarP2, R.string.edit_screen_title_screen_radius, R.drawable.ic_minus, R.drawable.ic_plus, fIntValue, f2, fC2, R.string.edit_screen_btn_reset, false, z83Var2, (x83) objO5, ra3Var2, 100663296, 6);
                            ra3Var2.p(true);
                            if (((Configuration) ra3Var2.j(id.a)).orientation == 1) {
                                f4 = sd6Var.j;
                            } else {
                                f4 = 0.0f;
                            }
                            lu4 lu4VarA = s70Var.a(ze9.i(iu4Var, 20.0f + f4), ro3.c0);
                            Integer numValueOf2 = Integer.valueOf(R.drawable.ic_big_check);
                            zH5 = ra3Var2.h(jo2Var3);
                            objO6 = ra3Var2.O();
                            if (zH5 || objO6 == lo8Var2) {
                                final int i7 = 1;
                                objO6 = new x83() { // from class: ho2
                                    @Override // defpackage.x83
                                    public final Object c() {
                                        int i8 = i7;
                                        mm7 mm7Var = mm7.a;
                                        jo2 jo2Var4 = jo2Var3;
                                        switch (i8) {
                                            case 0:
                                                xq7.I(jo2Var4, new r3(jo2Var4, null, 19));
                                                break;
                                            default:
                                                xq7.I(jo2Var4, new r3(jo2Var4, null, 19));
                                                break;
                                        }
                                        return mm7Var;
                                    }
                                };
                                ra3Var2.k0(objO6);
                            }
                            z5a.a(lu4VarA, numValueOf2, R.string.settings_done, (x83) objO6, null, ra3Var2, 0, 16);
                        }
                        objO8 = new a51(dt7Var2, 6);
                        ra3Var2.k0(objO8);
                        lu4 lu4VarK2 = x79.k(lu4VarD3, (x83) objO8);
                        zH = ra3Var2.h(dt7Var2) | ra3Var2.h(jo2Var3) | ra3Var2.g(z3);
                        objO = ra3Var2.O();
                        if (zH) {
                            objO = new lq0(dt7Var2, jo2Var3, z3, 3);
                            ra3Var2.k0(objO);
                        } else {
                            objO = new lq0(dt7Var2, jo2Var3, z3, 3);
                            ra3Var2.k0(objO);
                        }
                        lu4 lu4VarM2 = ze9.m(u58.b(lu4VarK2, false, null, null, (x83) objO, 15), 32.0f, 0.0f, 20.0f, 0.0f, 10);
                        f96 f96VarA3 = e96.a(isVar, a30Var, ra3Var2, 48);
                        int iHashCode4 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL4 = ra3Var2.l();
                        lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarM2);
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(e04Var);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(xj1Var, ra3Var2, f96VarA3);
                        t58.e(xj1Var2, ra3Var2, qk5VarL4);
                        hi0.r(iHashCode4, ra3Var2, xj1Var3, ra3Var2);
                        lo8Var2 = lo8Var;
                        z = z3;
                        nc7.b(p6a.c(R.string.use_custom_settings, ra3Var2), nt6.p(j33.e(ra3Var2, lu4VarD5, xj1Var4, 1.0f, true), 2), ((hn4) ra3Var2.j(i07Var)).a.d, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var2, 0, 0, 131064);
                        zH2 = ra3Var2.h(jo2Var3) | ra3Var2.h(dt7Var2);
                        objO2 = ra3Var2.O();
                        if (zH2) {
                            objO2 = new s61(15, jo2Var3, dt7Var2);
                            ra3Var2.k0(objO2);
                        } else {
                            objO2 = new s61(15, jo2Var3, dt7Var2);
                            ra3Var2.k0(objO2);
                        }
                        z83 z83Var3 = (z83) objO2;
                        zH3 = ra3Var2.h(dt7Var2);
                        objO3 = ra3Var2.O();
                        if (zH3) {
                            objO3 = new a51(dt7Var2, 7);
                            ra3Var2.k0(objO3);
                        } else {
                            objO3 = new a51(dt7Var2, 7);
                            ra3Var2.k0(objO3);
                        }
                        et9.a(z, z83Var3, x79.k(iu4Var, (x83) objO3), i29.c(1003899778, new io2(0, z), ra3Var2), false, null, ra3Var2, 3072);
                        ra3Var2.p(true);
                        float f6 = gn1.a;
                        if (z) {
                            f3 = 1.0f;
                        } else {
                            f3 = 0.5f;
                        }
                        lu4 lu4VarP3 = nt6.p(nt6.c(s1a.a(iu4Var, ((Number) wj.b(f3, null, null, ra3Var2, 0, 30).getValue()).floatValue()), 1.0f), 3);
                        float fIntValue2 = ((Number) qz6VarC.getValue()).intValue();
                        zH4 = ra3Var2.h(jo2Var3);
                        objO4 = ra3Var2.O();
                        if (zH4) {
                            objO4 = new ip1(10, jo2Var3);
                            ra3Var2.k0(objO4);
                        } else {
                            objO4 = new ip1(10, jo2Var3);
                            ra3Var2.k0(objO4);
                        }
                        z83 z83Var4 = (z83) objO4;
                        objO5 = ra3Var2.O();
                        if (objO5 == lo8Var2) {
                            objO5 = new gg1(2);
                            ra3Var2.k0(objO5);
                        }
                        q4a.b(lu4VarP3, R.string.edit_screen_title_screen_radius, R.drawable.ic_minus, R.drawable.ic_plus, fIntValue2, f2, fC2, R.string.edit_screen_btn_reset, false, z83Var4, (x83) objO5, ra3Var2, 100663296, 6);
                        ra3Var2.p(true);
                        if (((Configuration) ra3Var2.j(id.a)).orientation == 1) {
                            f4 = sd6Var.j;
                        } else {
                            f4 = 0.0f;
                        }
                        lu4 lu4VarA2 = s70Var.a(ze9.i(iu4Var, 20.0f + f4), ro3.c0);
                        Integer numValueOf3 = Integer.valueOf(R.drawable.ic_big_check);
                        zH5 = ra3Var2.h(jo2Var3);
                        objO6 = ra3Var2.O();
                        if (zH5) {
                            final int i8 = 1;
                            objO6 = new x83() { // from class: ho2
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i9 = i8;
                                    mm7 mm7Var = mm7.a;
                                    jo2 jo2Var4 = jo2Var3;
                                    switch (i9) {
                                        case 0:
                                            xq7.I(jo2Var4, new r3(jo2Var4, null, 19));
                                            break;
                                        default:
                                            xq7.I(jo2Var4, new r3(jo2Var4, null, 19));
                                            break;
                                    }
                                    return mm7Var;
                                }
                            };
                            ra3Var2.k0(objO6);
                        } else {
                            final int i9 = 1;
                            objO6 = new x83() { // from class: ho2
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i10 = i9;
                                    mm7 mm7Var = mm7.a;
                                    jo2 jo2Var4 = jo2Var3;
                                    switch (i10) {
                                        case 0:
                                            xq7.I(jo2Var4, new r3(jo2Var4, null, 19));
                                            break;
                                        default:
                                            xq7.I(jo2Var4, new r3(jo2Var4, null, 19));
                                            break;
                                    }
                                    return mm7Var;
                                }
                            };
                            ra3Var2.k0(objO6);
                        }
                        z5a.a(lu4VarA2, numValueOf3, R.string.settings_done, (x83) objO6, null, ra3Var2, 0, 16);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            jo2Var2 = jo2Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, jo2Var2, q05Var, i4);
        }
    }

    public static final oy4 b(nx4 nx4Var, ra3 ra3Var) {
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = a5a.k(Boolean.FALSE);
            ra3Var.k0(objO);
        }
        oy4 oy4Var = (oy4) objO;
        Object objO2 = ra3Var.O();
        if (objO2 == lo8Var) {
            objO2 = new g43(nx4Var, oy4Var, null, 1);
            ra3Var.k0(objO2);
        }
        f79.c((n93) objO2, ra3Var, nx4Var);
        return oy4Var;
    }
}
