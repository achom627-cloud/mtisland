package defpackage;

import android.content.res.Configuration;
import android.os.Build;
import com.pryshedko.mtisland.R;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bj9 {
    public static final void a(eo2 eo2Var, q05 q05Var, ra3 ra3Var, int i) {
        final eo2 eo2Var2;
        int i2;
        float f;
        float f2;
        ra3Var.c0(-2130302969);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-15);
                    eo2Var2 = (eo2) fz8.c(m26.a(eo2.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                eo2Var2 = eo2Var;
            }
            ra3Var.q();
            xl4.b(eo2Var2.g, q05Var, ra3Var, i2 & 112);
            final oy4 oy4VarC = a5a.c(eo2Var2.i, ra3Var);
            final sd6 sd6Var = (sd6) ra3Var.j(xq7.d);
            final oy4 oy4VarC2 = a5a.c(eo2Var2.j, ra3Var);
            oy4 oy4VarC3 = a5a.c(eo2Var2.h, ra3Var);
            vd6 vd6Var = (vd6) oy4VarC3.getValue();
            final qz6 qz6VarC = wj.c(vd6Var != null ? vd6Var.h : 0, null, ra3Var, 14);
            vd6 vd6Var2 = (vd6) oy4VarC3.getValue();
            final qz6 qz6VarC2 = wj.c(vd6Var2 != null ? vd6Var2.i : 0, null, ra3Var, 14);
            vd6 vd6Var3 = (vd6) oy4VarC3.getValue();
            final qz6 qz6VarC3 = wj.c(vd6Var3 != null ? vd6Var3.f : 0, null, ra3Var, 14);
            vd6 vd6Var4 = (vd6) oy4VarC3.getValue();
            final qz6 qz6VarC4 = wj.c(vd6Var4 != null ? vd6Var4.g : 0, null, ra3Var, 14);
            int i5 = sd6Var.e;
            vd6 vd6Var5 = (vd6) oy4VarC3.getValue();
            final int i6 = i5 - (vd6Var5 != null ? vd6Var5.h : 0);
            int i7 = sd6Var.g;
            float f3 = i7;
            final float f4 = f3 * 2.0f;
            final float f5 = f3 / 5.0f;
            final float f6 = sd6Var.e / 2.5f;
            String str = Build.MANUFACTURER;
            boolean zD = ra3Var.d(i7);
            Object objO = ra3Var.O();
            if (zD || objO == wk1.a) {
                boolean zN = y27.n(str, "LG", true);
                int i8 = sd6Var.g;
                if (zN) {
                    f = i8;
                    f2 = 3.2f;
                } else {
                    f = i8;
                    f2 = 1.8f;
                }
                objO = Float.valueOf(f * f2);
                ra3Var.k0(objO);
            }
            final float fFloatValue = ((Number) objO).floatValue();
            final vd6 vd6Var6 = (vd6) oy4VarC3.getValue();
            g69.a(i29.c(1047209257, new o93() { // from class: un2
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    final sd6 sd6Var2;
                    qz6 qz6Var;
                    int i9;
                    iu4 iu4Var;
                    lo8 lo8Var;
                    lo8 lo8Var2;
                    iu4 iu4Var2;
                    xj1 xj1Var;
                    float f7;
                    lo8 lo8Var3;
                    Object obj4;
                    s70 s70Var = (s70) obj;
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    s70Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var2.f(s70Var) ? 4 : 2;
                    }
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        iu4 iu4Var3 = iu4.b;
                        vd6 vd6Var7 = vd6Var6;
                        sd6 sd6Var3 = sd6Var;
                        qz6 qz6Var2 = oy4VarC2;
                        final eo2 eo2Var3 = eo2Var2;
                        lo8 lo8Var4 = wk1.a;
                        if (vd6Var7 != null) {
                            ra3Var2.a0(1345758011);
                            Object objO2 = ra3Var2.O();
                            if (objO2 == lo8Var4) {
                                objO2 = new sd2(9);
                                ra3Var2.k0(objO2);
                            }
                            lu4 lu4VarB = pk6.b(iu4Var3, false, (z83) objO2);
                            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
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
                            xj1 xj1Var2 = m7a.a0;
                            t58.e(xj1Var2, ra3Var2, hh1VarA);
                            xj1 xj1Var3 = m7a.Z;
                            t58.e(xj1Var3, ra3Var2, qk5VarL);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            xj1 xj1Var4 = m7a.b0;
                            t58.e(xj1Var4, ra3Var2, numValueOf);
                            t58.d(ra3Var2);
                            xj1 xj1Var5 = m7a.Y;
                            t58.e(xj1Var5, ra3Var2, lu4VarD);
                            int i10 = st6.a;
                            lu4 lu4VarE = nt6.e(iu4Var3, 56.0f);
                            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
                            int iHashCode2 = Long.hashCode(ra3Var2.T);
                            qk5 qk5VarL2 = ra3Var2.l();
                            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarE);
                            ra3Var2.e0();
                            if (ra3Var2.S) {
                                ra3Var2.k(e04Var);
                            } else {
                                ra3Var2.n0();
                            }
                            t58.e(xj1Var2, ra3Var2, f96VarA);
                            t58.e(xj1Var3, ra3Var2, qk5VarL2);
                            hi0.r(iHashCode2, ra3Var2, xj1Var4, ra3Var2);
                            t58.e(xj1Var5, ra3Var2, lu4VarD2);
                            if (((Boolean) qz6Var2.getValue()).booleanValue()) {
                                ra3Var2.a0(2110349646);
                                iu4Var2 = iu4Var3;
                                lo8Var2 = lo8Var4;
                                xj1Var = xj1Var3;
                                lu4 lu4VarF = j33.f(ze9.m(iu4Var2, 24.0f, 0.0f, 0.0f, 0.0f, 14));
                                boolean zH = ra3Var2.h(eo2Var3);
                                Object objO3 = ra3Var2.O();
                                if (zH || objO3 == lo8Var2) {
                                    objO3 = new wn2(eo2Var3, 5);
                                    ra3Var2.k0(objO3);
                                }
                                kk8.a(lu4VarF, R.drawable.ic_arrow_back, (x83) objO3, ra3Var2, 0);
                                ra3Var2.p(false);
                            } else {
                                lo8Var2 = lo8Var4;
                                iu4Var2 = iu4Var3;
                                xj1Var = xj1Var3;
                                ra3Var2.a0(996631342);
                                ra3Var2.p(false);
                            }
                            xz2 xz2Var = nt6.c;
                            iu4 iu4Var4 = iu4Var2;
                            lo8 lo8Var5 = lo8Var2;
                            xj1 xj1Var6 = xj1Var;
                            qz6Var = qz6Var2;
                            nc7.b(p6a.c(R.string.profile_settings_size_and_position, ra3Var2), nt6.p(ze9.m(g96.b(xz2Var, 1.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2), p58.f(ra3Var2).q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var2).g, ra3Var2, 1572864, 0, 131000);
                            p6a.c(R.string.accessibility_reset, ra3Var2);
                            do4.e(oy4VarC.getValue() != null, null, null, null, null, i29.c(1764306940, new g8(10, eo2Var3), ra3Var2), ra3Var2, 1572870, 30);
                            ra3 ra3Var3 = ra3Var2;
                            ra3Var3.p(true);
                            if (((Configuration) ra3Var3.j(id.a)).orientation == 1) {
                                ra3Var3.a0(437404706);
                                iu4Var = iu4Var4;
                                nc7.b(p6a.c(R.string.screen_edit_corner_radius_and_camera_example, ra3Var3), nt6.p(ze9.m(nt6.p(nt6.c(iu4Var4, 1.0f), 3), 24.0f, 22.0f, 0.0f, 0.0f, 12), 2), p58.f(ra3Var3).a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var3).h, ra3Var3, 0, 0, 131064);
                                lu4 lu4VarD3 = r48.d(ln8.e(nt6.e(ze9.m(nt6.c(iu4Var, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f, 8), 124.0f), sq1.a0.U), p58.f(ra3Var3).D, ej9.a);
                                f96 f96VarA2 = e96.a(i18.e, ro3.e0, ra3Var3, 6);
                                int iHashCode3 = Long.hashCode(ra3Var3.T);
                                qk5 qk5VarL3 = ra3Var3.l();
                                lu4 lu4VarD4 = x29.d(ra3Var3, lu4VarD3);
                                ra3Var3.e0();
                                if (ra3Var3.S) {
                                    ra3Var3.k(e04Var);
                                } else {
                                    ra3Var3.n0();
                                }
                                t58.e(xj1Var2, ra3Var3, f96VarA2);
                                t58.e(xj1Var6, ra3Var3, qk5VarL3);
                                hi0.r(iHashCode3, ra3Var3, xj1Var4, ra3Var3);
                                t58.e(xj1Var5, ra3Var3, lu4VarD4);
                                dv9.c(j33.f(nt6.q(iu4Var, 3)), vd6Var7, true, false, false, ra3Var3, 448, 24);
                                uq3.a(no8.e(R.drawable.ic_arrow_right, ra3Var3, 6), null, j33.f(nt6.q(iu4Var, 3)), p58.f(ra3Var3).a, ra3Var3, 48, 0);
                                dv9.c(j33.f(nt6.q(iu4Var, 3)), vd6Var7, true, true, false, ra3Var3, 3520, 16);
                                ra3Var3.p(true);
                                f7 = 0.0f;
                                nc7.b(p6a.c(R.string.profile_settings_edit_size_and_position_description, ra3Var3), hi0.d(ro3.i0, nt6.p(nt6.r(ze9.l(iu4Var, 32.0f, 8.0f, 32.0f, 0.0f)), 2)), p58.f(ra3Var3).f, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, p58.g(ra3Var3).o, ra3Var3, 0, 0, 130040);
                                ra3Var3 = ra3Var3;
                                ra3Var3.p(false);
                            } else {
                                iu4Var = iu4Var4;
                                f7 = 0.0f;
                                ra3Var3.a0(440149322);
                                ra3Var3.p(false);
                            }
                            ra3 ra3Var4 = ra3Var3;
                            lu4 lu4VarE2 = x79.e(xz2Var, 14.0f, 0.0f, 0.0f, ra3Var4, 14);
                            sd6Var2 = sd6Var3;
                            wf5 wf5VarD = ze9.d(f7, f7, f7, 98.0f + sd6Var2.j, 7);
                            boolean zH2 = ra3Var4.h(sd6Var2);
                            final qz6 qz6Var3 = qz6VarC;
                            boolean zF = zH2 | ra3Var4.f(qz6Var3);
                            final qz6 qz6Var4 = qz6VarC3;
                            boolean zF2 = zF | ra3Var4.f(qz6Var4);
                            final int i11 = i6;
                            eo2Var3 = eo2Var3;
                            boolean zD2 = zF2 | ra3Var4.d(i11) | ra3Var4.h(eo2Var3);
                            final qz6 qz6Var5 = qz6VarC2;
                            boolean zF3 = zD2 | ra3Var4.f(qz6Var5);
                            final qz6 qz6Var6 = qz6VarC4;
                            boolean zF4 = zF3 | ra3Var4.f(qz6Var6);
                            final float f8 = f4;
                            boolean zC = zF4 | ra3Var4.c(f8);
                            final float f9 = f5;
                            boolean zC2 = zC | ra3Var4.c(f9);
                            final float f10 = f6;
                            boolean zC3 = zC2 | ra3Var4.c(f10);
                            final float f11 = f5;
                            boolean zC4 = zC3 | ra3Var4.c(f11);
                            final float f12 = fFloatValue;
                            boolean zC5 = zC4 | ra3Var4.c(f12);
                            Object objO4 = ra3Var4.O();
                            if (zC5) {
                                lo8Var3 = lo8Var5;
                            } else {
                                lo8Var3 = lo8Var5;
                                if (objO4 != lo8Var3) {
                                    obj4 = objO4;
                                }
                                lo8Var = lo8Var3;
                                s8a.a(lu4VarE2, null, wf5VarD, null, null, null, false, null, (z83) obj4, ra3Var4, 0, 506);
                                ra3Var2 = ra3Var4;
                                i9 = 1;
                                ra3Var2.p(true);
                                ra3Var2.p(false);
                            }
                            obj4 = new z83() { // from class: zn2
                                @Override // defpackage.z83
                                public final Object n(Object obj5) {
                                    j94 j94Var = (j94) obj5;
                                    j94Var.getClass();
                                    sd6 sd6Var4 = sd6Var2;
                                    final qz6 qz6Var7 = qz6Var3;
                                    qz6 qz6Var8 = qz6Var4;
                                    int i12 = i11;
                                    final eo2 eo2Var4 = eo2Var3;
                                    j94.g(j94Var, null, new ij1(777942019, true, new ao2(sd6Var4, qz6Var7, qz6Var8, i12, eo2Var4)), 3);
                                    final qz6 qz6Var9 = qz6Var5;
                                    j94.g(j94Var, null, new ij1(-745485268, true, new tp0(sd6Var4, qz6Var9, qz6Var6, f8, eo2Var4)), 3);
                                    final int i13 = 1;
                                    final float f13 = f9;
                                    final float f14 = f10;
                                    j94.g(j94Var, null, new ij1(-2146376757, true, new o93() { // from class: vn2
                                        @Override // defpackage.o93
                                        public final Object h(Object obj6, Object obj7, Object obj8) {
                                            int i14 = i13;
                                            mm7 mm7Var = mm7.a;
                                            iu4 iu4Var5 = iu4.b;
                                            lo8 lo8Var6 = wk1.a;
                                            eo2 eo2Var5 = eo2Var4;
                                            qz6 qz6Var10 = qz6Var7;
                                            int i15 = 3;
                                            int i16 = 1;
                                            switch (i14) {
                                                case 0:
                                                    ra3 ra3Var5 = (ra3) obj7;
                                                    int iIntValue2 = ((Integer) obj8).intValue();
                                                    ((q74) obj6).getClass();
                                                    if (!ra3Var5.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                        ra3Var5.U();
                                                    } else {
                                                        lu4 lu4VarP = nt6.p(nt6.c(iu4Var5, 1.0f), 3);
                                                        float fIntValue = ((Number) qz6Var10.getValue()).intValue();
                                                        boolean zH3 = ra3Var5.h(eo2Var5);
                                                        Object objO5 = ra3Var5.O();
                                                        if (zH3 || objO5 == lo8Var6) {
                                                            objO5 = new xn2(eo2Var5, i15);
                                                            ra3Var5.k0(objO5);
                                                        }
                                                        z83 z83Var = (z83) objO5;
                                                        boolean zH4 = ra3Var5.h(eo2Var5);
                                                        Object objO6 = ra3Var5.O();
                                                        if (zH4 || objO6 == lo8Var6) {
                                                            objO6 = new wn2(eo2Var5, 4);
                                                            ra3Var5.k0(objO6);
                                                        }
                                                        q4a.b(lu4VarP, R.string.edit_screen_height, R.drawable.ic_collapse_vertical, R.drawable.ic_expand_vertical, fIntValue, f13, f14, R.string.edit_screen_btn_reset, false, z83Var, (x83) objO6, ra3Var5, 100663302, 0);
                                                    }
                                                    break;
                                                default:
                                                    ra3 ra3Var6 = (ra3) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((q74) obj6).getClass();
                                                    if (!ra3Var6.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        ra3Var6.U();
                                                    } else {
                                                        lu4 lu4VarP2 = nt6.p(nt6.c(iu4Var5, 1.0f), 3);
                                                        float fIntValue2 = ((Number) qz6Var10.getValue()).intValue();
                                                        boolean zH5 = ra3Var6.h(eo2Var5);
                                                        Object objO7 = ra3Var6.O();
                                                        if (zH5 || objO7 == lo8Var6) {
                                                            objO7 = new xn2(eo2Var5, i16);
                                                            ra3Var6.k0(objO7);
                                                        }
                                                        z83 z83Var2 = (z83) objO7;
                                                        boolean zH6 = ra3Var6.h(eo2Var5);
                                                        Object objO8 = ra3Var6.O();
                                                        if (zH6 || objO8 == lo8Var6) {
                                                            objO8 = new wn2(eo2Var5, 2);
                                                            ra3Var6.k0(objO8);
                                                        }
                                                        q4a.b(lu4VarP2, R.string.edit_screen_width, R.drawable.ic_collapse_horizontal, R.drawable.ic_expand_horizontal, fIntValue2, f13, f14, R.string.edit_screen_btn_reset, false, z83Var2, (x83) objO8, ra3Var6, 100663302, 0);
                                                    }
                                                    break;
                                            }
                                            return mm7Var;
                                        }
                                    }), 3);
                                    final int i14 = 0;
                                    final float f15 = f11;
                                    final float f16 = f12;
                                    j94.g(j94Var, null, new ij1(747699050, true, new o93() { // from class: vn2
                                        @Override // defpackage.o93
                                        public final Object h(Object obj6, Object obj7, Object obj8) {
                                            int i15 = i14;
                                            mm7 mm7Var = mm7.a;
                                            iu4 iu4Var5 = iu4.b;
                                            lo8 lo8Var6 = wk1.a;
                                            eo2 eo2Var5 = eo2Var4;
                                            qz6 qz6Var10 = qz6Var9;
                                            int i16 = 3;
                                            int i17 = 1;
                                            switch (i15) {
                                                case 0:
                                                    ra3 ra3Var5 = (ra3) obj7;
                                                    int iIntValue2 = ((Integer) obj8).intValue();
                                                    ((q74) obj6).getClass();
                                                    if (!ra3Var5.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                                        ra3Var5.U();
                                                    } else {
                                                        lu4 lu4VarP = nt6.p(nt6.c(iu4Var5, 1.0f), 3);
                                                        float fIntValue = ((Number) qz6Var10.getValue()).intValue();
                                                        boolean zH3 = ra3Var5.h(eo2Var5);
                                                        Object objO5 = ra3Var5.O();
                                                        if (zH3 || objO5 == lo8Var6) {
                                                            objO5 = new xn2(eo2Var5, i16);
                                                            ra3Var5.k0(objO5);
                                                        }
                                                        z83 z83Var = (z83) objO5;
                                                        boolean zH4 = ra3Var5.h(eo2Var5);
                                                        Object objO6 = ra3Var5.O();
                                                        if (zH4 || objO6 == lo8Var6) {
                                                            objO6 = new wn2(eo2Var5, 4);
                                                            ra3Var5.k0(objO6);
                                                        }
                                                        q4a.b(lu4VarP, R.string.edit_screen_height, R.drawable.ic_collapse_vertical, R.drawable.ic_expand_vertical, fIntValue, f15, f16, R.string.edit_screen_btn_reset, false, z83Var, (x83) objO6, ra3Var5, 100663302, 0);
                                                    }
                                                    break;
                                                default:
                                                    ra3 ra3Var6 = (ra3) obj7;
                                                    int iIntValue3 = ((Integer) obj8).intValue();
                                                    ((q74) obj6).getClass();
                                                    if (!ra3Var6.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                                                        ra3Var6.U();
                                                    } else {
                                                        lu4 lu4VarP2 = nt6.p(nt6.c(iu4Var5, 1.0f), 3);
                                                        float fIntValue2 = ((Number) qz6Var10.getValue()).intValue();
                                                        boolean zH5 = ra3Var6.h(eo2Var5);
                                                        Object objO7 = ra3Var6.O();
                                                        if (zH5 || objO7 == lo8Var6) {
                                                            objO7 = new xn2(eo2Var5, i17);
                                                            ra3Var6.k0(objO7);
                                                        }
                                                        z83 z83Var2 = (z83) objO7;
                                                        boolean zH6 = ra3Var6.h(eo2Var5);
                                                        Object objO8 = ra3Var6.O();
                                                        if (zH6 || objO8 == lo8Var6) {
                                                            objO8 = new wn2(eo2Var5, 2);
                                                            ra3Var6.k0(objO8);
                                                        }
                                                        q4a.b(lu4VarP2, R.string.edit_screen_width, R.drawable.ic_collapse_horizontal, R.drawable.ic_expand_horizontal, fIntValue2, f15, f16, R.string.edit_screen_btn_reset, false, z83Var2, (x83) objO8, ra3Var6, 100663302, 0);
                                                    }
                                                    break;
                                            }
                                            return mm7Var;
                                        }
                                    }), 3);
                                    return mm7.a;
                                }
                            };
                            ra3Var4.k0(obj4);
                            lo8Var = lo8Var3;
                            s8a.a(lu4VarE2, null, wf5VarD, null, null, null, false, null, (z83) obj4, ra3Var4, 0, 506);
                            ra3Var2 = ra3Var4;
                            i9 = 1;
                            ra3Var2.p(true);
                            ra3Var2.p(false);
                        } else {
                            sd6Var2 = sd6Var3;
                            qz6Var = qz6Var2;
                            i9 = 1;
                            iu4Var = iu4Var3;
                            lo8Var = lo8Var4;
                            ra3Var2.a0(-1223407815);
                            ra3Var2.p(false);
                        }
                        lu4 lu4VarA = s70Var.a(ze9.i(iu4Var, 20.0f + (((Configuration) ra3Var2.j(id.a)).orientation == i9 ? sd6Var2.j : 0.0f)), ro3.c0);
                        int i12 = ((Boolean) qz6Var.getValue()).booleanValue() ? R.string.settings_done : R.string.global_next;
                        Integer numValueOf2 = Integer.valueOf(((Boolean) qz6Var.getValue()).booleanValue() ? R.drawable.ic_big_check : R.drawable.ic_big_arrow_right);
                        qz6 qz6Var7 = qz6Var;
                        boolean zF5 = ra3Var2.f(qz6Var7) | ra3Var2.h(eo2Var3);
                        Object objO5 = ra3Var2.O();
                        if (zF5 || objO5 == lo8Var) {
                            objO5 = new up0(24, qz6Var7, eo2Var3);
                            ra3Var2.k0(objO5);
                        }
                        z5a.a(lu4VarA, numValueOf2, i12, (x83) objO5, null, ra3Var2, 0, 16);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            eo2Var2 = eo2Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, eo2Var2, q05Var, i4);
        }
    }

    public static void b(String str, boolean z) {
        if (z) {
            return;
        }
        ev2.o(str);
    }

    public static void c(boolean z) {
        if (z) {
            return;
        }
        b66.j();
    }

    public static void d(int i, int i2, int i3, String str) {
        if (i < i2) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too low)");
        }
        if (i <= i3) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i2 + ", " + i3 + "] (too high)");
    }

    public static void e(Object obj, String str) {
        if (obj != null) {
            return;
        }
        b66.d(str);
    }

    public static void f(String str, boolean z) {
        if (z) {
            return;
        }
        ev2.r(str);
    }
}
