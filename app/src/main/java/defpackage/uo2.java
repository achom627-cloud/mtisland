package defpackage;

import android.os.Build;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uo2 {
    public static final List a = qz8.l(0, 1, 2);

    public static final void a(xo1 xo1Var, z83 z83Var, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-1441744249);
        int i3 = i | (ra3Var2.d(xo1Var.ordinal()) ? 4 : 2) | (ra3Var2.h(z83Var) ? 32 : 16);
        if (ra3Var2.R(i3 & 1, (i3 & 19) != 18)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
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
            boolean z = xo1Var != xo1.U;
            int i4 = i3 & 112;
            boolean z2 = i4 == 32;
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new wd2(20, z83Var);
                ra3Var2.k0(objO);
            }
            wf7.a(lu4VarM, R.string.group_edit_content, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var2, 0, 24);
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.drawable.ic_content_pref_keep);
                Integer numValueOf2 = Integer.valueOf(R.string.content_pref_keep);
                r67 r67Var = r67.U;
                objO2 = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_content_pref_icon), Integer.valueOf(R.string.content_pref_icon), null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_content_pref_text), Integer.valueOf(R.string.content_pref_text), null, r67Var, null, null, null, 500));
                ra3Var2.k0(objO2);
            }
            List list = (List) objO2;
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i5 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 72.0f);
            int iOrdinal = xo1Var.ordinal();
            ra4 ra4VarC = s7a.c(0, ra3Var2, true);
            boolean z3 = i4 == 32;
            Object objO3 = ra3Var2.O();
            if (z3 || objO3 == lo8Var) {
                objO3 = new u4(23, z83Var);
                ra3Var2.k0(objO3);
            }
            gt9.b(lu4VarE, list, iOrdinal, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
            lu4 lu4VarM2 = ze9.m(nt6.c(iu4Var, 1.0f), 32.0f, 8.0f, 32.0f, 0.0f, 8);
            int iOrdinal2 = xo1Var.ordinal();
            if (iOrdinal2 == 0) {
                i2 = R.string.content_pref_keep_hint;
            } else if (iOrdinal2 == 1) {
                i2 = R.string.content_pref_icon_hint;
            } else {
                if (iOrdinal2 != 2) {
                    ev2.m();
                    return;
                }
                i2 = R.string.content_pref_text_hint;
            }
            String strC = p6a.c(i2, ra3Var);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarM2, ((hn4) ra3Var.j(i07Var)).a.s, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.n, ra3Var, 0, 0, 131064);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, xo1Var, z83Var, 3);
        }
    }

    public static final void b(zo2 zo2Var, q05 q05Var, ra3 ra3Var, int i) {
        final zo2 zo2Var2;
        ra3 ra3Var2;
        zo2 zo2Var3;
        int i2;
        int i3;
        ra3 ra3Var3;
        boolean z;
        ra3 ra3Var4;
        final q05 q05Var2 = q05Var;
        ra3 ra3Var5 = ra3Var;
        ra3Var5.c0(1594790123);
        int i4 = i | 2 | (ra3Var5.h(q05Var2) ? 32 : 16);
        if (ra3Var5.R(i4 & 1, (i4 & 19) != 18)) {
            ra3Var5.W();
            if ((i & 1) == 0 || ra3Var5.A()) {
                ju7 ju7VarA = if4.a(ra3Var5);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    zo2Var3 = (zo2) fz8.c(m26.a(zo2.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var5), iz8.c(ju7VarA), ra3Var5);
                    i2 = i4 & (-15);
                }
            } else {
                ra3Var5.U();
                i2 = i4 & (-15);
                zo2Var3 = zo2Var;
            }
            ra3Var5.q();
            final oy4 oy4VarC = a5a.c(zo2Var3.i, ra3Var5);
            final oy4 oy4VarC2 = a5a.c(zo2Var3.k, ra3Var5);
            final oy4 oy4VarC3 = a5a.c(zo2Var3.m, ra3Var5);
            final oy4 oy4VarC4 = a5a.c(zo2Var3.o, ra3Var5);
            final oy4 oy4VarC5 = a5a.c(zo2Var3.p, ra3Var5);
            oy4 oy4VarC6 = a5a.c(zo2Var3.r, ra3Var5);
            oy4 oy4VarC7 = a5a.c(zo2Var3.e, ra3Var5);
            final pg1 pg1Var = (pg1) ra3Var5.j(xq7.a);
            boolean zBooleanValue = ((Boolean) ra3Var5.j(xq7.g)).booleanValue();
            final dt7 dt7Var = (dt7) ra3Var5.j(xq7.f);
            Set setR0 = (Set) oy4VarC6.getValue();
            if (setR0 == null) {
                List list = (List) oy4VarC5.getValue();
                ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((k21) it.next()).a));
                }
                setR0 = df1.r0(arrayList);
            }
            List list2 = (List) oy4VarC5.getValue();
            if (list2 == null || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                int i5 = 0;
                while (it2.hasNext()) {
                    if (setR0.contains(Long.valueOf(((k21) it2.next()).a)) && (i5 = i5 + 1) < 0) {
                        qz8.p();
                        throw null;
                    }
                }
                i3 = i5;
            } else {
                i3 = 0;
            }
            boolean z2 = ((ru2) oy4VarC.getValue()).a;
            Object objO = ra3Var5.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var5.k0(objO);
            }
            final oy4 oy4Var = (oy4) objO;
            Object objO2 = ra3Var5.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(Boolean.FALSE);
                ra3Var5.k0(objO2);
            }
            final oy4 oy4Var2 = (oy4) objO2;
            xl4.b(zo2Var3.g, q05Var2, ra3Var5, i2 & 112);
            boolean zH = ra3Var5.h(zo2Var3) | ra3Var5.g(zBooleanValue);
            Object objO3 = ra3Var5.O();
            if (zH || objO3 == lo8Var) {
                objO3 = new o5(zo2Var3, zBooleanValue, null, 9);
                ra3Var5.k0(objO3);
            }
            f79.c((n93) objO3, ra3Var5, mm7.a);
            boolean zH2 = ra3Var5.h(q05Var2) | ra3Var5.h(zo2Var3);
            Object objO4 = ra3Var5.O();
            if (zH2 || objO4 == lo8Var) {
                objO4 = new up0(25, q05Var2, zo2Var3);
                ra3Var5.k0(objO4);
            }
            xq7.c((x83) objO4, ra3Var5, 0);
            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                ra3Var5.a0(-709974360);
                List list3 = (List) oy4VarC5.getValue();
                Object objO5 = ra3Var5.O();
                if (objO5 == lo8Var) {
                    objO5 = new rh(oy4Var, 23);
                    ra3Var5.k0(objO5);
                }
                x83 x83Var = (x83) objO5;
                boolean zH3 = ra3Var5.h(zo2Var3);
                Object objO6 = ra3Var5.O();
                if (zH3 || objO6 == lo8Var) {
                    objO6 = new s61(17, zo2Var3, oy4Var);
                    ra3Var5.k0(objO6);
                }
                ra3 ra3Var6 = ra3Var5;
                k2a.e(list3, setR0, x83Var, (z83) objO6, ra3Var6, 384);
                ra3Var6.p(false);
                ra3Var3 = ra3Var6;
            } else {
                ra3 ra3Var7 = ra3Var5;
                ra3Var7.a0(-534187049);
                ra3Var7.p(false);
                ra3Var3 = ra3Var7;
            }
            int i6 = 2;
            if (((Boolean) oy4Var2.getValue()).booleanValue()) {
                ra3Var3.a0(-709966935);
                xo1 xo1Var = (xo1) oy4VarC3.getValue();
                xo1 xo1Var2 = xo1.U;
                boolean z3 = (xo1Var == xo1Var2 && ((xo1) oy4VarC4.getValue()) == xo1Var2) ? false : true;
                Object objO7 = ra3Var3.O();
                if (objO7 == lo8Var) {
                    objO7 = new rh(oy4Var2, 24);
                    ra3Var3.k0(objO7);
                }
                x83 x83Var2 = (x83) objO7;
                boolean zH4 = ra3Var3.h(zo2Var3);
                Object objO8 = ra3Var3.O();
                if (zH4 || objO8 == lo8Var) {
                    objO8 = new xf(i6, zo2Var3);
                    ra3Var3.k0(objO8);
                }
                k2a.c(z3, x83Var2, (p93) objO8, ra3Var3, 48);
                ra3Var3.p(false);
            } else {
                ra3Var3.a0(-533832905);
                ra3Var3.p(false);
            }
            Object[] objArr = new Object[0];
            Object objO9 = ra3Var3.O();
            if (objO9 == lo8Var) {
                objO9 = new tj2(1);
                ra3Var3.k0(objO9);
            }
            final oy4 oy4Var3 = (oy4) iw9.c(objArr, (x83) objO9, ra3Var3, 48);
            if (((Boolean) oy4Var3.getValue()).booleanValue()) {
                ra3Var3.a0(-533397882);
                boolean zF = ra3Var3.f((k21) oy4VarC2.getValue());
                Object objO10 = ra3Var3.O();
                Object obj = objO10;
                if (zF || objO10 == lo8Var) {
                    ArrayList arrayList2 = new ArrayList(2);
                    int i7 = 0;
                    while (i7 < i6) {
                        k21 k21Var = (k21) oy4VarC2.getValue();
                        k21Var.getClass();
                        List list4 = zk2.a;
                        arrayList2.add(hg9.g(k21Var, zk2.c((es4) zk2.a.get(i7), !(Build.VERSION.SDK_INT >= 33))));
                        i7++;
                        i6 = 2;
                    }
                    ra3Var3.k0(arrayList2);
                    obj = arrayList2;
                }
                List list5 = (List) obj;
                String strC = p6a.c(R.string.player_mini_templates_title, ra3Var3);
                k21 k21Var2 = (k21) oy4VarC2.getValue();
                int size = zk2.a.size();
                boolean zH5 = ra3Var3.h(zo2Var3);
                Object objO11 = ra3Var3.O();
                if (zH5 || objO11 == lo8Var) {
                    objO11 = new xj1(14, zo2Var3);
                    ra3Var3.k0(objO11);
                }
                n93 n93Var = (n93) objO11;
                boolean zH6 = ra3Var3.h(zo2Var3);
                Object objO12 = ra3Var3.O();
                if (zH6 || objO12 == lo8Var) {
                    objO12 = new sd2(10, zo2Var3);
                    ra3Var3.k0(objO12);
                }
                z83 z83Var = (z83) objO12;
                Object objO13 = ra3Var3.O();
                if (objO13 == lo8Var) {
                    objO13 = new sd2(11);
                    ra3Var3.k0(objO13);
                }
                z83 z83Var2 = (z83) objO13;
                boolean zF2 = ra3Var3.f(oy4VarC7) | ra3Var3.h(list5);
                Object objO14 = ra3Var3.O();
                if (zF2 || objO14 == lo8Var) {
                    objO14 = new s61(16, list5, oy4VarC7);
                    ra3Var3.k0(objO14);
                }
                z83 z83Var3 = (z83) objO14;
                boolean zH7 = ra3Var3.h(zo2Var3);
                Object objO15 = ra3Var3.O();
                if (zH7 || objO15 == lo8Var) {
                    objO15 = new mo2(zo2Var3, 0);
                    ra3Var3.k0(objO15);
                }
                x83 x83Var3 = (x83) objO15;
                boolean zH8 = ra3Var3.h(zo2Var3);
                Object objO16 = ra3Var3.O();
                if (zH8 || objO16 == lo8Var) {
                    objO16 = new no2(zo2Var3, 3);
                    ra3Var3.k0(objO16);
                }
                z83 z83Var4 = (z83) objO16;
                boolean zF3 = ra3Var3.f(oy4Var3);
                Object objO17 = ra3Var3.O();
                if (zF3 || objO17 == lo8Var) {
                    objO17 = new rh(oy4Var3, 22);
                    ra3Var3.k0(objO17);
                }
                ij1 ij1VarC = i29.c(1905945040, new so2(pg1Var, 0), ra3Var3);
                g77 g77Var = k21.h1;
                z = z2;
                ra3 ra3Var8 = ra3Var3;
                df9.b(strC, k21Var2, z, size, n93Var, z83Var, z83Var2, z83Var3, x83Var3, z83Var4, (x83) objO17, ij1VarC, ra3Var8, 1572928, 48);
                ra3Var8.p(false);
                ra3Var4 = ra3Var8;
            } else {
                z = z2;
                ra3 ra3Var9 = ra3Var3;
                ra3Var9.a0(-531966953);
                ra3Var9.p(false);
                ra3Var4 = ra3Var9;
            }
            zo2Var2 = zo2Var3;
            final boolean z4 = z;
            final int i8 = i3;
            q05Var2 = q05Var;
            g69.b(i29.c(-766548573, new o93() { // from class: to2
                @Override // defpackage.o93
                public final Object h(Object obj2, Object obj3, Object obj4) {
                    ra3 ra3Var10 = (ra3) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((ih1) obj2).getClass();
                    if (ra3Var10.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        xz2 xz2Var = nt6.c;
                        final boolean z5 = z4;
                        q05 q05Var3 = q05Var2;
                        final zo2 zo2Var4 = zo2Var2;
                        ij1 ij1VarC2 = i29.c(627747843, new j8(z5, q05Var3, zo2Var4, 3), ra3Var10);
                        final oy4 oy4Var4 = oy4VarC;
                        final qz6 qz6Var = oy4VarC3;
                        final qz6 qz6Var2 = oy4VarC4;
                        final qz6 qz6Var3 = oy4VarC2;
                        final pg1 pg1Var2 = pg1Var;
                        final int i9 = i8;
                        final dt7 dt7Var2 = dt7Var;
                        final oy4 oy4Var5 = oy4Var3;
                        final oy4 oy4Var6 = oy4VarC5;
                        final oy4 oy4Var7 = oy4Var;
                        final oy4 oy4Var8 = oy4Var2;
                        gf5.e(xz2Var, false, null, ij1VarC2, i29.c(155750434, new n93() { // from class: ko2
                            @Override // defpackage.n93
                            public final Object k(Object obj5, Object obj6) {
                                ra3 ra3Var11 = (ra3) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                if (ra3Var11.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    xz2 xz2Var2 = nt6.c;
                                    float f = gn1.a;
                                    boolean z6 = z5;
                                    zo2 zo2Var5 = zo2Var4;
                                    ij1 ij1VarC3 = i29.c(-1128793131, new lo2(z6, zo2Var5), ra3Var11);
                                    oy4 oy4Var9 = oy4Var4;
                                    pg1 pg1Var3 = pg1Var2;
                                    qz6 qz6Var4 = qz6Var3;
                                    oy4 oy4Var10 = oy4Var9;
                                    ij1 ij1VarC4 = i29.c(-600552682, new g6(z6, zo2Var5, oy4Var10, pg1Var3, qz6Var4, 3), ra3Var11);
                                    boolean zF4 = ra3Var11.f(oy4Var10);
                                    qz6 qz6Var5 = qz6Var;
                                    boolean zF5 = zF4 | ra3Var11.f(qz6Var5);
                                    qz6 qz6Var6 = qz6Var2;
                                    boolean zF6 = zF5 | ra3Var11.f(qz6Var6) | ra3Var11.h(zo2Var5) | ra3Var11.f(qz6Var4) | ra3Var11.g(z6) | ra3Var11.h(pg1Var3);
                                    Object objO18 = ra3Var11.O();
                                    lo8 lo8Var2 = wk1.a;
                                    if (zF6 || objO18 == lo8Var2) {
                                        o60 o60Var = new o60(oy4Var10, zo2Var5, z6, pg1Var3, qz6Var5, qz6Var6, qz6Var4);
                                        oy4Var10 = oy4Var10;
                                        ra3Var11.k0(o60Var);
                                        objO18 = o60Var;
                                    }
                                    z83 z83Var5 = (z83) objO18;
                                    Object objO19 = ra3Var11.O();
                                    if (objO19 == lo8Var2) {
                                        objO19 = new tj2(2);
                                        ra3Var11.k0(objO19);
                                    }
                                    gf5.a(xz2Var2, ij1VarC3, ij1VarC4, z83Var5, true, (x83) objO19, i29.c(1699651633, new on5(i9, dt7Var2, oy4Var5, oy4Var6, oy4Var7, oy4Var8, 2), ra3Var11), 0.0f, i29.c(-1726077284, new yn2(2, zo2Var5, oy4Var10), ra3Var11), null, ra3Var11, 819662214, 0, 1280);
                                } else {
                                    ra3Var11.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var10), ra3Var10, 27654, 6);
                    } else {
                        ra3Var10.U();
                    }
                    return mm7.a;
                }
            }, ra3Var4), ra3Var4, 6);
            ra3Var2 = ra3Var4;
        } else {
            ra3Var5.U();
            zo2Var2 = zo2Var;
            ra3Var2 = ra3Var5;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, zo2Var2, q05Var2, 4);
        }
    }

    public static final long c(k21 k21Var, pg1 pg1Var, boolean z, boolean z2) {
        ch5 ch5Var;
        if (z && z2) {
            ch5Var = new ch5(Long.valueOf(k21Var.z0), Boolean.valueOf(k21Var.A0));
        } else if (z) {
            ch5Var = new ch5(Long.valueOf(k21Var.x0), Boolean.valueOf(k21Var.y0));
        } else {
            ch5Var = z2 ? new ch5(Long.valueOf(k21Var.D0), Boolean.valueOf(k21Var.E0)) : new ch5(Long.valueOf(k21Var.B0), Boolean.valueOf(k21Var.C0));
        }
        long jLongValue = ((Number) ch5Var.U).longValue();
        Boolean bool = (Boolean) ch5Var.V;
        bool.getClass();
        return hw4.b(pg1Var.c(bool, Long.valueOf(jLongValue)).b);
    }
}
