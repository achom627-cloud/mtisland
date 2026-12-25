package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1a {
    public static kt3 a;

    public static final void a(b8 b8Var, q05 q05Var, ra3 ra3Var, int i) {
        b8 b8Var2;
        int i2;
        ra3Var.c0(2047716241);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i4 = 0;
        int i5 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    b8Var2 = (b8) fz8.c(m26.a(b8.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i3 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                b8Var2 = b8Var;
            }
            ra3Var.q();
            r67 r67Var = r67.V;
            cs9.d(qz8.l(new tl2(new p67(null, null, null, r67Var, null, null, 72, 439), i29.c(1842586581, new a8(b8Var2, i4), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 73, 439), i29.c(83226710, new a8(b8Var2, i5), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 74, 311), i29.c(-1676133161, new a8(b8Var2, 2), ra3Var))), b8Var2, q05Var, ra3Var, 72 | ((i2 << 3) & 896));
        } else {
            ra3Var.U();
            b8Var2 = b8Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ud0(i, b8Var2, q05Var, 15);
        }
    }

    public static final void b(final boolean z, final long j, final long j2, final pg1 pg1Var, final int i, final x83 x83Var, final n93 n93Var, final z83 z83Var, ra3 ra3Var, final int i2) {
        int i3;
        ra3 ra3Var2;
        oy4 oy4Var;
        List list;
        int i4;
        v94 v94Var;
        int i5;
        boolean z2;
        List list2;
        List list3;
        List list4;
        boolean z3;
        int i6;
        boolean z4;
        v94 v94Var2;
        int i7;
        ra3Var.c0(1910690485);
        if ((i2 & 384) == 0) {
            i3 = (ra3Var.e(j) ? 256 : 128) | i2;
        } else {
            i3 = i2;
        }
        int i8 = i3 | (ra3Var.e(j2) ? 2048 : 1024) | (ra3Var.f(pg1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.d(i) ? 1048576 : 524288) | (ra3Var.h(n93Var) ? 67108864 : 33554432);
        if (ra3Var.R(i8 & 1, (34153603 & i8) != 34153602)) {
            ra3Var.W();
            if ((i2 & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            final dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            final Context context = (Context) ra3Var.j(id.b);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = f79.j(ra3Var);
                ra3Var.k0(objO);
            }
            final gr1 gr1Var = (gr1) objO;
            final long jB = jh5.b(ra3Var);
            int iW = ((dc2) ra3Var.j(ol1.h)).W(-16.0f);
            List list5 = pg1Var.e;
            List list6 = pg1Var.f;
            final q05 q05Var = (q05) ra3Var.j(af4.a);
            final boolean zBooleanValue = ((Boolean) ra3Var.j(dj6.b)).booleanValue();
            boolean z5 = j2 < 1000000;
            boolean zF = ra3Var.f(list6);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == lo8Var) {
                ArrayList arrayList = new ArrayList(ye1.r(list6, 10));
                Iterator it = list6.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((gf1) it.next()).a));
                }
                objO2 = df1.r0(arrayList);
                ra3Var.k0(objO2);
            }
            Set set = (Set) objO2;
            Object[] objArr = new Object[0];
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = new ba5(24);
                ra3Var.k0(objO3);
            }
            oy4 oy4Var2 = (oy4) iw9.c(objArr, (x83) objO3, ra3Var, 48);
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = a5a.k(set);
                ra3Var.k0(objO4);
            }
            oy4 oy4Var3 = (oy4) objO4;
            int i9 = 234881024 & i8;
            boolean zH = ra3Var.h(set) | ra3Var.f(oy4Var2) | (i9 == 67108864);
            Object objO5 = ra3Var.O();
            if (zH || objO5 == lo8Var) {
                oy4Var = oy4Var2;
                q5 q5Var = new q5(set, oy4Var3, oy4Var, n93Var, null, 8);
                ra3Var.k0(q5Var);
                objO5 = q5Var;
            } else {
                oy4Var = oy4Var2;
            }
            f79.c((n93) objO5, ra3Var, set);
            if (z5) {
                list = list5;
                Iterator it2 = list.iterator();
                int i10 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i4 = -1;
                        break;
                    }
                    Iterator it3 = it2;
                    i4 = i10;
                    if (((gf1) it2.next()).a == j2) {
                        break;
                    }
                    i10 = i4 + 1;
                    it2 = it3;
                }
            } else {
                int size = list5.size();
                Iterator it4 = list6.iterator();
                int i11 = 0;
                while (true) {
                    if (!it4.hasNext()) {
                        list = list5;
                        i11 = -1;
                        break;
                    } else {
                        list = list5;
                        if (((gf1) it4.next()).a == j2) {
                            break;
                        }
                        i11++;
                        list5 = list;
                    }
                }
                i4 = size + i11;
            }
            Object objO6 = ra3Var.O();
            if (objO6 == lo8Var) {
                Iterator it5 = list.iterator();
                int i12 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i7 = -1;
                        break;
                    }
                    Iterator it6 = it5;
                    int i13 = i12;
                    if (((gf1) it5.next()).a == j) {
                        i7 = i13;
                        break;
                    } else {
                        i12 = i13 + 1;
                        it5 = it6;
                    }
                }
                objO6 = Integer.valueOf(i7);
                ra3Var.k0(objO6);
            }
            int iIntValue = ((Number) objO6).intValue();
            Object objO7 = ra3Var.O();
            if (objO7 == lo8Var) {
                objO7 = f79.j(ra3Var);
                ra3Var.k0(objO7);
            }
            gr1 gr1Var2 = (gr1) objO7;
            v94 v94VarA = y94.a(i4 < 0 ? 0 : i4, iW, 0, ra3Var);
            ch5 ch5VarH = dj6.h(i, ((i8 >> 18) & 14) | 48, 0, ra3Var);
            final uj6 uj6Var = (uj6) ch5VarH.U;
            z83 z83Var2 = (z83) ch5VarH.V;
            List list7 = list;
            boolean zF2 = ra3Var.f(list7) | ra3Var.f(list6);
            Object objO8 = ra3Var.O();
            final int i14 = i4;
            if (zF2 || objO8 == lo8Var) {
                ArrayList arrayList2 = new ArrayList(ye1.r(list7, 10));
                Iterator it7 = list7.iterator();
                int i15 = 0;
                while (true) {
                    Iterator it8 = it7;
                    if (!it7.hasNext()) {
                        v94Var = v94VarA;
                        i5 = iW;
                        z2 = z5;
                        list2 = list7;
                        ArrayList arrayList3 = new ArrayList(ye1.r(list6, 10));
                        Iterator it9 = list6.iterator();
                        int i16 = 0;
                        while (it9.hasNext()) {
                            Object next = it9.next();
                            int i17 = i16 + 1;
                            if (i16 < 0) {
                                qz8.q();
                                throw null;
                            }
                            gf1 gf1Var = (gf1) next;
                            List list8 = list6;
                            Iterator it10 = it9;
                            arrayList3.add(new ih5(j33.n(gf1Var.a, "u_"), i16 == 0, new ch5(gf1Var, Boolean.FALSE), 4));
                            list6 = list8;
                            i16 = i17;
                            it9 = it10;
                        }
                        list3 = list6;
                        objO8 = df1.V(df1.U(arrayList2, arrayList3), new ih5("plus", false, null, 8));
                        ra3Var.k0(objO8);
                        break;
                    }
                    Object next2 = it8.next();
                    int i18 = i15 + 1;
                    if (i15 < 0) {
                        qz8.q();
                        throw null;
                    }
                    gf1 gf1Var2 = (gf1) next2;
                    v94 v94Var3 = v94VarA;
                    int i19 = iW;
                    boolean z6 = z5;
                    String strN = j33.n(gf1Var2.a, "d_");
                    if (i15 > 0) {
                        gf1 gf1Var3 = (gf1) list7.get(i15);
                        gf1Var3.getClass();
                        int i20 = i15;
                        sh5 sh5VarC = a99.c(gf1Var3.a, true);
                        gf1 gf1Var4 = (gf1) list7.get(i20 - 1);
                        gf1Var4.getClass();
                        list4 = list7;
                        boolean z7 = sh5VarC != a99.c(gf1Var4.a, true);
                        arrayList2.add(new ih5(strN, z7, new ch5(gf1Var2, Boolean.TRUE), 4));
                        it7 = it8;
                        i15 = i18;
                        iW = i19;
                        v94VarA = v94Var3;
                        z5 = z6;
                        list7 = list4;
                    } else {
                        list4 = list7;
                    }
                    arrayList2.add(new ih5(strN, z7, new ch5(gf1Var2, Boolean.TRUE), 4));
                    it7 = it8;
                    i15 = i18;
                    iW = i19;
                    v94VarA = v94Var3;
                    z5 = z6;
                    list7 = list4;
                }
            } else {
                v94Var = v94VarA;
                i5 = iW;
                list3 = list6;
                z2 = z5;
                list2 = list7;
            }
            final List list9 = (List) objO8;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarP);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            int i21 = uj6Var.U;
            boolean zF3 = ra3Var.f(z83Var2) | ra3Var.d(uj6Var.ordinal());
            Object objO9 = ra3Var.O();
            if (zF3 || objO9 == lo8Var) {
                z3 = true;
                objO9 = new fh6(z83Var2, uj6Var, 1);
                ra3Var.k0(objO9);
            } else {
                z3 = true;
            }
            vf7 vf7Var = new vf7(z3, i21, (x83) objO9, z3);
            boolean z8 = j2 == j ? false : z3;
            boolean zH2 = (i9 == 67108864 ? z3 : false) | ((i8 & 896) == 256 ? z3 : false) | ra3Var.h(gr1Var2);
            v94 v94Var4 = v94Var;
            int i22 = i5;
            boolean zF4 = zH2 | ra3Var.f(v94Var4) | ra3Var.d(i22);
            Object objO10 = ra3Var.O();
            if (zF4 || objO10 == lo8Var) {
                i6 = i8;
                z4 = false;
                mh6 mh6Var = new mh6(n93Var, j, gr1Var2, v94Var4, iIntValue, i22, 1);
                v94Var2 = v94Var4;
                ra3Var.k0(mh6Var);
                objO10 = mh6Var;
            } else {
                i6 = i8;
                v94Var2 = v94Var4;
                z4 = false;
            }
            List listL = qz8.l(vf7Var, new vf7(z8, R.string.edit_screen_btn_reset, (x83) objO10, z4));
            final boolean z9 = z2;
            wf7.a(lu4VarM, i, listL, Integer.valueOf(a99.c(j2, z9).U), null, ra3Var, (i6 >> 15) & 112, 16);
            final List list10 = list3;
            final oy4 oy4Var4 = oy4Var;
            final v94 v94Var5 = v94Var2;
            final List list11 = list2;
            n93 n93Var2 = new n93() { // from class: xh6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ra3 ra3Var3 = (ra3) obj;
                    int iIntValue2 = ((Integer) obj2).intValue();
                    if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                        Object objO11 = ra3Var3.O();
                        if (objO11 == wk1.a) {
                            objO11 = new jb6(27);
                            ra3Var3.k0(objO11);
                        }
                        z83 z83Var3 = (z83) objO11;
                        b30 b30Var = ro3.V;
                        final List list12 = list9;
                        final long j3 = jB;
                        final int i23 = i14;
                        final List list13 = list11;
                        final List list14 = list10;
                        final n93 n93Var3 = n93Var;
                        final long j4 = j2;
                        final boolean z10 = z9;
                        final dt7 dt7Var2 = dt7Var;
                        final boolean z11 = zBooleanValue;
                        final q05 q05Var2 = q05Var;
                        final oy4 oy4Var5 = oy4Var4;
                        final gr1 gr1Var3 = gr1Var;
                        final Context context2 = context;
                        final v94 v94Var6 = v94Var5;
                        ln4.b(uj6Var, null, z83Var3, b30Var, "oneDayNightColorsViewMode", null, i29.c(-1765060765, new p93() { // from class: zh6
                            @Override // defpackage.p93
                            public final Object s(Object obj3, Object obj4, Object obj5, Object obj6) {
                                boolean z12;
                                xj1 xj1Var = m7a.Y;
                                xj1 xj1Var2 = m7a.b0;
                                xj1 xj1Var3 = m7a.Z;
                                xj1 xj1Var4 = m7a.a0;
                                uj6 uj6Var2 = (uj6) obj4;
                                ra3 ra3Var4 = (ra3) obj5;
                                int iIntValue3 = ((Integer) obj6).intValue();
                                b30 b30Var2 = ro3.V;
                                ((lk) obj3).getClass();
                                uj6Var2.getClass();
                                if ((iIntValue3 & 48) == 0) {
                                    iIntValue3 |= ra3Var4.d(uj6Var2.ordinal()) ? 32 : 16;
                                }
                                if (ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                    int iOrdinal = uj6Var2.ordinal();
                                    iu4 iu4Var2 = iu4.b;
                                    final long j5 = j3;
                                    final List list15 = list13;
                                    final List list16 = list14;
                                    final n93 n93Var4 = n93Var3;
                                    final long j6 = j4;
                                    final boolean z13 = z10;
                                    final dt7 dt7Var3 = dt7Var2;
                                    final boolean z14 = z11;
                                    final q05 q05Var3 = q05Var2;
                                    final oy4 oy4Var6 = oy4Var5;
                                    final gr1 gr1Var4 = gr1Var3;
                                    final Context context3 = context2;
                                    lo8 lo8Var2 = wk1.a;
                                    e04 e04Var = u64.M0;
                                    if (iOrdinal != 0) {
                                        final List list17 = list12;
                                        if (iOrdinal == 1) {
                                            ra3Var4.a0(288690342);
                                            lu4 lu4VarE = nt6.e(nt6.c(iu4Var2, 1.0f), st6.b);
                                            sn4 sn4VarD = o70.d(b30Var2, false);
                                            int iHashCode2 = Long.hashCode(ra3Var4.T);
                                            qk5 qk5VarL2 = ra3Var4.l();
                                            lu4 lu4VarD2 = x29.d(ra3Var4, lu4VarE);
                                            qk1.h.getClass();
                                            ra3Var4.e0();
                                            if (ra3Var4.S) {
                                                ra3Var4.k(e04Var);
                                            } else {
                                                ra3Var4.n0();
                                            }
                                            t58.e(xj1Var4, ra3Var4, sn4VarD);
                                            t58.e(xj1Var3, ra3Var4, qk5VarL2);
                                            hi0.r(iHashCode2, ra3Var4, xj1Var2, ra3Var4);
                                            t58.e(xj1Var, ra3Var4, lu4VarD2);
                                            boolean zH3 = ra3Var4.h(list15) | ra3Var4.h(list16) | ra3Var4.f(n93Var4);
                                            Object objO12 = ra3Var4.O();
                                            if (zH3 || objO12 == lo8Var2) {
                                                z12 = true;
                                                objO12 = new nh6(list15, list16, n93Var4, 1);
                                                ra3Var4.k0(objO12);
                                            } else {
                                                z12 = true;
                                            }
                                            nh5.b(list17, i23, j5, (z83) objO12, i29.c(-1269074560, new o93() { // from class: ai6
                                                @Override // defpackage.o93
                                                public final Object h(Object obj7, Object obj8, Object obj9) {
                                                    int iIntValue4 = ((Integer) obj7).intValue();
                                                    ra3 ra3Var5 = (ra3) obj8;
                                                    int iIntValue5 = ((Integer) obj9).intValue();
                                                    if ((iIntValue5 & 6) == 0) {
                                                        iIntValue5 |= ra3Var5.d(iIntValue4) ? 4 : 2;
                                                    }
                                                    if (ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                        g1a.c(j6, z13, dt7Var3, n93Var4, z14, q05Var3, oy4Var6, gr1Var4, context3, (ih5) df1.I(iIntValue4, list17), ra3Var5);
                                                    } else {
                                                        ra3Var5.U();
                                                    }
                                                    return mm7.a;
                                                }
                                            }, ra3Var4), ra3Var4, 24576);
                                            ra3Var4.p(z12);
                                            ra3Var4.p(false);
                                        } else {
                                            if (iOrdinal != 2) {
                                                throw j33.c(288691303, ra3Var4, false);
                                            }
                                            ra3Var4.a0(288706824);
                                            nh5.c(list17, j5, i29.c(-464460873, new bi6(j6, z13, dt7Var3, n93Var4, z14, q05Var3, oy4Var6, gr1Var4, context3), ra3Var4), ra3Var4, 384);
                                            ra3Var4.p(false);
                                        }
                                    } else {
                                        ra3Var4.a0(288713233);
                                        lu4 lu4VarE2 = nt6.e(nt6.c(iu4Var2, 1.0f), st6.b);
                                        sn4 sn4VarD2 = o70.d(b30Var2, false);
                                        int iHashCode3 = Long.hashCode(ra3Var4.T);
                                        qk5 qk5VarL3 = ra3Var4.l();
                                        lu4 lu4VarD3 = x29.d(ra3Var4, lu4VarE2);
                                        qk1.h.getClass();
                                        ra3Var4.e0();
                                        if (ra3Var4.S) {
                                            ra3Var4.k(e04Var);
                                        } else {
                                            ra3Var4.n0();
                                        }
                                        t58.e(xj1Var4, ra3Var4, sn4VarD2);
                                        t58.e(xj1Var3, ra3Var4, qk5VarL3);
                                        hi0.r(iHashCode3, ra3Var4, xj1Var2, ra3Var4);
                                        t58.e(xj1Var, ra3Var4, lu4VarD3);
                                        xz2 xz2Var = nt6.c;
                                        a30 a30Var = ro3.f0;
                                        boolean zH4 = ra3Var4.h(list15) | ra3Var4.e(j6) | ra3Var4.g(z13) | ra3Var4.e(j5) | ra3Var4.h(dt7Var3) | ra3Var4.f(n93Var4) | ra3Var4.h(list16) | ra3Var4.h(q05Var3) | ra3Var4.g(z14) | ra3Var4.f(oy4Var6) | ra3Var4.h(gr1Var4) | ra3Var4.h(context3);
                                        Object objO13 = ra3Var4.O();
                                        if (zH4 || objO13 == lo8Var2) {
                                            objO13 = new z83() { // from class: sh6
                                                @Override // defpackage.z83
                                                public final Object n(Object obj7) {
                                                    j94 j94Var = (j94) obj7;
                                                    j94Var.getClass();
                                                    fb6 fb6Var = new fb6(25, (byte) 0);
                                                    List list18 = list15;
                                                    int size2 = list18.size();
                                                    i5 i5Var = new i5(29, fb6Var, list18);
                                                    j5 j5Var = new j5(20, list18);
                                                    long j7 = j6;
                                                    boolean z15 = z13;
                                                    long j8 = j5;
                                                    dt7 dt7Var4 = dt7Var3;
                                                    n93 n93Var5 = n93Var4;
                                                    j94Var.h(size2, i5Var, j5Var, new ij1(2039820996, true, new di6(list18, j7, z15, list18, j8, dt7Var4, n93Var5, 0)));
                                                    List list19 = list16;
                                                    if (!list19.isEmpty()) {
                                                        j94.g(j94Var, null, new ij1(265493275, true, new nd4(2, j8)), 3);
                                                    }
                                                    fb6 fb6Var2 = new fb6(26, (byte) 0);
                                                    int size3 = list19.size();
                                                    ei6 ei6Var = new ei6(0, fb6Var2, list19);
                                                    j5 j5Var2 = new j5(21, list19);
                                                    gr1 gr1Var5 = gr1Var4;
                                                    oy4 oy4Var7 = oy4Var6;
                                                    q05 q05Var4 = q05Var3;
                                                    Context context4 = context3;
                                                    boolean z16 = z14;
                                                    j94Var.h(size3, ei6Var, j5Var2, new ij1(2039820996, true, new fi6(j7, gr1Var5, n93Var5, oy4Var7, q05Var4, dt7Var4, context4, list19, z15, z16)));
                                                    j94.g(j94Var, null, new ij1(1224068288, true, new uh6(0, j7, oy4Var7, q05Var4, z16)), 3);
                                                    return mm7.a;
                                                }
                                            };
                                            ra3Var4.k0(objO13);
                                        }
                                        s8a.b(xz2Var, v94Var6, null, i18.a, a30Var, null, false, null, (z83) objO13, ra3Var4, 221190, 460);
                                        ra3Var4.p(true);
                                        ra3Var4.p(false);
                                    }
                                } else {
                                    ra3Var4.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var3), ra3Var3, 1600896, 34);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            };
            ra3Var2 = ra3Var;
            j49.a(null, i29.c(90676576, n93Var2, ra3Var2), ra3Var2, 54);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: yh6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    g1a.b(z, j, j2, pg1Var, i, x83Var, n93Var, z83Var, (ra3) obj, hv9.j(i2 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(long j, boolean z, dt7 dt7Var, n93 n93Var, boolean z2, q05 q05Var, oy4 oy4Var, gr1 gr1Var, Context context, ih5 ih5Var, ra3 ra3Var) {
        ra3Var.a0(2091503977);
        pd4 pd4VarB = null;
        Object obj = ih5Var != null ? ih5Var.d : null;
        ch5 ch5Var = obj instanceof ch5 ? (ch5) obj : null;
        iu4 iu4Var = iu4.b;
        Object obj2 = wk1.a;
        if (ch5Var != null) {
            ra3Var.a0(904814521);
            ra3Var.p(false);
            gf1 gf1Var = (gf1) ch5Var.U;
            boolean zBooleanValue = ((Boolean) ch5Var.V).booleanValue();
            boolean z3 = gf1Var.a == j && z == zBooleanValue;
            Object objO = ra3Var.O();
            if (objO == obj2) {
                objO = new gg1(2);
                ra3Var.k0(objO);
            }
            x83 x83Var = (x83) objO;
            boolean zH = ra3Var.h(dt7Var) | ra3Var.f(n93Var) | ra3Var.h(gf1Var);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == obj2) {
                objO2 = new sm5(dt7Var, n93Var, gf1Var, 4);
                ra3Var.k0(objO2);
            }
            x83 x83Var2 = (x83) objO2;
            if (!zBooleanValue) {
                long j2 = gf1Var.a;
                pd4VarB = u89.b(new vh6(j2, j, oy4Var, q05Var, z2), new wh6(gr1Var, context, j2));
            }
            gf9.a(iu4Var, gf1Var, z3, x83Var, x83Var2, pd4VarB, ra3Var, 3142, 0);
            ra3Var.p(false);
            return;
        }
        ra3Var.a0(904602140);
        lu4 lu4VarQ = nt6.q(iu4Var, 1);
        sn4 sn4VarD = o70.d(ro3.V, false);
        int iHashCode = Long.hashCode(ra3Var.T);
        qk5 qk5VarL = ra3Var.l();
        lu4 lu4VarD = x29.d(ra3Var, lu4VarQ);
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
        boolean zH2 = ra3Var.h(q05Var) | ra3Var.g(z2) | ra3Var.f(oy4Var) | ra3Var.e(j);
        Object objO3 = ra3Var.O();
        if (zH2 || objO3 == obj2) {
            Object th6Var = new th6(0, j, oy4Var, q05Var, z2);
            ra3Var.k0(th6Var);
            objO3 = th6Var;
        }
        uf9.a(z2, (x83) objO3, ra3Var, 0);
        uq1.s(ra3Var, true, false, false);
    }

    public static final void d(long j, long j2, oy4 oy4Var, q05 q05Var, boolean z) {
        if (q05Var == null) {
            return;
        }
        if (!z) {
            q05.c(q05Var, "unlock_pro/");
            return;
        }
        if (j2 < 0) {
            oy4Var.setValue(Boolean.TRUE);
        }
        List list = a60.a;
        StringBuilder sbS = kq5.s(j2, "add_edit_one_day_night_color/", "/");
        sbS.append(j);
        sbS.append("/false");
        q05.c(q05Var, sbS.toString());
    }

    public static final kt3 e() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Fullscreen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(6.0f, 14.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(3.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(3.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.h(7.0f, 17.0f);
        bj5VarI.o(-2.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.c();
        bj5VarI.j(6.0f, 10.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.h(7.0f, 7.0f);
        bj5VarI.g(2.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.h(6.0f, 5.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(3.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        hi0.t(bj5VarI, 17.0f, 17.0f, -2.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(3.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-3.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(2.0f);
        bj5VarI.c();
        bj5VarI.j(14.0f, 6.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(2.0f);
        bj5VarI.o(2.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.h(19.0f, 6.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.g(-3.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
