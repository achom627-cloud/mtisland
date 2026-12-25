package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f1a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    /* JADX WARN: Code duplicated, block: B:160:0x048a  */
    /* JADX WARN: Code duplicated, block: B:163:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:165:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:167:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:169:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:170:0x04de  */
    /* JADX WARN: Code duplicated, block: B:178:0x0515  */
    /* JADX WARN: Code duplicated, block: B:180:0x051d  */
    /* JADX WARN: Code duplicated, block: B:182:0x052b  */
    /* JADX WARN: Code duplicated, block: B:183:0x052d  */
    /* JADX WARN: Code duplicated, block: B:199:0x04f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x053f A[SYNTHETIC] */
    public static final void a(final boolean z, final boolean z2, final pg1 pg1Var, final long j, final boolean z3, final long j2, final n93 n93Var, final x83 x83Var, final z83 z83Var, boolean z4, ra3 ra3Var, final int i, final int i2) {
        boolean z5;
        char c;
        final boolean z6;
        int i3;
        v94 v94Var;
        String str;
        lo8 lo8Var;
        int i4;
        int i5;
        List list;
        final List list2;
        boolean zF;
        ArrayList arrayList;
        Iterator it;
        int i6;
        uj6 uj6Var;
        List list3;
        ArrayList arrayList2;
        int i7;
        Object objV;
        int i8;
        boolean z7;
        Object next;
        int i9;
        uj6 uj6Var2;
        List list4;
        int i10;
        int i11;
        ra3 ra3Var2 = ra3Var;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        pg1Var.getClass();
        List list5 = pg1Var.g;
        n93Var.getClass();
        x83Var.getClass();
        z83Var.getClass();
        ra3Var2.c0(-1275411744);
        int i12 = ((i & 6) == 0 ? i | (ra3Var2.g(z) ? 4 : 2) : i) | (ra3Var2.d(R.string.capsule_color) ? 32 : 16) | (ra3Var2.g(z2) ? 256 : 128) | (ra3Var2.f(pg1Var) ? 2048 : 1024) | (ra3Var2.e(j) ? 16384 : 8192) | (ra3Var2.g(z3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        if ((i & 1572864) == 0) {
            i12 |= ra3Var2.e(j2) ? 1048576 : 524288;
        }
        int i13 = i12 | (ra3Var2.h(n93Var) ? 8388608 : 4194304) | (ra3Var2.h(x83Var) ? 67108864 : 33554432) | (ra3Var2.h(z83Var) ? 536870912 : 268435456);
        int i14 = i2 & 1024;
        if (i14 != 0) {
            c = 6;
            z5 = z4;
        } else {
            z5 = z4;
            c = ra3Var2.g(z5) ? (char) 4 : (char) 2;
        }
        if (ra3Var2.R(i13 & 1, ((i13 & 306783379) == 306783378 && (c & 3) == 2) ? false : true)) {
            boolean z8 = i14 != 0 ? false : z5;
            final dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            final long jB = jh5.b(ra3Var2);
            final int iW = ((dc2) ra3Var2.j(ol1.h)).W(-16.0f);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4Var, 1.0f), 3), 0.0f, 22.0f, 0.0f, 0.0f, 13);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarM);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z9 = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z9) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, hh1VarA);
            t58.e(xj1Var3, ra3Var2, qk5VarL);
            hi0.r(iHashCode, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD);
            if (z3) {
                Iterator it2 = list5.iterator();
                i3 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i3 = -1;
                        break;
                    } else if (((ff1) it2.next()).a == j) {
                        break;
                    } else {
                        i3++;
                    }
                }
            } else {
                int size = list5.size();
                Iterator it3 = pg1Var.h.iterator();
                int i15 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i11 = size;
                        i15 = -1;
                        break;
                    }
                    i11 = size;
                    Iterator it4 = it3;
                    if (((ff1) it3.next()).a == j) {
                        break;
                    }
                    i15++;
                    size = i11;
                    it3 = it4;
                }
                i3 = i11 + i15;
            }
            Object objO = ra3Var2.O();
            lo8 lo8Var2 = wk1.a;
            if (objO == lo8Var2) {
                Iterator it5 = list5.iterator();
                int i16 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i10 = -1;
                        break;
                    } else {
                        if (((ff1) it5.next()).a == j2) {
                            i10 = i16;
                            break;
                        }
                        i16++;
                    }
                }
                objO = Integer.valueOf(i10);
                ra3Var2.k0(objO);
            }
            final int iIntValue = ((Number) objO).intValue();
            v94 v94VarA = y94.a(i3, iW, 0, ra3Var2);
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var2) {
                objO2 = f79.j(ra3Var2);
                ra3Var2.k0(objO2);
            }
            final gr1 gr1Var = (gr1) objO2;
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zF2 = ra3Var2.f(v94VarA) | ra3Var2.d(i3) | ra3Var2.d(iW);
            Object objO3 = ra3Var2.O();
            if (zF2 || objO3 == lo8Var2) {
                objO3 = new b81(v94VarA, i3, iW, null, 2);
                v94Var = v94VarA;
                ra3Var2.k0(objO3);
            } else {
                v94Var = v94VarA;
            }
            f79.c((n93) objO3, ra3Var2, boolValueOf);
            ch5 ch5VarH = dj6.h(R.string.capsule_color, ((i13 >> 3) & 14) | 48, 0, ra3Var2);
            uj6 uj6Var3 = (uj6) ch5VarH.U;
            z83 z83Var2 = (z83) ch5VarH.V;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            a30 a30Var = ro3.e0;
            is isVar = i18.a;
            final int i17 = i3;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarC);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, f96VarA);
            t58.e(xj1Var3, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD2);
            if (z8) {
                ra3Var2.a0(-1102905256);
                ra3Var2.p(false);
                str = "";
            } else {
                ra3Var2.a0(934254032);
                str = " " + p6a.c(R.string.capsule_color, ra3Var2);
                ra3Var2.p(false);
            }
            String strC = p6a.c(z8 ? z2 ? R.string.capsule_fallback_color_night : R.string.capsule_fallback_color_day : z2 ? R.string.capsule_color_night : R.string.capsule_color_day, ra3Var2);
            lu4 lu4VarM2 = ze9.m(g96.b(iu4Var, 1.0f), 24.0f, 0.0f, 0.0f, 0.0f, 14);
            f96 f96VarA2 = e96.a(isVar, ro3.f0, ra3Var2, 48);
            String str2 = str;
            int iHashCode3 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL3 = ra3Var2.l();
            lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarM2);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, f96VarA2);
            t58.e(xj1Var3, ra3Var2, qk5VarL3);
            hi0.r(iHashCode3, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD3);
            if (1.0f <= 0.0d) {
                tv3.a("invalid weight; must be greater than zero");
            }
            uj6 uj6Var4 = uj6Var3;
            d99.a(new k74(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), str2, strC, false, ra3Var2, 0);
            wf7.b(Integer.valueOf(a99.b(j, z3).U), ra3Var2, 0);
            ra3Var2.p(true);
            boolean z10 = (j == j2 && z3) ? false : true;
            lu4 lu4VarP = nt6.p(ln8.e(nt6.r(ze9.m(iu4Var, 0.0f, 0.0f, ((ch2) wj.a(z10 ? 8.0f : 16.0f, null, "colorsModeEndPadding", ra3Var, 384, 10).getValue()).U, 0.0f, 11)), t86.a(100)), 2);
            boolean zF3 = ra3Var.f(z83Var2) | ra3Var.d(uj6Var4.ordinal());
            Object objO4 = ra3Var.O();
            if (zF3) {
                lo8Var = lo8Var2;
            } else {
                lo8Var = lo8Var2;
                if (objO4 != lo8Var) {
                    i4 = 0;
                }
                lu4 lu4VarK = ze9.k(w2a.c(lu4VarP, (x83) objO4, ra3Var), 8.0f, 0.0f, 2);
                String strC2 = p6a.c(uj6Var4.U, ra3Var);
                i07 i07Var = jn4.a;
                hd7 hd7Var = ((hn4) ra3Var.j(i07Var)).b.h;
                long jB2 = ef1.b(0.7f, ((hn4) ra3Var.j(i07Var)).a.f);
                i5 = i4;
                lo8 lo8Var3 = lo8Var;
                nc7.b(strC2, lu4VarK, jB2, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, hd7Var, ra3Var, 0, 24576, 114680);
                final v94 v94Var2 = v94Var;
                do4.e(z10, null, mn1.s, mn1.t, null, i29.c(438723310, new o93() { // from class: ih6
                    @Override // defpackage.o93
                    public final Object h(Object obj, Object obj2, Object obj3) {
                        ra3 ra3Var3 = (ra3) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        ((nl) obj).getClass();
                        if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                            lu4 lu4VarP2 = nt6.p(ln8.e(nt6.r(ze9.m(iu4.b, 0.0f, 0.0f, 16.0f, 0.0f, 11)), t86.a(100)), 2);
                            n93 n93Var2 = n93Var;
                            boolean zF4 = ra3Var3.f(n93Var2);
                            long j3 = j2;
                            boolean zE = zF4 | ra3Var3.e(j3);
                            gr1 gr1Var2 = gr1Var;
                            boolean zH = zE | ra3Var3.h(gr1Var2);
                            v94 v94Var3 = v94Var2;
                            boolean zF5 = zH | ra3Var3.f(v94Var3);
                            int i18 = iW;
                            boolean zD = zF5 | ra3Var3.d(i18);
                            Object objO5 = ra3Var3.O();
                            if (zD || objO5 == wk1.a) {
                                mh6 mh6Var = new mh6(n93Var2, j3, gr1Var2, v94Var3, iIntValue, i18, 0);
                                ra3Var3.k0(mh6Var);
                                objO5 = mh6Var;
                            }
                            lu4 lu4VarK2 = ze9.k(w2a.c(lu4VarP2, (x83) objO5, ra3Var3), 8.0f, 0.0f, 2);
                            String strC3 = p6a.c(R.string.edit_screen_btn_reset, ra3Var3);
                            i07 i07Var2 = jn4.a;
                            nc7.b(strC3, lu4VarK2, ((hn4) ra3Var3.j(i07Var2)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var3.j(i07Var2)).b.h, ra3Var3, 0, 24576, 114680);
                        } else {
                            ra3Var3.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 1572870, 18);
                ra3Var.p(true);
                list = pg1Var.g;
                list2 = pg1Var.h;
                zF = ra3Var.f(list) | ra3Var.f(list2);
                Object objO5 = ra3Var.O();
                if (!zF || objO5 == lo8Var3) {
                    arrayList = new ArrayList(ye1.r(list, 10));
                    it = list.iterator();
                    i6 = i5;
                    while (it.hasNext()) {
                        next = it.next();
                        i9 = i6 + 1;
                        if (i6 < 0) {
                            qz8.q();
                            throw null;
                        }
                        ff1 ff1Var = (ff1) next;
                        Iterator it6 = it;
                        String strN = j33.n(ff1Var.a, "d_");
                        if (i6 > 0) {
                            ff1 ff1Var2 = (ff1) list.get(i6);
                            ff1Var2.getClass();
                            uj6Var2 = uj6Var4;
                            sh5 sh5VarB = a99.b(ff1Var2.a, true);
                            ff1 ff1Var3 = (ff1) list.get(i6 - 1);
                            ff1Var3.getClass();
                            list4 = list;
                            boolean z11 = sh5VarB != a99.b(ff1Var3.a, true);
                            arrayList.add(new ih5(strN, z11, new ch5(ff1Var, Boolean.TRUE), 4));
                            list = list4;
                            i6 = i9;
                            uj6Var4 = uj6Var2;
                            it = it6;
                        } else {
                            uj6Var2 = uj6Var4;
                            list4 = list;
                        }
                        arrayList.add(new ih5(strN, z11, new ch5(ff1Var, Boolean.TRUE), 4));
                        list = list4;
                        i6 = i9;
                        uj6Var4 = uj6Var2;
                        it = it6;
                    }
                    uj6Var = uj6Var4;
                    list3 = list;
                    arrayList2 = new ArrayList(ye1.r(list2, 10));
                    i7 = 0;
                    for (Object obj : list2) {
                        i8 = i7 + 1;
                        if (i7 < 0) {
                            qz8.q();
                            throw null;
                        }
                        ff1 ff1Var4 = (ff1) obj;
                        String strN2 = j33.n(ff1Var4.a, "u_");
                        if (i7 == 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        arrayList2.add(new ih5(strN2, z7, new ch5(ff1Var4, Boolean.FALSE), 4));
                        i7 = i8;
                    }
                    objV = df1.V(df1.U(arrayList, arrayList2), new ih5("plus", false, null, 8));
                    ra3Var.k0(objV);
                } else {
                    uj6Var = uj6Var4;
                    objV = objO5;
                    list3 = list;
                }
                final List list6 = (List) objV;
                final List list7 = list3;
                final uj6 uj6Var5 = uj6Var;
                final v94 v94Var3 = v94Var;
                ra3Var2 = ra3Var;
                j49.a(null, i29.c(-668582955, new n93() { // from class: jh6
                    @Override // defpackage.n93
                    public final Object k(Object obj2, Object obj3) {
                        ra3 ra3Var3 = (ra3) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                            Object objO6 = ra3Var3.O();
                            if (objO6 == wk1.a) {
                                objO6 = new jb6(26);
                                ra3Var3.k0(objO6);
                            }
                            z83 z83Var3 = (z83) objO6;
                            b30 b30Var = ro3.V;
                            final List list8 = list6;
                            final long j3 = jB;
                            final int i18 = i17;
                            final List list9 = list7;
                            final List list10 = list2;
                            final n93 n93Var2 = n93Var;
                            final boolean z12 = z2;
                            final long j4 = j;
                            final boolean z13 = z3;
                            final dt7 dt7Var2 = dt7Var;
                            final z83 z83Var4 = z83Var;
                            final boolean z14 = z;
                            final x83 x83Var2 = x83Var;
                            final v94 v94Var4 = v94Var3;
                            final pg1 pg1Var2 = pg1Var;
                            ln4.b(uj6Var5, null, z83Var3, b30Var, "colorsViewMode", null, i29.c(413706866, new p93() { // from class: lh6
                                @Override // defpackage.p93
                                public final Object s(Object obj4, Object obj5, Object obj6, Object obj7) {
                                    xj1 xj1Var5 = m7a.Y;
                                    xj1 xj1Var6 = m7a.b0;
                                    xj1 xj1Var7 = m7a.Z;
                                    xj1 xj1Var8 = m7a.a0;
                                    uj6 uj6Var6 = (uj6) obj5;
                                    ra3 ra3Var4 = (ra3) obj6;
                                    int iIntValue3 = ((Integer) obj7).intValue();
                                    b30 b30Var2 = ro3.V;
                                    ((lk) obj4).getClass();
                                    uj6Var6.getClass();
                                    if ((iIntValue3 & 48) == 0) {
                                        iIntValue3 |= ra3Var4.d(uj6Var6.ordinal()) ? 32 : 16;
                                    }
                                    if (ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                        int iOrdinal = uj6Var6.ordinal();
                                        iu4 iu4Var2 = iu4.b;
                                        final long j5 = j3;
                                        final n93 n93Var3 = n93Var2;
                                        final boolean z15 = z12;
                                        final long j6 = j4;
                                        final boolean z16 = z13;
                                        final dt7 dt7Var3 = dt7Var2;
                                        final z83 z83Var5 = z83Var4;
                                        final boolean z17 = z14;
                                        final x83 x83Var3 = x83Var2;
                                        lo8 lo8Var4 = wk1.a;
                                        e04 e04Var2 = u64.M0;
                                        if (iOrdinal != 0) {
                                            final List list11 = list8;
                                            if (iOrdinal == 1) {
                                                ra3Var4.a0(-1859657451);
                                                lu4 lu4VarE = nt6.e(nt6.c(iu4Var2, 1.0f), st6.b);
                                                sn4 sn4VarD = o70.d(b30Var2, false);
                                                int iHashCode4 = Long.hashCode(ra3Var4.T);
                                                qk5 qk5VarL4 = ra3Var4.l();
                                                lu4 lu4VarD4 = x29.d(ra3Var4, lu4VarE);
                                                qk1.h.getClass();
                                                ra3Var4.e0();
                                                if (ra3Var4.S) {
                                                    ra3Var4.k(e04Var2);
                                                } else {
                                                    ra3Var4.n0();
                                                }
                                                t58.e(xj1Var8, ra3Var4, sn4VarD);
                                                t58.e(xj1Var7, ra3Var4, qk5VarL4);
                                                hi0.r(iHashCode4, ra3Var4, xj1Var6, ra3Var4);
                                                t58.e(xj1Var5, ra3Var4, lu4VarD4);
                                                List list12 = list9;
                                                boolean zH = ra3Var4.h(list12);
                                                List list13 = list10;
                                                boolean zH2 = zH | ra3Var4.h(list13) | ra3Var4.f(n93Var3);
                                                Object objO7 = ra3Var4.O();
                                                if (zH2 || objO7 == lo8Var4) {
                                                    objO7 = new nh6(list12, list13, n93Var3, 0);
                                                    ra3Var4.k0(objO7);
                                                }
                                                nh5.b(list11, i18, j5, (z83) objO7, i29.c(-1634156619, new o93() { // from class: oh6
                                                    @Override // defpackage.o93
                                                    public final Object h(Object obj8, Object obj9, Object obj10) {
                                                        int iIntValue4 = ((Integer) obj8).intValue();
                                                        ra3 ra3Var5 = (ra3) obj9;
                                                        int iIntValue5 = ((Integer) obj10).intValue();
                                                        if ((iIntValue5 & 6) == 0) {
                                                            iIntValue5 |= ra3Var5.d(iIntValue4) ? 4 : 2;
                                                        }
                                                        if (ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                            f1a.b(z15, j6, z16, dt7Var3, n93Var3, z83Var5, z17, x83Var3, (ih5) df1.I(iIntValue4, list11), ra3Var5);
                                                        } else {
                                                            ra3Var5.U();
                                                        }
                                                        return mm7.a;
                                                    }
                                                }, ra3Var4), ra3Var4, 24576);
                                                ra3Var4.p(true);
                                                ra3Var4.p(false);
                                            } else {
                                                if (iOrdinal != 2) {
                                                    throw j33.c(-1859655610, ra3Var4, false);
                                                }
                                                ra3Var4.a0(-1859644322);
                                                nh5.c(list11, j5, i29.c(-591452258, new o93() { // from class: gh6
                                                    @Override // defpackage.o93
                                                    public final Object h(Object obj8, Object obj9, Object obj10) {
                                                        ih5 ih5Var = (ih5) obj8;
                                                        ra3 ra3Var5 = (ra3) obj9;
                                                        int iIntValue4 = ((Integer) obj10).intValue();
                                                        ih5Var.getClass();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            iIntValue4 |= (iIntValue4 & 8) == 0 ? ra3Var5.f(ih5Var) : ra3Var5.h(ih5Var) ? 4 : 2;
                                                        }
                                                        if (ra3Var5.R(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                            f1a.b(z15, j6, z16, dt7Var3, n93Var3, z83Var5, z17, x83Var3, ih5Var, ra3Var5);
                                                        } else {
                                                            ra3Var5.U();
                                                        }
                                                        return mm7.a;
                                                    }
                                                }, ra3Var4), ra3Var4, 384);
                                                ra3Var4.p(false);
                                            }
                                        } else {
                                            ra3Var4.a0(-1859637547);
                                            lu4 lu4VarE2 = nt6.e(nt6.c(iu4Var2, 1.0f), st6.b);
                                            sn4 sn4VarD2 = o70.d(b30Var2, false);
                                            int iHashCode5 = Long.hashCode(ra3Var4.T);
                                            qk5 qk5VarL5 = ra3Var4.l();
                                            lu4 lu4VarD5 = x29.d(ra3Var4, lu4VarE2);
                                            qk1.h.getClass();
                                            ra3Var4.e0();
                                            if (ra3Var4.S) {
                                                ra3Var4.k(e04Var2);
                                            } else {
                                                ra3Var4.n0();
                                            }
                                            t58.e(xj1Var8, ra3Var4, sn4VarD2);
                                            t58.e(xj1Var7, ra3Var4, qk5VarL5);
                                            hi0.r(iHashCode5, ra3Var4, xj1Var6, ra3Var4);
                                            t58.e(xj1Var5, ra3Var4, lu4VarD5);
                                            xz2 xz2Var = nt6.c;
                                            a30 a30Var2 = ro3.f0;
                                            final pg1 pg1Var3 = pg1Var2;
                                            boolean zH3 = ra3Var4.h(pg1Var3) | ra3Var4.e(j6) | ra3Var4.g(z16) | ra3Var4.e(j5) | ra3Var4.g(z15) | ra3Var4.h(dt7Var3) | ra3Var4.f(n93Var3) | ra3Var4.f(z83Var5) | ra3Var4.g(z17) | ra3Var4.f(x83Var3);
                                            Object objO8 = ra3Var4.O();
                                            if (zH3 || objO8 == lo8Var4) {
                                                objO8 = new z83() { // from class: hh6
                                                    @Override // defpackage.z83
                                                    public final Object n(Object obj8) {
                                                        j94 j94Var = (j94) obj8;
                                                        j94Var.getClass();
                                                        pg1 pg1Var4 = pg1Var3;
                                                        List list14 = pg1Var4.g;
                                                        fb6 fb6Var = new fb6(21, (byte) 0);
                                                        int size2 = list14.size();
                                                        i5 i5Var = new i5(27, fb6Var, list14);
                                                        j5 j5Var = new j5(18, list14);
                                                        long j7 = j6;
                                                        boolean z18 = z16;
                                                        long j8 = j5;
                                                        boolean z19 = z15;
                                                        dt7 dt7Var4 = dt7Var3;
                                                        n93 n93Var4 = n93Var3;
                                                        j94Var.h(size2, i5Var, j5Var, new ij1(2039820996, true, new rh6(list14, j7, z18, pg1Var4, j8, z19, dt7Var4, n93Var4)));
                                                        List list15 = pg1Var4.h;
                                                        int i19 = 2;
                                                        if (list15.size() > 0) {
                                                            j94.g(j94Var, "user_divider", new ij1(944918458, true, new nd4(1, j8)), 2);
                                                        }
                                                        j94Var.h(list15.size(), new i5(28, new fb6(22, (byte) 0), list15), new j5(19, list15), new ij1(2039820996, true, new f81(list15, j7, z18, z19, dt7Var4, n93Var4, z83Var5, 1)));
                                                        j94.g(j94Var, "plus", new ij1(1826832501, true, new dh(z17, x83Var3, i19)), 2);
                                                        return mm7.a;
                                                    }
                                                };
                                                ra3Var4.k0(objO8);
                                            }
                                            s8a.b(xz2Var, v94Var4, null, i18.a, a30Var2, null, false, null, (z83) objO8, ra3Var4, 221190, 460);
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
                z6 = z8;
            }
            i4 = 0;
            objO4 = new fh6(z83Var2, uj6Var4, 0);
            ra3Var.k0(objO4);
            lu4 lu4VarK2 = ze9.k(w2a.c(lu4VarP, (x83) objO4, ra3Var), 8.0f, 0.0f, 2);
            String strC3 = p6a.c(uj6Var4.U, ra3Var);
            i07 i07Var2 = jn4.a;
            hd7 hd7Var2 = ((hn4) ra3Var.j(i07Var2)).b.h;
            long jB3 = ef1.b(0.7f, ((hn4) ra3Var.j(i07Var2)).a.f);
            i5 = i4;
            lo8 lo8Var4 = lo8Var;
            nc7.b(strC3, lu4VarK2, jB3, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, hd7Var2, ra3Var, 0, 24576, 114680);
            final v94 v94Var4 = v94Var;
            do4.e(z10, null, mn1.s, mn1.t, null, i29.c(438723310, new o93() { // from class: ih6
                @Override // defpackage.o93
                public final Object h(Object obj2, Object obj3, Object obj4) {
                    ra3 ra3Var3 = (ra3) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    ((nl) obj2).getClass();
                    if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                        lu4 lu4VarP2 = nt6.p(ln8.e(nt6.r(ze9.m(iu4.b, 0.0f, 0.0f, 16.0f, 0.0f, 11)), t86.a(100)), 2);
                        n93 n93Var2 = n93Var;
                        boolean zF4 = ra3Var3.f(n93Var2);
                        long j3 = j2;
                        boolean zE = zF4 | ra3Var3.e(j3);
                        gr1 gr1Var2 = gr1Var;
                        boolean zH = zE | ra3Var3.h(gr1Var2);
                        v94 v94Var5 = v94Var4;
                        boolean zF5 = zH | ra3Var3.f(v94Var5);
                        int i18 = iW;
                        boolean zD = zF5 | ra3Var3.d(i18);
                        Object objO6 = ra3Var3.O();
                        if (zD || objO6 == wk1.a) {
                            mh6 mh6Var = new mh6(n93Var2, j3, gr1Var2, v94Var5, iIntValue, i18, 0);
                            ra3Var3.k0(mh6Var);
                            objO6 = mh6Var;
                        }
                        lu4 lu4VarK3 = ze9.k(w2a.c(lu4VarP2, (x83) objO6, ra3Var3), 8.0f, 0.0f, 2);
                        String strC4 = p6a.c(R.string.edit_screen_btn_reset, ra3Var3);
                        i07 i07Var3 = jn4.a;
                        nc7.b(strC4, lu4VarK3, ((hn4) ra3Var3.j(i07Var3)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var3.j(i07Var3)).b.h, ra3Var3, 0, 24576, 114680);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 1572870, 18);
            ra3Var.p(true);
            list = pg1Var.g;
            list2 = pg1Var.h;
            zF = ra3Var.f(list) | ra3Var.f(list2);
            Object objO6 = ra3Var.O();
            if (zF) {
                arrayList = new ArrayList(ye1.r(list, 10));
                it = list.iterator();
                i6 = i5;
                while (it.hasNext()) {
                    next = it.next();
                    i9 = i6 + 1;
                    if (i6 < 0) {
                        qz8.q();
                        throw null;
                    }
                    ff1 ff1Var5 = (ff1) next;
                    Iterator it7 = it;
                    String strN3 = j33.n(ff1Var5.a, "d_");
                    if (i6 > 0) {
                        ff1 ff1Var6 = (ff1) list.get(i6);
                        ff1Var6.getClass();
                        uj6Var2 = uj6Var4;
                        sh5 sh5VarB2 = a99.b(ff1Var6.a, true);
                        ff1 ff1Var7 = (ff1) list.get(i6 - 1);
                        ff1Var7.getClass();
                        list4 = list;
                        if (sh5VarB2 != a99.b(ff1Var7.a, true)) {
                        }
                        arrayList.add(new ih5(strN3, z11, new ch5(ff1Var5, Boolean.TRUE), 4));
                        list = list4;
                        i6 = i9;
                        uj6Var4 = uj6Var2;
                        it = it7;
                    } else {
                        uj6Var2 = uj6Var4;
                        list4 = list;
                    }
                    arrayList.add(new ih5(strN3, z11, new ch5(ff1Var5, Boolean.TRUE), 4));
                    list = list4;
                    i6 = i9;
                    uj6Var4 = uj6Var2;
                    it = it7;
                }
                uj6Var = uj6Var4;
                list3 = list;
                arrayList2 = new ArrayList(ye1.r(list2, 10));
                i7 = 0;
                while (r1.hasNext()) {
                    i8 = i7 + 1;
                    if (i7 < 0) {
                        qz8.q();
                        throw null;
                    }
                    ff1 ff1Var8 = (ff1) obj;
                    String strN4 = j33.n(ff1Var8.a, "u_");
                    if (i7 == 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    arrayList2.add(new ih5(strN4, z7, new ch5(ff1Var8, Boolean.FALSE), 4));
                    i7 = i8;
                }
                objV = df1.V(df1.U(arrayList, arrayList2), new ih5("plus", false, null, 8));
                ra3Var.k0(objV);
            } else {
                arrayList = new ArrayList(ye1.r(list, 10));
                it = list.iterator();
                i6 = i5;
                while (it.hasNext()) {
                    next = it.next();
                    i9 = i6 + 1;
                    if (i6 < 0) {
                        qz8.q();
                        throw null;
                    }
                    ff1 ff1Var9 = (ff1) next;
                    Iterator it8 = it;
                    String strN5 = j33.n(ff1Var9.a, "d_");
                    if (i6 > 0) {
                        ff1 ff1Var10 = (ff1) list.get(i6);
                        ff1Var10.getClass();
                        uj6Var2 = uj6Var4;
                        sh5 sh5VarB3 = a99.b(ff1Var10.a, true);
                        ff1 ff1Var11 = (ff1) list.get(i6 - 1);
                        ff1Var11.getClass();
                        list4 = list;
                        if (sh5VarB3 != a99.b(ff1Var11.a, true)) {
                        }
                        arrayList.add(new ih5(strN5, z11, new ch5(ff1Var9, Boolean.TRUE), 4));
                        list = list4;
                        i6 = i9;
                        uj6Var4 = uj6Var2;
                        it = it8;
                    } else {
                        uj6Var2 = uj6Var4;
                        list4 = list;
                    }
                    arrayList.add(new ih5(strN5, z11, new ch5(ff1Var9, Boolean.TRUE), 4));
                    list = list4;
                    i6 = i9;
                    uj6Var4 = uj6Var2;
                    it = it8;
                }
                uj6Var = uj6Var4;
                list3 = list;
                arrayList2 = new ArrayList(ye1.r(list2, 10));
                i7 = 0;
                while (r1.hasNext()) {
                    i8 = i7 + 1;
                    if (i7 < 0) {
                        qz8.q();
                        throw null;
                    }
                    ff1 ff1Var12 = (ff1) obj;
                    String strN6 = j33.n(ff1Var12.a, "u_");
                    if (i7 == 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    arrayList2.add(new ih5(strN6, z7, new ch5(ff1Var12, Boolean.FALSE), 4));
                    i7 = i8;
                }
                objV = df1.V(df1.U(arrayList, arrayList2), new ih5("plus", false, null, 8));
                ra3Var.k0(objV);
            }
            final List list8 = (List) objV;
            final List list9 = list3;
            final uj6 uj6Var6 = uj6Var;
            final v94 v94Var5 = v94Var;
            ra3Var2 = ra3Var;
            j49.a(null, i29.c(-668582955, new n93() { // from class: jh6
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ra3 ra3Var3 = (ra3) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                        Object objO7 = ra3Var3.O();
                        if (objO7 == wk1.a) {
                            objO7 = new jb6(26);
                            ra3Var3.k0(objO7);
                        }
                        z83 z83Var3 = (z83) objO7;
                        b30 b30Var = ro3.V;
                        final List list10 = list8;
                        final long j3 = jB;
                        final int i18 = i17;
                        final List list11 = list9;
                        final List list12 = list2;
                        final n93 n93Var2 = n93Var;
                        final boolean z12 = z2;
                        final long j4 = j;
                        final boolean z13 = z3;
                        final dt7 dt7Var2 = dt7Var;
                        final z83 z83Var4 = z83Var;
                        final boolean z14 = z;
                        final x83 x83Var2 = x83Var;
                        final v94 v94Var6 = v94Var5;
                        final pg1 pg1Var2 = pg1Var;
                        ln4.b(uj6Var6, null, z83Var3, b30Var, "colorsViewMode", null, i29.c(413706866, new p93() { // from class: lh6
                            @Override // defpackage.p93
                            public final Object s(Object obj4, Object obj5, Object obj6, Object obj7) {
                                xj1 xj1Var5 = m7a.Y;
                                xj1 xj1Var6 = m7a.b0;
                                xj1 xj1Var7 = m7a.Z;
                                xj1 xj1Var8 = m7a.a0;
                                uj6 uj6Var7 = (uj6) obj5;
                                ra3 ra3Var4 = (ra3) obj6;
                                int iIntValue3 = ((Integer) obj7).intValue();
                                b30 b30Var2 = ro3.V;
                                ((lk) obj4).getClass();
                                uj6Var7.getClass();
                                if ((iIntValue3 & 48) == 0) {
                                    iIntValue3 |= ra3Var4.d(uj6Var7.ordinal()) ? 32 : 16;
                                }
                                if (ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                                    int iOrdinal = uj6Var7.ordinal();
                                    iu4 iu4Var2 = iu4.b;
                                    final long j5 = j3;
                                    final n93 n93Var3 = n93Var2;
                                    final boolean z15 = z12;
                                    final long j6 = j4;
                                    final boolean z16 = z13;
                                    final dt7 dt7Var3 = dt7Var2;
                                    final z83 z83Var5 = z83Var4;
                                    final boolean z17 = z14;
                                    final x83 x83Var3 = x83Var2;
                                    lo8 lo8Var5 = wk1.a;
                                    e04 e04Var2 = u64.M0;
                                    if (iOrdinal != 0) {
                                        final List list13 = list10;
                                        if (iOrdinal == 1) {
                                            ra3Var4.a0(-1859657451);
                                            lu4 lu4VarE = nt6.e(nt6.c(iu4Var2, 1.0f), st6.b);
                                            sn4 sn4VarD = o70.d(b30Var2, false);
                                            int iHashCode4 = Long.hashCode(ra3Var4.T);
                                            qk5 qk5VarL4 = ra3Var4.l();
                                            lu4 lu4VarD4 = x29.d(ra3Var4, lu4VarE);
                                            qk1.h.getClass();
                                            ra3Var4.e0();
                                            if (ra3Var4.S) {
                                                ra3Var4.k(e04Var2);
                                            } else {
                                                ra3Var4.n0();
                                            }
                                            t58.e(xj1Var8, ra3Var4, sn4VarD);
                                            t58.e(xj1Var7, ra3Var4, qk5VarL4);
                                            hi0.r(iHashCode4, ra3Var4, xj1Var6, ra3Var4);
                                            t58.e(xj1Var5, ra3Var4, lu4VarD4);
                                            List list14 = list11;
                                            boolean zH = ra3Var4.h(list14);
                                            List list15 = list12;
                                            boolean zH2 = zH | ra3Var4.h(list15) | ra3Var4.f(n93Var3);
                                            Object objO8 = ra3Var4.O();
                                            if (zH2 || objO8 == lo8Var5) {
                                                objO8 = new nh6(list14, list15, n93Var3, 0);
                                                ra3Var4.k0(objO8);
                                            }
                                            nh5.b(list13, i18, j5, (z83) objO8, i29.c(-1634156619, new o93() { // from class: oh6
                                                @Override // defpackage.o93
                                                public final Object h(Object obj8, Object obj9, Object obj10) {
                                                    int iIntValue4 = ((Integer) obj8).intValue();
                                                    ra3 ra3Var5 = (ra3) obj9;
                                                    int iIntValue5 = ((Integer) obj10).intValue();
                                                    if ((iIntValue5 & 6) == 0) {
                                                        iIntValue5 |= ra3Var5.d(iIntValue4) ? 4 : 2;
                                                    }
                                                    if (ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                        f1a.b(z15, j6, z16, dt7Var3, n93Var3, z83Var5, z17, x83Var3, (ih5) df1.I(iIntValue4, list13), ra3Var5);
                                                    } else {
                                                        ra3Var5.U();
                                                    }
                                                    return mm7.a;
                                                }
                                            }, ra3Var4), ra3Var4, 24576);
                                            ra3Var4.p(true);
                                            ra3Var4.p(false);
                                        } else {
                                            if (iOrdinal != 2) {
                                                throw j33.c(-1859655610, ra3Var4, false);
                                            }
                                            ra3Var4.a0(-1859644322);
                                            nh5.c(list13, j5, i29.c(-591452258, new o93() { // from class: gh6
                                                @Override // defpackage.o93
                                                public final Object h(Object obj8, Object obj9, Object obj10) {
                                                    ih5 ih5Var = (ih5) obj8;
                                                    ra3 ra3Var5 = (ra3) obj9;
                                                    int iIntValue4 = ((Integer) obj10).intValue();
                                                    ih5Var.getClass();
                                                    if ((iIntValue4 & 6) == 0) {
                                                        iIntValue4 |= (iIntValue4 & 8) == 0 ? ra3Var5.f(ih5Var) : ra3Var5.h(ih5Var) ? 4 : 2;
                                                    }
                                                    if (ra3Var5.R(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                        f1a.b(z15, j6, z16, dt7Var3, n93Var3, z83Var5, z17, x83Var3, ih5Var, ra3Var5);
                                                    } else {
                                                        ra3Var5.U();
                                                    }
                                                    return mm7.a;
                                                }
                                            }, ra3Var4), ra3Var4, 384);
                                            ra3Var4.p(false);
                                        }
                                    } else {
                                        ra3Var4.a0(-1859637547);
                                        lu4 lu4VarE2 = nt6.e(nt6.c(iu4Var2, 1.0f), st6.b);
                                        sn4 sn4VarD2 = o70.d(b30Var2, false);
                                        int iHashCode5 = Long.hashCode(ra3Var4.T);
                                        qk5 qk5VarL5 = ra3Var4.l();
                                        lu4 lu4VarD5 = x29.d(ra3Var4, lu4VarE2);
                                        qk1.h.getClass();
                                        ra3Var4.e0();
                                        if (ra3Var4.S) {
                                            ra3Var4.k(e04Var2);
                                        } else {
                                            ra3Var4.n0();
                                        }
                                        t58.e(xj1Var8, ra3Var4, sn4VarD2);
                                        t58.e(xj1Var7, ra3Var4, qk5VarL5);
                                        hi0.r(iHashCode5, ra3Var4, xj1Var6, ra3Var4);
                                        t58.e(xj1Var5, ra3Var4, lu4VarD5);
                                        xz2 xz2Var = nt6.c;
                                        a30 a30Var2 = ro3.f0;
                                        final pg1 pg1Var3 = pg1Var2;
                                        boolean zH3 = ra3Var4.h(pg1Var3) | ra3Var4.e(j6) | ra3Var4.g(z16) | ra3Var4.e(j5) | ra3Var4.g(z15) | ra3Var4.h(dt7Var3) | ra3Var4.f(n93Var3) | ra3Var4.f(z83Var5) | ra3Var4.g(z17) | ra3Var4.f(x83Var3);
                                        Object objO9 = ra3Var4.O();
                                        if (zH3 || objO9 == lo8Var5) {
                                            objO9 = new z83() { // from class: hh6
                                                @Override // defpackage.z83
                                                public final Object n(Object obj8) {
                                                    j94 j94Var = (j94) obj8;
                                                    j94Var.getClass();
                                                    pg1 pg1Var4 = pg1Var3;
                                                    List list16 = pg1Var4.g;
                                                    fb6 fb6Var = new fb6(21, (byte) 0);
                                                    int size2 = list16.size();
                                                    i5 i5Var = new i5(27, fb6Var, list16);
                                                    j5 j5Var = new j5(18, list16);
                                                    long j7 = j6;
                                                    boolean z18 = z16;
                                                    long j8 = j5;
                                                    boolean z19 = z15;
                                                    dt7 dt7Var4 = dt7Var3;
                                                    n93 n93Var4 = n93Var3;
                                                    j94Var.h(size2, i5Var, j5Var, new ij1(2039820996, true, new rh6(list16, j7, z18, pg1Var4, j8, z19, dt7Var4, n93Var4)));
                                                    List list17 = pg1Var4.h;
                                                    int i19 = 2;
                                                    if (list17.size() > 0) {
                                                        j94.g(j94Var, "user_divider", new ij1(944918458, true, new nd4(1, j8)), 2);
                                                    }
                                                    j94Var.h(list17.size(), new i5(28, new fb6(22, (byte) 0), list17), new j5(19, list17), new ij1(2039820996, true, new f81(list17, j7, z18, z19, dt7Var4, n93Var4, z83Var5, 1)));
                                                    j94.g(j94Var, "plus", new ij1(1826832501, true, new dh(z17, x83Var3, i19)), 2);
                                                    return mm7.a;
                                                }
                                            };
                                            ra3Var4.k0(objO9);
                                        }
                                        s8a.b(xz2Var, v94Var6, null, i18.a, a30Var2, null, false, null, (z83) objO9, ra3Var4, 221190, 460);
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
            z6 = z8;
        } else {
            ra3Var2.U();
            z6 = z5;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: kh6
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iJ = hv9.j(i | 1);
                    f1a.a(z, z2, pg1Var, j, z3, j2, n93Var, x83Var, z83Var, z6, (ra3) obj2, iJ, i2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(boolean z, long j, boolean z2, dt7 dt7Var, n93 n93Var, z83 z83Var, boolean z3, x83 x83Var, ih5 ih5Var, ra3 ra3Var) {
        boolean z4;
        ff1 ff1Var;
        ra3Var.a0(-1835024105);
        pd4 pd4VarB = null;
        Object obj = ih5Var != null ? ih5Var.d : null;
        ch5 ch5Var = obj instanceof ch5 ? (ch5) obj : null;
        iu4 iu4Var = iu4.b;
        if (ch5Var == null) {
            ra3Var.a0(-859170940);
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
            uf9.a(z3, x83Var, ra3Var, 0);
            uq1.s(ra3Var, true, false, false);
            return;
        }
        ra3Var.a0(-858948949);
        ra3Var.p(false);
        ff1 ff1Var2 = (ff1) ch5Var.U;
        boolean zBooleanValue = ((Boolean) ch5Var.V).booleanValue();
        boolean z5 = ff1Var2.a == j && z2 == zBooleanValue;
        Object objO = ra3Var.O();
        Object obj2 = wk1.a;
        if (objO == obj2) {
            objO = new gg1(2);
            ra3Var.k0(objO);
        }
        x83 x83Var2 = (x83) objO;
        boolean zH = ra3Var.h(dt7Var) | ra3Var.f(n93Var) | ra3Var.h(ff1Var2) | ra3Var.g(zBooleanValue);
        Object objO2 = ra3Var.O();
        if (zH || objO2 == obj2) {
            z4 = zBooleanValue;
            Object s7Var = new s7(6, dt7Var, n93Var, ff1Var2, z4);
            ff1Var = ff1Var2;
            ra3Var.k0(s7Var);
            objO2 = s7Var;
        } else {
            z4 = zBooleanValue;
            ff1Var = ff1Var2;
        }
        x83 x83Var3 = (x83) objO2;
        if (z4) {
            ra3Var.a0(-858350650);
        } else {
            ra3Var.a0(1773425027);
            boolean zF = ra3Var.f(z83Var) | ra3Var.h(ff1Var);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == obj2) {
                objO3 = new ga5(9, z83Var, ff1Var);
                ra3Var.k0(objO3);
            }
            pd4VarB = u89.b(null, (x83) objO3);
        }
        ra3Var.p(false);
        jf9.a(iu4Var, ff1Var, true, z, z5, x83Var2, x83Var3, pd4VarB, ra3Var, 197062, 0);
        ra3Var.p(false);
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.FullscreenExit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(5.0f, 16.0f);
        bj5Var.g(3.0f);
        bj5Var.o(3.0f);
        bj5Var.g(2.0f);
        bj5Var.o(-5.0f);
        bj5Var.h(5.0f, 14.0f);
        bj5Var.o(2.0f);
        bj5Var.c();
        bj5Var.j(8.0f, 8.0f);
        kq5.B(bj5Var, 5.0f, 8.0f, 2.0f, 5.0f);
        bj5Var.h(10.0f, 5.0f);
        j33.s(bj5Var, 8.0f, 5.0f, 3.0f);
        hi0.B(bj5Var, 14.0f, 19.0f, 2.0f, -3.0f);
        bj5Var.g(3.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(-5.0f);
        bj5Var.o(5.0f);
        bj5Var.c();
        bj5Var.j(16.0f, 8.0f);
        uq1.B(bj5Var, 16.0f, 5.0f, -2.0f, 5.0f);
        bj5Var.g(5.0f);
        bj5Var.h(19.0f, 8.0f);
        bj5Var.g(-3.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
