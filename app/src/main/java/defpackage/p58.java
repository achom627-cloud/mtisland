package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p58 {
    public static kt3 a;

    public static final void a(final w7 w7Var, ra3 ra3Var, int i) {
        w7 w7Var2;
        w7Var.getClass();
        ra3Var.c0(856881124);
        int i2 = i | (ra3Var.h(w7Var) ? 4 : 2);
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            final oy4 oy4VarC = a5a.c(w7Var.p, ra3Var);
            final oy4 oy4VarC2 = a5a.c(w7Var.l, ra3Var);
            final pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            oy4 oy4VarC3 = a5a.c(w7Var.o, ra3Var);
            final boolean zB = wt6.b(((y31) oy4VarC.getValue()).a);
            boolean z = zB || ((y31) oy4VarC.getValue()).a.e1 == uu6.V;
            xz2 xz2Var = nt6.c;
            float f = gn1.a;
            ij1 ij1VarC = i29.c(-639456898, new g6(w7Var, pg1Var, z, oy4VarC3, oy4VarC, 2), ra3Var);
            boolean zF = ra3Var.f(oy4VarC) | ra3Var.g(z) | ((i2 & 14) == 4 || ra3Var.h(w7Var)) | ra3Var.g(zB) | ra3Var.f(oy4VarC2) | ra3Var.h(pg1Var);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                final boolean z2 = z;
                Object obj = new z83() { // from class: o31
                    @Override // defpackage.z83
                    public final Object n(Object obj2) {
                        j94 j94Var = (j94) obj2;
                        j94Var.getClass();
                        boolean z3 = z2;
                        final w7 w7Var3 = w7Var;
                        final oy4 oy4Var = oy4VarC;
                        final int i3 = 1;
                        j94.g(j94Var, null, new ij1(1910716072, true, new kr0(z3, w7Var3, oy4Var, 1)), 3);
                        boolean z4 = !zB;
                        boolean z5 = false;
                        z5 = false;
                        final int i4 = z5 ? 1 : 0;
                        ij1 ij1Var = new ij1(-819116796, true, new n93() { // from class: r31
                            @Override // defpackage.n93
                            public final Object k(Object obj3, Object obj4) {
                                int i5 = i4;
                                mm7 mm7Var = mm7.a;
                                lo8 lo8Var = wk1.a;
                                oy4 oy4Var2 = oy4Var;
                                w7 w7Var4 = w7Var3;
                                ra3 ra3Var2 = (ra3) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                switch (i5) {
                                    case 0:
                                        if (!ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                                            ra3Var2.U();
                                        } else {
                                            uu6 uu6Var = ((y31) oy4Var2.getValue()).a.e1;
                                            boolean zH = ra3Var2.h(w7Var4);
                                            Object objO2 = ra3Var2.O();
                                            if (zH || objO2 == lo8Var) {
                                                objO2 = new r7(w7Var4, 12);
                                                ra3Var2.k0(objO2);
                                            }
                                            p58.b(uu6Var, (z83) objO2, ra3Var2, 0);
                                        }
                                        break;
                                    default:
                                        if (!ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                                            ra3Var2.U();
                                        } else {
                                            Object objO3 = ra3Var2.O();
                                            if (objO3 == lo8Var) {
                                                objO3 = ro3.i();
                                                ra3Var2.k0(objO3);
                                            }
                                            eh6 eh6Var = (eh6) objO3;
                                            int iOrdinal = ((y31) oy4Var2.getValue()).a.f.ordinal();
                                            boolean zH2 = ra3Var2.h(w7Var4);
                                            Object objO4 = ra3Var2.O();
                                            if (zH2 || objO4 == lo8Var) {
                                                objO4 = new r7(w7Var4, 13);
                                                ra3Var2.k0(objO4);
                                            }
                                            g58.b(eh6Var, iOrdinal, (z83) objO4, ra3Var2, 8);
                                        }
                                        break;
                                }
                                return mm7Var;
                            }
                        });
                        iu4 iu4Var = iu4.b;
                        q6a.c(j94Var, z4, iu4Var, ij1Var);
                        final int i5 = 0;
                        final pg1 pg1Var2 = pg1Var;
                        final qz6 qz6Var = oy4VarC2;
                        j94.g(j94Var, null, new ij1(448827601, true, new o93() { // from class: s31
                            @Override // defpackage.o93
                            public final Object h(Object obj3, Object obj4, Object obj5) {
                                int i6 = i5;
                                mm7 mm7Var = mm7.a;
                                lo8 lo8Var = wk1.a;
                                oy4 oy4Var2 = oy4Var;
                                qz6 qz6Var2 = qz6Var;
                                w7 w7Var4 = w7Var3;
                                switch (i6) {
                                    case 0:
                                        ra3 ra3Var2 = (ra3) obj4;
                                        int iIntValue = ((Integer) obj5).intValue();
                                        ((q74) obj3).getClass();
                                        if (!ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            ra3Var2.U();
                                        } else {
                                            boolean zBooleanValue = ((Boolean) qz6Var2.getValue()).booleanValue();
                                            g77 g77Var = k21.h1;
                                            long j = v90.a().k;
                                            long j2 = ((y31) oy4Var2.getValue()).a.k;
                                            boolean z6 = ((y31) oy4Var2.getValue()).a.l;
                                            boolean zH = ra3Var2.h(w7Var4);
                                            Object objO2 = ra3Var2.O();
                                            if (zH || objO2 == lo8Var) {
                                                objO2 = new k7(w7Var4, 13);
                                                ra3Var2.k0(objO2);
                                            }
                                            x83 x83Var = (x83) objO2;
                                            boolean zH2 = ra3Var2.h(w7Var4);
                                            Object objO3 = ra3Var2.O();
                                            if (zH2 || objO3 == lo8Var) {
                                                objO3 = new p7(w7Var4, 6);
                                                ra3Var2.k0(objO3);
                                            }
                                            n93 n93Var = (n93) objO3;
                                            boolean zH3 = ra3Var2.h(w7Var4);
                                            Object objO4 = ra3Var2.O();
                                            if (zH3 || objO4 == lo8Var) {
                                                objO4 = new r7(w7Var4, 14);
                                                ra3Var2.k0(objO4);
                                            }
                                            z83 z83Var = (z83) objO4;
                                            boolean zH4 = ra3Var2.h(w7Var4);
                                            Object objO5 = ra3Var2.O();
                                            if (zH4 || objO5 == lo8Var) {
                                                objO5 = new r7(w7Var4, 15);
                                                ra3Var2.k0(objO5);
                                            }
                                            i1a.a(iu4.b, zBooleanValue, j, j2, z6, pg1Var2, R.string.add_slider_slider_colors, x83Var, n93Var, z83Var, (z83) objO5, ra3Var2, 6);
                                        }
                                        break;
                                    default:
                                        ra3 ra3Var3 = (ra3) obj4;
                                        int iIntValue2 = ((Integer) obj5).intValue();
                                        ((q74) obj3).getClass();
                                        if (!ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                            ra3Var3.U();
                                        } else {
                                            boolean zBooleanValue2 = ((Boolean) qz6Var2.getValue()).booleanValue();
                                            g77 g77Var2 = k21.h1;
                                            long j3 = v90.a().j;
                                            long j4 = ((y31) oy4Var2.getValue()).a.j;
                                            Object objO6 = ra3Var3.O();
                                            if (objO6 == lo8Var) {
                                                objO6 = new gg1(2);
                                                ra3Var3.k0(objO6);
                                            }
                                            x83 x83Var2 = (x83) objO6;
                                            boolean zH5 = ra3Var3.h(w7Var4);
                                            Object objO7 = ra3Var3.O();
                                            int i7 = 5;
                                            if (zH5 || objO7 == lo8Var) {
                                                objO7 = new p7(w7Var4, i7);
                                                ra3Var3.k0(objO7);
                                            }
                                            n93 n93Var2 = (n93) objO7;
                                            Object objO8 = ra3Var3.O();
                                            if (objO8 == lo8Var) {
                                                objO8 = new ib4(5);
                                                ra3Var3.k0(objO8);
                                            }
                                            g1a.b(zBooleanValue2, j3, j4, pg1Var2, R.string.add_slider_slider_track_color, x83Var2, n93Var2, (z83) objO8, ra3Var3, 817913862);
                                        }
                                        break;
                                }
                                return mm7Var;
                            }
                        }), 3);
                        final int i6 = 1;
                        j94.g(j94Var, null, new ij1(-930957712, true, new o93() { // from class: s31
                            @Override // defpackage.o93
                            public final Object h(Object obj3, Object obj4, Object obj5) {
                                int i7 = i6;
                                mm7 mm7Var = mm7.a;
                                lo8 lo8Var = wk1.a;
                                oy4 oy4Var2 = oy4Var;
                                qz6 qz6Var2 = qz6Var;
                                w7 w7Var4 = w7Var3;
                                switch (i7) {
                                    case 0:
                                        ra3 ra3Var2 = (ra3) obj4;
                                        int iIntValue = ((Integer) obj5).intValue();
                                        ((q74) obj3).getClass();
                                        if (!ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                                            ra3Var2.U();
                                        } else {
                                            boolean zBooleanValue = ((Boolean) qz6Var2.getValue()).booleanValue();
                                            g77 g77Var = k21.h1;
                                            long j = v90.a().k;
                                            long j2 = ((y31) oy4Var2.getValue()).a.k;
                                            boolean z6 = ((y31) oy4Var2.getValue()).a.l;
                                            boolean zH = ra3Var2.h(w7Var4);
                                            Object objO2 = ra3Var2.O();
                                            if (zH || objO2 == lo8Var) {
                                                objO2 = new k7(w7Var4, 13);
                                                ra3Var2.k0(objO2);
                                            }
                                            x83 x83Var = (x83) objO2;
                                            boolean zH2 = ra3Var2.h(w7Var4);
                                            Object objO3 = ra3Var2.O();
                                            if (zH2 || objO3 == lo8Var) {
                                                objO3 = new p7(w7Var4, 6);
                                                ra3Var2.k0(objO3);
                                            }
                                            n93 n93Var = (n93) objO3;
                                            boolean zH3 = ra3Var2.h(w7Var4);
                                            Object objO4 = ra3Var2.O();
                                            if (zH3 || objO4 == lo8Var) {
                                                objO4 = new r7(w7Var4, 14);
                                                ra3Var2.k0(objO4);
                                            }
                                            z83 z83Var = (z83) objO4;
                                            boolean zH4 = ra3Var2.h(w7Var4);
                                            Object objO5 = ra3Var2.O();
                                            if (zH4 || objO5 == lo8Var) {
                                                objO5 = new r7(w7Var4, 15);
                                                ra3Var2.k0(objO5);
                                            }
                                            i1a.a(iu4.b, zBooleanValue, j, j2, z6, pg1Var2, R.string.add_slider_slider_colors, x83Var, n93Var, z83Var, (z83) objO5, ra3Var2, 6);
                                        }
                                        break;
                                    default:
                                        ra3 ra3Var3 = (ra3) obj4;
                                        int iIntValue2 = ((Integer) obj5).intValue();
                                        ((q74) obj3).getClass();
                                        if (!ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                            ra3Var3.U();
                                        } else {
                                            boolean zBooleanValue2 = ((Boolean) qz6Var2.getValue()).booleanValue();
                                            g77 g77Var2 = k21.h1;
                                            long j3 = v90.a().j;
                                            long j4 = ((y31) oy4Var2.getValue()).a.j;
                                            Object objO6 = ra3Var3.O();
                                            if (objO6 == lo8Var) {
                                                objO6 = new gg1(2);
                                                ra3Var3.k0(objO6);
                                            }
                                            x83 x83Var2 = (x83) objO6;
                                            boolean zH5 = ra3Var3.h(w7Var4);
                                            Object objO7 = ra3Var3.O();
                                            int i8 = 5;
                                            if (zH5 || objO7 == lo8Var) {
                                                objO7 = new p7(w7Var4, i8);
                                                ra3Var3.k0(objO7);
                                            }
                                            n93 n93Var2 = (n93) objO7;
                                            Object objO8 = ra3Var3.O();
                                            if (objO8 == lo8Var) {
                                                objO8 = new ib4(5);
                                                ra3Var3.k0(objO8);
                                            }
                                            g1a.b(zBooleanValue2, j3, j4, pg1Var2, R.string.add_slider_slider_track_color, x83Var2, n93Var2, (z83) objO8, ra3Var3, 817913862);
                                        }
                                        break;
                                }
                                return mm7Var;
                            }
                        }), 3);
                        q6a.c(j94Var, !z3, iu4Var, new ij1(1304459309, true, new n93() { // from class: r31
                            @Override // defpackage.n93
                            public final Object k(Object obj3, Object obj4) {
                                int i7 = i3;
                                mm7 mm7Var = mm7.a;
                                lo8 lo8Var = wk1.a;
                                oy4 oy4Var2 = oy4Var;
                                w7 w7Var4 = w7Var3;
                                ra3 ra3Var2 = (ra3) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                switch (i7) {
                                    case 0:
                                        if (!ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                                            ra3Var2.U();
                                        } else {
                                            uu6 uu6Var = ((y31) oy4Var2.getValue()).a.e1;
                                            boolean zH = ra3Var2.h(w7Var4);
                                            Object objO2 = ra3Var2.O();
                                            if (zH || objO2 == lo8Var) {
                                                objO2 = new r7(w7Var4, 12);
                                                ra3Var2.k0(objO2);
                                            }
                                            p58.b(uu6Var, (z83) objO2, ra3Var2, 0);
                                        }
                                        break;
                                    default:
                                        if (!ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                                            ra3Var2.U();
                                        } else {
                                            Object objO3 = ra3Var2.O();
                                            if (objO3 == lo8Var) {
                                                objO3 = ro3.i();
                                                ra3Var2.k0(objO3);
                                            }
                                            eh6 eh6Var = (eh6) objO3;
                                            int iOrdinal = ((y31) oy4Var2.getValue()).a.f.ordinal();
                                            boolean zH2 = ra3Var2.h(w7Var4);
                                            Object objO4 = ra3Var2.O();
                                            if (zH2 || objO4 == lo8Var) {
                                                objO4 = new r7(w7Var4, 13);
                                                ra3Var2.k0(objO4);
                                            }
                                            g58.b(eh6Var, iOrdinal, (z83) objO4, ra3Var2, 8);
                                        }
                                        break;
                                }
                                return mm7Var;
                            }
                        }));
                        if (((y31) oy4Var.getValue()).a.f != cv6.U && !z3) {
                            z5 = true;
                        }
                        q6a.c(j94Var, z5, x79.f(iu4Var, 22.0f, 0.0f, 0.0f, 14), new ij1(-75326004, true, new m7(pg1Var2, w7Var3, qz6Var, oy4Var)));
                        return mm7.a;
                    }
                };
                w7Var2 = w7Var;
                ra3Var.k0(obj);
                objO = obj;
            } else {
                w7Var2 = w7Var;
            }
            gf5.c(xz2Var, no8.a, ij1VarC, (z83) objO, false, null, null, null, ra3Var, 3462, 480);
        } else {
            w7Var2 = w7Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new p7(w7Var2, i, 8);
        }
    }

    public static final void b(uu6 uu6Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        uu6Var.getClass();
        z83Var.getClass();
        ra3Var2.c0(207722597);
        int i2 = (ra3Var2.d(uu6Var.ordinal()) ? 4 : 2) | i | (ra3Var2.h(z83Var) ? 32 : 16);
        if (ra3Var2.R(i2 & 1, (i2 & 19) != 18)) {
            g77 g77Var = k21.h1;
            uu6 uu6Var2 = v90.a().e1;
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.drawable.ic_slider_orientation_horizontal);
                Integer numValueOf2 = Integer.valueOf(R.string.slider_orientation_horizontal);
                r67 r67Var = r67.U;
                objO = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_slider_orientation_vertical), Integer.valueOf(R.string.slider_orientation_vertical), null, r67Var, null, null, null, 500));
                ra3Var2.k0(objO);
            }
            List list = (List) objO;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarC);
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
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            boolean z = uu6Var != uu6Var2;
            int i3 = i2 & 112;
            boolean zD = (i3 == 32) | ra3Var2.d(uu6Var2.ordinal());
            Object objO2 = ra3Var2.O();
            if (zD || objO2 == lo8Var) {
                objO2 = new up0(6, z83Var, uu6Var2);
                ra3Var2.k0(objO2);
            }
            wf7.a(lu4VarM, R.string.slider_orientation_title, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO2, false), null, null, ra3Var2, 0, 24);
            lu4 lu4VarC2 = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i4 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC2, 56.0f);
            int iOrdinal = uu6Var.ordinal();
            ra4 ra4VarC = s7a.c(1, ra3Var2, false);
            boolean z2 = i3 == 32;
            Object objO3 = ra3Var2.O();
            if (z2 || objO3 == lo8Var) {
                objO3 = new u4(11, z83Var);
                ra3Var2.k0(objO3);
            }
            gt9.b(lu4VarE, list, iOrdinal, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, uu6Var, z83Var, 9);
        }
    }

    public static final void c(dv6 dv6Var, z83 z83Var, ra3 ra3Var, int i) {
        p67 p67Var;
        dv6Var.getClass();
        z83Var.getClass();
        ra3Var.c0(317474895);
        int i2 = (ra3Var.d(dv6Var.ordinal()) ? 4 : 2) | i | (ra3Var.h(z83Var) ? 32 : 16);
        int i3 = 10;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) ra3Var.j(id.b);
            g77 g77Var = k21.h1;
            dv6 dv6Var2 = v90.a().e;
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                pd4 pd4VarG = qz8.g();
                pd4VarG.add(dv6.U);
                pd4VarG.add(dv6.V);
                if (k6a.c0.s(context)) {
                    pd4VarG.add(dv6.W);
                }
                objO = qz8.f(pd4VarG);
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            boolean zF = ra3Var.f(list);
            Object objO2 = ra3Var.O();
            Object obj2 = objO2;
            if (zF || objO2 == obj) {
                ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int iOrdinal = ((dv6) it.next()).ordinal();
                    r67 r67Var = r67.U;
                    if (iOrdinal == 0) {
                        p67Var = new p67(Integer.valueOf(R.drawable.ic_volume_outline), Integer.valueOf(R.string.card_type_slider_volume), null, r67Var, null, null, null, 500);
                    } else if (iOrdinal == 1) {
                        p67Var = new p67(Integer.valueOf(R.drawable.ic_brightness_low), Integer.valueOf(R.string.card_type_slider_brightness), null, r67Var, null, null, null, 500);
                    } else {
                        if (iOrdinal != 2) {
                            ev2.m();
                            return;
                        }
                        p67Var = new p67(Integer.valueOf(R.drawable.ic_flashlight_on), Integer.valueOf(R.string.card_type_slider_flashlight), null, r67Var, null, null, null, 500);
                    }
                    arrayList.add(p67Var);
                }
                ra3Var.k0(arrayList);
                obj2 = arrayList;
            }
            List list2 = (List) obj2;
            int iIndexOf = list.indexOf(dv6Var);
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            boolean z = dv6Var != dv6Var2;
            int i4 = i2 & 112;
            boolean zD = ra3Var.d(dv6Var2.ordinal()) | (i4 == 32);
            Object objO3 = ra3Var.O();
            if (zD || objO3 == obj) {
                objO3 = new up0(8, z83Var, dv6Var2);
                ra3Var.k0(objO3);
            }
            x83 x83Var = (x83) objO3;
            boolean zH = ra3Var.h(list) | (i4 == 32);
            Object objO4 = ra3Var.O();
            if (zH || objO4 == obj) {
                objO4 = new or0(z83Var, list, 1);
                ra3Var.k0(objO4);
            }
            e(R.string.add_slider_slider_type, list2, iIndexOf, z, x83Var, (z83) objO4, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, dv6Var, z83Var, i3);
        }
    }

    public static final void d(ev6 ev6Var, boolean z, boolean z2, final z83 z83Var, ra3 ra3Var, final int i, final int i2) {
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        final ev6 ev6Var2;
        final boolean z5;
        final boolean z6;
        ev6Var.getClass();
        z83Var.getClass();
        ra3Var.c0(479674695);
        int i5 = i | (ra3Var.d(ev6Var.ordinal()) ? 4 : 2);
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 = i5 | 48;
            z3 = z;
        } else {
            z3 = z;
            i3 = i5 | (ra3Var.g(z3) ? 32 : 16);
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i4 = i3 | 384;
            z4 = z2;
        } else {
            z4 = z2;
            i4 = i3 | (ra3Var.g(z4) ? 256 : 128);
        }
        int i8 = i4 | (ra3Var.h(z83Var) ? 2048 : 1024);
        if (ra3Var.R(i8 & 1, (i8 & 1171) != 1170)) {
            if (i6 != 0) {
                z3 = false;
            }
            boolean z7 = i7 != 0 ? false : z4;
            g77 g77Var = k21.h1;
            ev6 ev6Var3 = v90.a().h;
            boolean z8 = ((i8 & 112) == 32) | ((i8 & 896) == 256);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z8 || objO == lo8Var) {
                pd4 pd4VarG = qz8.g();
                Integer numValueOf = Integer.valueOf(z7 ? R.drawable.ic_slider_type_samsung_vertical : R.drawable.ic_slider_type_samsung);
                Integer numValueOf2 = Integer.valueOf(R.string.slider_style_bold);
                r67 r67Var = r67.U;
                pd4VarG.add(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500));
                pd4VarG.add(new p67(Integer.valueOf(z7 ? R.drawable.ic_slider_type_15_vertical : R.drawable.ic_slider_type_15), Integer.valueOf(R.string.slider_style_line), null, r67Var, null, null, null, 500));
                pd4VarG.add(new p67(Integer.valueOf(z7 ? R.drawable.ic_slider_type_16_vertical : R.drawable.ic_slider_type_16), Integer.valueOf(R.string.slider_style_split), null, r67Var, null, null, null, 500));
                pd4VarG.add(new p67(Integer.valueOf(z7 ? R.drawable.ic_slider_type_label_vertical : R.drawable.ic_slider_type_label), Integer.valueOf(R.string.slider_style_percent), null, r67Var, null, null, null, 500));
                if (z3) {
                    pd4VarG.add(new p67(Integer.valueOf(R.drawable.ic_slider_type_beam), Integer.valueOf(R.string.slider_style_beam), null, r67Var, null, null, null, 500));
                }
                objO = qz8.f(pd4VarG);
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            int iOrdinal = ev6Var.ordinal();
            int i9 = qz8.i(list);
            if (iOrdinal > i9) {
                iOrdinal = i9;
            }
            boolean z9 = z7;
            ev6Var2 = ev6Var;
            boolean z10 = ev6Var2 != ev6Var3;
            int i10 = i8 & 7168;
            boolean zD = (i10 == 2048) | ra3Var.d(ev6Var3.ordinal());
            Object objO2 = ra3Var.O();
            if (zD || objO2 == lo8Var) {
                objO2 = new up0(7, z83Var, ev6Var3);
                ra3Var.k0(objO2);
            }
            x83 x83Var = (x83) objO2;
            boolean z11 = i10 == 2048;
            Object objO3 = ra3Var.O();
            if (z11 || objO3 == lo8Var) {
                objO3 = new u4(12, z83Var);
                ra3Var.k0(objO3);
            }
            e(R.string.add_slider_slider_style, list, iOrdinal, z10, x83Var, (z83) objO3, ra3Var, 0);
            z5 = z3;
            z6 = z9;
        } else {
            ev6Var2 = ev6Var;
            ra3Var.U();
            z5 = z3;
            z6 = z4;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(z5, z6, z83Var, i, i2) { // from class: p31
                public final /* synthetic */ boolean V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ z83 X;
                public final /* synthetic */ int Y;

                {
                    this.Y = i2;
                }

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(1);
                    p58.d(this.U, this.V, this.W, this.X, (ra3) obj, iJ, this.Y);
                    return mm7.a;
                }
            };
        }
    }

    public static final void e(int i, List list, int i2, boolean z, x83 x83Var, z83 z83Var, ra3 ra3Var, int i3) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(1670040362);
        int i4 = i3 | (ra3Var2.d(i) ? 4 : 2) | (ra3Var2.f(list) ? 32 : 16) | (ra3Var2.d(i2) ? 256 : 128) | (ra3Var2.g(z) ? 2048 : 1024) | (ra3Var2.h(x83Var) ? 16384 : 8192) | (ra3Var2.h(z83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        if (ra3Var2.R(i4 & 1, (74899 & i4) != 74898)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarC);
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
            wf7.a(ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), i, hi0.q(z, R.string.edit_screen_btn_reset, x83Var, false), null, null, ra3Var2, (i4 << 3) & 112, 24);
            lu4 lu4VarC2 = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i5 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC2, 72.0f);
            ra4 ra4VarC = s7a.c(0, ra3Var2, true);
            boolean z2 = (458752 & i4) == 131072;
            Object objO = ra3Var2.O();
            if (z2 || objO == wk1.a) {
                objO = new u4(13, z83Var);
                ra3Var2.k0(objO);
            }
            gt9.b(lu4VarE, list, i2, ra4VarC, false, false, false, (z83) objO, ra3Var, i4 & 1008, 112);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new q31(i, list, i2, z, x83Var, z83Var, i3, 0);
        }
    }

    public static fg1 f(ra3 ra3Var) {
        return ((hn4) ra3Var.j(jn4.a)).a;
    }

    public static ck7 g(ra3 ra3Var) {
        return ((hn4) ra3Var.j(jn4.a)).b;
    }

    public static final kt3 h() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.UpdateDisabled", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(20.49f, 20.49f, 3.51f, 3.51f);
        bj5VarK.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarK.i(0.0f, 0.0f);
        bj5VarK.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarK.i(2.31f, 2.31f);
        bj5VarK.d(3.57f, 8.56f, 3.05f, 10.09f, 3.0f, 11.74f);
        bj5VarK.d(2.86f, 16.83f, 6.94f, 21.0f, 12.0f, 21.0f);
        bj5VarK.e(1.76f, 0.0f, 3.39f, -0.52f, 4.78f, -1.39f);
        bj5VarK.i(2.29f, 2.29f);
        bj5VarK.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarK.i(0.0f, 0.0f);
        bj5VarK.d(20.88f, 21.51f, 20.88f, 20.88f, 20.49f, 20.49f);
        bj5VarK.c();
        bj5VarK.j(10.72f, 18.89f);
        bj5VarK.e(-2.78f, -0.49f, -5.04f, -2.71f, -5.58f, -5.47f);
        bj5VarK.e(-0.34f, -1.72f, -0.03f, -3.36f, 0.72f, -4.73f);
        bj5VarK.i(9.46f, 9.46f);
        bj5VarK.d(13.98f, 18.87f, 12.4f, 19.18f, 10.72f, 18.89f);
        kq5.u(bj5VarK, 13.0f, 8.0f, 2.17f);
        bj5VarK.i(-2.0f, -2.0f);
        bj5VarK.n(8.0f);
        bj5VarK.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.l(13.0f, 7.45f, 13.0f, 8.0f);
        bj5VarK.c();
        bj5VarK.j(20.72f, 14.23f);
        bj5VarK.e(-0.23f, 0.92f, -0.61f, 1.77f, -1.1f, 2.55f);
        bj5VarK.i(-1.47f, -1.47f);
        bj5VarK.e(0.27f, -0.5f, 0.49f, -1.03f, 0.63f, -1.59f);
        bj5VarK.d(18.89f, 13.3f, 19.29f, 13.0f, 19.73f, 13.0f);
        bj5VarK.g(0.0f);
        bj5VarK.d(20.38f, 13.0f, 20.88f, 13.61f, 20.72f, 14.23f);
        bj5VarK.c();
        bj5VarK.j(7.24f, 4.41f);
        bj5VarK.e(1.46f, -0.93f, 3.18f, -1.45f, 5.0f, -1.41f);
        bj5VarK.e(2.65f, 0.07f, 5.0f, 1.28f, 6.6f, 3.16f);
        bj5VarK.i(1.31f, -1.31f);
        bj5VarK.d(20.46f, 4.54f, 21.0f, 4.76f, 21.0f, 5.21f);
        bj5VarK.n(9.5f);
        bj5VarK.e(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        bj5VarK.g(-4.29f);
        bj5VarK.e(-0.45f, 0.0f, -0.67f, -0.54f, -0.35f, -0.85f);
        bj5VarK.i(1.55f, -1.55f);
        bj5VarK.d(16.12f, 6.02f, 14.18f, 5.0f, 12.0f, 5.0f);
        bj5VarK.e(-1.2f, 0.0f, -2.33f, 0.31f, -3.32f, 0.85f);
        bj5VarK.h(7.24f, 4.41f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final char[] i(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = str.charAt(i);
        }
        return cArr;
    }
}
