package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i1a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final void a(final lu4 lu4Var, final boolean z, final long j, final long j2, final boolean z2, final pg1 pg1Var, final int i, final x83 x83Var, final n93 n93Var, final z83 z83Var, final z83 z83Var2, ra3 ra3Var, final int i2) {
        int i3;
        ra3 ra3Var2;
        int i4;
        gr1 gr1Var;
        v94 v94Var;
        int i5;
        int i6;
        List list;
        List list2;
        int i7;
        int i8;
        int i9;
        Object obj;
        final v94 v94Var2;
        ra3Var.c0(364182092);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i10 = i3 | (ra3Var.g(z) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i10 |= ra3Var.e(j) ? 256 : 128;
        }
        int i11 = i10 | (ra3Var.e(j2) ? 2048 : 1024) | (ra3Var.g(z2) ? 16384 : 8192) | (ra3Var.f(pg1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.d(i) ? 1048576 : 524288) | (ra3Var.h(x83Var) ? 8388608 : 4194304) | (ra3Var.h(n93Var) ? 67108864 : 33554432) | (ra3Var.h(z83Var) ? 536870912 : 268435456);
        if (ra3Var.R(i11 & 1, ((i11 & 306783379) == 306783378 && ((ra3Var.h(z83Var2) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            ra3Var.W();
            if ((i2 & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            final dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            final long jB = jh5.b(ra3Var);
            int iW = ((dc2) ra3Var.j(ol1.h)).W(-16.0f);
            List list3 = pg1Var.c;
            List list4 = pg1Var.d;
            int i12 = -1;
            if (z2) {
                Iterator it = list3.iterator();
                int i13 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i4 = -1;
                        break;
                    } else {
                        if (((if1) it.next()).a == j2) {
                            i4 = i13;
                            break;
                        }
                        i13++;
                    }
                }
            } else {
                int size = list3.size();
                Iterator it2 = list4.iterator();
                int i14 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i14 = -1;
                        break;
                    } else if (((if1) it2.next()).a == j2) {
                        break;
                    } else {
                        i14++;
                    }
                }
                i4 = size + i14;
            }
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            Object obj2 = objO;
            if (objO == lo8Var) {
                Iterator it3 = list3.iterator();
                int i15 = 0;
                while (it3.hasNext()) {
                    int i16 = i15;
                    if (((if1) it3.next()).a == j2) {
                        i12 = i16;
                        break;
                    }
                    i15 = i16 + 1;
                }
                Integer numValueOf = Integer.valueOf(i12);
                ra3Var.k0(numValueOf);
                obj2 = numValueOf;
            }
            int iIntValue = ((Number) obj2).intValue();
            Object objO2 = ra3Var.O();
            Object obj3 = objO2;
            if (objO2 == lo8Var) {
                gr1 gr1VarJ = f79.j(ra3Var);
                ra3Var.k0(gr1VarJ);
                obj3 = gr1VarJ;
            }
            gr1 gr1Var2 = (gr1) obj3;
            v94 v94VarA = y94.a(i4 < 0 ? 0 : i4, iW, 0, ra3Var);
            ch5 ch5VarH = dj6.h(i, ((i11 >> 18) & 14) | 48, 0, ra3Var);
            final uj6 uj6Var = (uj6) ch5VarH.U;
            z83 z83Var3 = (z83) ch5VarH.V;
            boolean zF = ra3Var.f(list3) | ra3Var.f(list4);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == lo8Var) {
                ArrayList arrayList = new ArrayList(ye1.r(list3, 10));
                Iterator it4 = list3.iterator();
                int i17 = 0;
                while (it4.hasNext()) {
                    Object next = it4.next();
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        qz8.q();
                        throw null;
                    }
                    Iterator it5 = it4;
                    if1 if1Var = (if1) next;
                    gr1 gr1Var3 = gr1Var2;
                    v94 v94Var3 = v94VarA;
                    String strN = j33.n(if1Var.a, "d_");
                    if (i17 > 0) {
                        if1 if1Var2 = (if1) list3.get(i17);
                        if1Var2.getClass();
                        i8 = i11;
                        sh5 sh5VarE = a99.e(if1Var2.a, true);
                        if1 if1Var3 = (if1) list3.get(i17 - 1);
                        if1Var3.getClass();
                        i9 = iW;
                        boolean z3 = sh5VarE != a99.e(if1Var3.a, true);
                        arrayList.add(new ih5(strN, z3, new ch5(if1Var, Boolean.TRUE), 4));
                        i11 = i8;
                        gr1Var2 = gr1Var3;
                        i17 = i18;
                        it4 = it5;
                        v94VarA = v94Var3;
                        iW = i9;
                    } else {
                        i8 = i11;
                        i9 = iW;
                    }
                    arrayList.add(new ih5(strN, z3, new ch5(if1Var, Boolean.TRUE), 4));
                    i11 = i8;
                    gr1Var2 = gr1Var3;
                    i17 = i18;
                    it4 = it5;
                    v94VarA = v94Var3;
                    iW = i9;
                }
                gr1Var = gr1Var2;
                v94Var = v94VarA;
                i5 = i11;
                i6 = iW;
                ArrayList arrayList2 = new ArrayList(ye1.r(list4, 10));
                Iterator it6 = list4.iterator();
                int i19 = 0;
                while (it6.hasNext()) {
                    Object next2 = it6.next();
                    int i20 = i19 + 1;
                    if (i19 < 0) {
                        qz8.q();
                        throw null;
                    }
                    if1 if1Var4 = (if1) next2;
                    Iterator it7 = it6;
                    List list5 = list3;
                    arrayList2.add(new ih5(j33.n(if1Var4.a, "u_"), i19 == 0, new ch5(if1Var4, Boolean.FALSE), 4));
                    i19 = i20;
                    it6 = it7;
                    list4 = list4;
                    list3 = list5;
                }
                list = list3;
                list2 = list4;
                i7 = 0;
                ArrayList arrayListV = df1.V(df1.U(arrayList, arrayList2), new ih5("plus", false, null, 8));
                ra3Var.k0(arrayListV);
                obj = arrayListV;
            } else {
                gr1Var = gr1Var2;
                v94Var = v94VarA;
                i5 = i11;
                i6 = iW;
                list = list3;
                list2 = list4;
                i7 = 0;
                obj = objO3;
            }
            final List list6 = (List) obj;
            lu4 lu4VarP = nt6.p(nt6.c(lu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, i7);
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
            lu4 lu4VarM = ze9.m(iu4.b, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            int i21 = uj6Var.U;
            boolean zF2 = ra3Var.f(z83Var3) | ra3Var.d(uj6Var.ordinal());
            Object objO4 = ra3Var.O();
            Object obj4 = objO4;
            if (zF2 || objO4 == lo8Var) {
                fh6 fh6Var = new fh6(z83Var3, uj6Var, 4);
                ra3Var.k0(fh6Var);
                obj4 = fh6Var;
            }
            vf7 vf7Var = new vf7(true, i21, (x83) obj4, true);
            int i22 = ((j2 == j || !z2) && z2) ? i7 : 1;
            gr1 gr1Var4 = gr1Var;
            v94 v94Var4 = v94Var;
            int i23 = i6;
            boolean z4 = (((((234881024 & i5) == 67108864 ? 1 : i7) | ((i5 & 896) == 256 ? 1 : i7)) | (ra3Var.h(gr1Var4) ? 1 : 0)) == true ? 1 : 0) | (ra3Var.f(v94Var4) ? 1 : 0) | (ra3Var.d(i23) ? 1 : 0);
            Object objO5 = ra3Var.O();
            if (z4 || objO5 == lo8Var) {
                mh6 mh6Var = new mh6(n93Var, j, gr1Var4, v94Var4, iIntValue, i23, 2);
                v94Var2 = v94Var4;
                ra3Var.k0(mh6Var);
                objO5 = mh6Var;
            } else {
                v94Var2 = v94Var4;
            }
            wf7.a(lu4VarM, i, qz8.l(vf7Var, new vf7(i22, R.string.edit_screen_btn_reset, (x83) objO5, i7)), Integer.valueOf(a99.e(j2, z2).U), null, ra3Var, (i5 >> 15) & 112, 16);
            ra3Var2 = ra3Var;
            final int i24 = i4;
            final List list7 = list2;
            final List list8 = list;
            j49.a(null, i29.c(-617494985, new n93() { // from class: oj6
                @Override // defpackage.n93
                public final Object k(Object obj5, Object obj6) {
                    ra3 ra3Var3 = (ra3) obj5;
                    int iIntValue2 = ((Integer) obj6).intValue();
                    if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                        Object objO6 = ra3Var3.O();
                        if (objO6 == wk1.a) {
                            objO6 = new ri6(3);
                            ra3Var3.k0(objO6);
                        }
                        z83 z83Var4 = (z83) objO6;
                        b30 b30Var = ro3.V;
                        final List list9 = list6;
                        final long j3 = jB;
                        final int i25 = i24;
                        final List list10 = list8;
                        final List list11 = list7;
                        final n93 n93Var2 = n93Var;
                        final long j4 = j2;
                        final boolean z5 = z2;
                        final dt7 dt7Var2 = dt7Var;
                        final boolean z6 = z;
                        final x83 x83Var2 = x83Var;
                        final z83 z83Var5 = z83Var;
                        final z83 z83Var6 = z83Var2;
                        final v94 v94Var5 = v94Var2;
                        ln4.b(uj6Var, null, z83Var4, b30Var, "twoColorsViewMode", null, i29.c(-1569651846, new p93() { // from class: qj6
                            @Override // defpackage.p93
                            public final Object s(Object obj7, Object obj8, Object obj9, Object obj10) {
                                xj1 xj1Var = m7a.Y;
                                xj1 xj1Var2 = m7a.b0;
                                xj1 xj1Var3 = m7a.Z;
                                xj1 xj1Var4 = m7a.a0;
                                uj6 uj6Var2 = (uj6) obj8;
                                ra3 ra3Var4 = (ra3) obj9;
                                int iIntValue3 = ((Integer) obj10).intValue();
                                b30 b30Var2 = ro3.V;
                                ((lk) obj7).getClass();
                                uj6Var2.getClass();
                                if ((iIntValue3 & 48) == 0) {
                                    iIntValue3 |= ra3Var4.d(uj6Var2.ordinal()) ? 32 : 16;
                                }
                                if (ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                    int iOrdinal = uj6Var2.ordinal();
                                    iu4 iu4Var = iu4.b;
                                    final long j5 = j3;
                                    final List list12 = list10;
                                    final List list13 = list11;
                                    final n93 n93Var3 = n93Var2;
                                    final long j6 = j4;
                                    final boolean z7 = z5;
                                    final dt7 dt7Var3 = dt7Var2;
                                    final boolean z8 = z6;
                                    final x83 x83Var3 = x83Var2;
                                    final z83 z83Var7 = z83Var5;
                                    final z83 z83Var8 = z83Var6;
                                    lo8 lo8Var2 = wk1.a;
                                    e04 e04Var = u64.M0;
                                    if (iOrdinal != 0) {
                                        List list14 = list9;
                                        if (iOrdinal == 1) {
                                            ra3Var4.a0(-901899510);
                                            lu4 lu4VarE = nt6.e(nt6.c(iu4Var, 1.0f), st6.b);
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
                                            boolean zH = ra3Var4.h(list12) | ra3Var4.h(list13) | ra3Var4.f(n93Var3);
                                            Object objO7 = ra3Var4.O();
                                            if (zH || objO7 == lo8Var2) {
                                                objO7 = new nh6(list12, list13, n93Var3, 2);
                                                ra3Var4.k0(objO7);
                                            }
                                            nh5.b(list14, i25, j5, (z83) objO7, i29.c(-1668278697, new bi6(list14, j6, z7, dt7Var3, n93Var3, z8, x83Var3, z83Var7, z83Var8), ra3Var4), ra3Var4, 24576);
                                            ra3Var4.p(true);
                                            ra3Var4.p(false);
                                        } else {
                                            if (iOrdinal != 2) {
                                                throw j33.c(-901898571, ra3Var4, false);
                                            }
                                            ra3Var4.a0(-901882625);
                                            nh5.c(list14, j5, i29.c(-1528638770, new o93() { // from class: rj6
                                                @Override // defpackage.o93
                                                public final Object h(Object obj11, Object obj12, Object obj13) {
                                                    ih5 ih5Var = (ih5) obj11;
                                                    ra3 ra3Var5 = (ra3) obj12;
                                                    int iIntValue4 = ((Integer) obj13).intValue();
                                                    ih5Var.getClass();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        iIntValue4 |= (iIntValue4 & 8) == 0 ? ra3Var5.f(ih5Var) : ra3Var5.h(ih5Var) ? 4 : 2;
                                                    }
                                                    if (ra3Var5.R(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                        i1a.b(j6, z7, dt7Var3, n93Var3, z8, x83Var3, z83Var7, z83Var8, ih5Var, ra3Var5);
                                                    } else {
                                                        ra3Var5.U();
                                                    }
                                                    return mm7.a;
                                                }
                                            }, ra3Var4), ra3Var4, 384);
                                            ra3Var4.p(false);
                                        }
                                    } else {
                                        ra3Var4.a0(-901876238);
                                        lu4 lu4VarE2 = nt6.e(nt6.c(iu4Var, 1.0f), st6.b);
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
                                        boolean zH2 = ra3Var4.h(list12) | ra3Var4.e(j6) | ra3Var4.g(z7) | ra3Var4.e(j5) | ra3Var4.h(dt7Var3) | ra3Var4.f(n93Var3) | ra3Var4.h(list13) | ra3Var4.f(z83Var7) | ra3Var4.f(z83Var8) | ra3Var4.g(z8) | ra3Var4.f(x83Var3);
                                        Object objO8 = ra3Var4.O();
                                        if (zH2 || objO8 == lo8Var2) {
                                            objO8 = new z83() { // from class: mj6
                                                @Override // defpackage.z83
                                                public final Object n(Object obj11) {
                                                    j94 j94Var = (j94) obj11;
                                                    j94Var.getClass();
                                                    nj6 nj6Var = new nj6(0);
                                                    List list15 = list12;
                                                    int size2 = list15.size();
                                                    ei6 ei6Var = new ei6(2, nj6Var, list15);
                                                    j5 j5Var = new j5(23, list15);
                                                    long j7 = j6;
                                                    boolean z9 = z7;
                                                    long j8 = j5;
                                                    dt7 dt7Var4 = dt7Var3;
                                                    n93 n93Var4 = n93Var3;
                                                    j94Var.h(size2, ei6Var, j5Var, new ij1(2039820996, true, new di6(list15, j7, z9, list15, j8, dt7Var4, n93Var4, 1)));
                                                    List list16 = list13;
                                                    int i26 = 3;
                                                    if (!list16.isEmpty()) {
                                                        j94.g(j94Var, null, new ij1(-122371790, true, new nd4(i26, j8)), 3);
                                                    }
                                                    j94Var.h(list16.size(), new ei6(3, new nj6(1), list16), new j5(24, list16), new ij1(2039820996, true, new tj6(list16, j7, z9, dt7Var4, n93Var4, z83Var7, z83Var8)));
                                                    j94.g(j94Var, null, new ij1(1945214359, true, new dh(z8, x83Var3, i26)), 3);
                                                    return mm7.a;
                                                }
                                            };
                                            ra3Var4.k0(objO8);
                                        }
                                        s8a.b(xz2Var, v94Var5, null, i18.a, a30Var, null, false, null, (z83) objO8, ra3Var4, 221190, 460);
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
            }, ra3Var2), ra3Var2, 54);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: pj6
                @Override // defpackage.n93
                public final Object k(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iJ = hv9.j(i2 | 1);
                    i1a.a(lu4Var, z, j, j2, z2, pg1Var, i, x83Var, n93Var, z83Var, z83Var2, (ra3) obj5, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(long j, boolean z, dt7 dt7Var, n93 n93Var, boolean z2, x83 x83Var, z83 z83Var, z83 z83Var2, ih5 ih5Var, ra3 ra3Var) {
        ra3Var.a0(-1967711232);
        pd4 pd4VarB = null;
        Object obj = ih5Var != null ? ih5Var.d : null;
        ch5 ch5Var = obj instanceof ch5 ? (ch5) obj : null;
        iu4 iu4Var = iu4.b;
        if (ch5Var == null) {
            ra3Var.a0(1923496718);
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
            uf9.a(z2, x83Var, ra3Var, 0);
            uq1.s(ra3Var, true, false, false);
            return;
        }
        ra3Var.a0(1923700450);
        ra3Var.p(false);
        if1 if1Var = (if1) ch5Var.U;
        boolean zBooleanValue = ((Boolean) ch5Var.V).booleanValue();
        boolean z3 = if1Var.a == j && z == zBooleanValue;
        Object objO = ra3Var.O();
        Object obj2 = wk1.a;
        if (objO == obj2) {
            objO = new gg1(2);
            ra3Var.k0(objO);
        }
        x83 x83Var2 = (x83) objO;
        boolean zH = ra3Var.h(dt7Var) | ra3Var.f(n93Var) | ra3Var.h(if1Var) | ra3Var.g(zBooleanValue);
        Object objO2 = ra3Var.O();
        if (zH || objO2 == obj2) {
            objO2 = new s7(7, dt7Var, n93Var, if1Var, zBooleanValue);
            ra3Var.k0(objO2);
        }
        x83 x83Var3 = (x83) objO2;
        if (!zBooleanValue) {
            long j2 = if1Var.a;
            pd4VarB = u89.b(new j61(z83Var, j2, 2), new j61(z83Var2, j2, 3));
        }
        mf9.b(iu4Var, if1Var, z3, x83Var2, x83Var3, pd4VarB, ra3Var, 3142, 0);
        ra3Var.p(false);
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Gamepad", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(15.0f, 7.29f, 15.0f, 3.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.g(-4.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(4.29f);
        bj5VarK.e(0.0f, 0.13f, 0.05f, 0.26f, 0.15f, 0.35f);
        bj5VarK.i(2.5f, 2.5f);
        bj5VarK.e(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
        bj5VarK.i(2.5f, -2.5f);
        bj5VarK.e(0.09f, -0.09f, 0.14f, -0.21f, 0.14f, -0.35f);
        hi0.y(bj5VarK, 7.29f, 9.0f, 3.0f, 9.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(4.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(4.29f);
        bj5VarK.e(0.13f, 0.0f, 0.26f, -0.05f, 0.35f, -0.15f);
        bj5VarK.i(2.5f, -2.5f);
        bj5VarK.e(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        bj5VarK.i(-2.5f, -2.5f);
        bj5VarK.d(7.55f, 9.05f, 7.43f, 9.0f, 7.29f, 9.0f);
        hi0.y(bj5VarK, 9.0f, 16.71f, 9.0f, 21.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(4.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.o(-4.29f);
        bj5VarK.e(0.0f, -0.13f, -0.05f, -0.26f, -0.15f, -0.35f);
        bj5VarK.i(-2.5f, -2.5f);
        bj5VarK.e(-0.2f, -0.2f, -0.51f, -0.2f, -0.71f, 0.0f);
        bj5VarK.i(-2.5f, 2.5f);
        bj5VarK.e(-0.09f, 0.09f, -0.14f, 0.21f, -0.14f, 0.35f);
        kq5.C(bj5VarK, 16.35f, 9.15f, -2.5f, 2.5f);
        bj5VarK.e(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        bj5VarK.i(2.5f, 2.5f);
        bj5VarK.e(0.09f, 0.09f, 0.22f, 0.15f, 0.35f, 0.15f);
        bj5VarK.h(21.0f, 15.01f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.o(-4.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.g(-4.29f);
        bj5VarK.e(-0.14f, -0.01f, -0.26f, 0.04f, -0.36f, 0.14f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
