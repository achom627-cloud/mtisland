package defpackage;

import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lq6 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ lq6(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        boolean z;
        Object obj4;
        boolean z2;
        String strC;
        int i = this.U;
        lr2 lr2Var = lr2.U;
        int i2 = 4;
        Object obj5 = wk1.a;
        mm7 mm7Var = mm7.a;
        Object obj6 = this.V;
        final int i3 = 0;
        switch (i) {
            case 0:
                String str = (String) obj6;
                wg7 wg7Var = (wg7) obj;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ra3Var.f(wg7Var) : ra3Var.h(wg7Var) ? 4 : 2;
                }
                if (ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ug7.b(wg7Var, str, null, 0.0f, null, 0L, 0L, i29.c(660974002, new ah3(str, 3, (byte) 0), ra3Var), ra3Var, iIntValue & 14);
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 1:
                vn4 vn4Var = (vn4) obj;
                nn4 nn4Var = (nn4) obj2;
                in1 in1Var = (in1) obj3;
                vn4Var.getClass();
                nn4Var.getClass();
                tl5 tl5VarE = nn4Var.e(in1.a(in1Var.a, 0, Integer.MAX_VALUE, 0, 0, 12));
                ((int[]) obj6)[0] = tl5VarE.U;
                long j = in1Var.a;
                return vn4Var.p0(in1.d(j) ? in1.h(j) : tl5VarE.U, tl5VarE.V, lr2Var, new d0(tl5VarE, 22));
            case 2:
                rb7 rb7Var = (rb7) obj6;
                lu4 lu4Var = (lu4) obj;
                ra3 ra3Var2 = (ra3) obj2;
                ((Integer) obj3).getClass();
                ra3Var2.a0(1980580247);
                dc2 dc2Var = (dc2) ra3Var2.j(ol1.h);
                Object objO = ra3Var2.O();
                Object obj7 = objO;
                if (objO == obj5) {
                    Object objK = a5a.k(new tx3(0L));
                    ra3Var2.k0(objK);
                    obj7 = objK;
                }
                oy4 oy4Var = (oy4) obj7;
                boolean zH = ra3Var2.h(rb7Var);
                Object objO2 = ra3Var2.O();
                Object obj8 = objO2;
                if (zH || objO2 == obj5) {
                    Object ga5Var = new ga5(25, rb7Var, oy4Var);
                    ra3Var2.k0(ga5Var);
                    obj8 = ga5Var;
                }
                x83 x83Var = (x83) obj8;
                boolean zF = ra3Var2.f(dc2Var);
                Object objO3 = ra3Var2.O();
                if (zF || objO3 == obj5) {
                    z = false;
                    Object ub7Var = new ub7(dc2Var, oy4Var, false ? 1 : 0);
                    ra3Var2.k0(ub7Var);
                    obj4 = ub7Var;
                } else {
                    z = false;
                    obj4 = objO3;
                }
                em emVar = kk6.a;
                lu4 lu4VarA = x29.a(lu4Var, new dw5(1, x83Var, (z83) obj4));
                ra3Var2.p(z);
                return lu4VarA;
            case 3:
                wd7 wd7Var = (wd7) obj6;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    String strC2 = p6a.c(wd7Var.a, ra3Var3);
                    lu4 lu4VarM = ze9.m(iu4.b, 8.0f, 14.0f, 0.0f, 7.0f, 4);
                    i07 i07Var = jn4.a;
                    nc7.b(strC2, lu4VarM, ((hn4) ra3Var3.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var3.j(i07Var)).b.i, ra3Var3, 0, 0, 131064);
                } else {
                    ra3Var3.U();
                }
                return mm7Var;
            case 4:
                ne7 ne7Var = (ne7) obj6;
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    lu4 lu4VarE = ln8.e(ze9.m(iu4.b, 0.0f, 0.0f, 16.0f, 0.0f, 11), t86.a(100));
                    boolean zH2 = ra3Var4.h(ne7Var);
                    Object objO4 = ra3Var4.O();
                    if (zH2 || objO4 == obj5) {
                        objO4 = new gc7(3, ne7Var);
                        ra3Var4.k0(objO4);
                    }
                    lu4 lu4VarK = ze9.k(w2a.c(lu4VarE, (x83) objO4, ra3Var4), 8.0f, 0.0f, 2);
                    String strC3 = p6a.c(R.string.edit_screen_btn_reset, ra3Var4);
                    i07 i07Var2 = jn4.a;
                    nc7.b(strC3, lu4VarK, ((hn4) ra3Var4.j(i07Var2)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var4.j(i07Var2)).b.h, ra3Var4, 0, 0, 131064);
                } else {
                    ra3Var4.U();
                }
                return mm7Var;
            case 5:
                uf7 uf7Var = (uf7) obj6;
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var5.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    boolean zH3 = ra3Var5.h(uf7Var);
                    Object objO5 = ra3Var5.O();
                    if (zH3 || objO5 == obj5) {
                        objO5 = new y97(i2, uf7Var);
                        ra3Var5.k0(objO5);
                    }
                    v1a.a(R.string.tips_hide, true, false, (z83) objO5, ra3Var5, 432);
                } else {
                    ra3Var5.U();
                }
                return mm7Var;
            case 6:
                float f = 1.0f;
                vf7 vf7Var = (vf7) obj6;
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (ra3Var6.R(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    lu4 lu4VarE2 = ln8.e(ze9.m(iu4.b, 4.0f, 0.0f, 0.0f, 0.0f, 14), t86.a(100));
                    boolean zH4 = ra3Var6.h(vf7Var);
                    Object objO6 = ra3Var6.O();
                    if (zH4 || objO6 == obj5) {
                        objO6 = new gc7(4, vf7Var);
                        ra3Var6.k0(objO6);
                    }
                    lu4 lu4VarK2 = ze9.k(w2a.c(lu4VarE2, (x83) objO6, ra3Var6), 8.0f, 0.0f, 2);
                    String strC4 = p6a.c(vf7Var.b, ra3Var6);
                    i07 i07Var3 = jn4.a;
                    hd7 hd7Var = ((hn4) ra3Var6.j(i07Var3)).b.h;
                    long j2 = ((hn4) ra3Var6.j(i07Var3)).a.f;
                    if (vf7Var.d) {
                        f = 0.7f;
                    }
                    nc7.b(strC4, lu4VarK2, ef1.b(f, j2), null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, hd7Var, ra3Var6, 0, 24576, 114680);
                } else {
                    ra3Var6.U();
                }
                return mm7Var;
            case 7:
                px3 px3Var = (px3) obj6;
                vn4 vn4Var2 = (vn4) obj;
                nn4 nn4Var2 = (nn4) obj2;
                vn4Var2.getClass();
                nn4Var2.getClass();
                int i4 = px3Var.c - px3Var.a;
                if (i4 < 0) {
                    i4 = 0;
                }
                int i5 = px3Var.d - px3Var.b;
                if (i5 < 0) {
                    i5 = 0;
                }
                if (!((i4 >= 0) & (i5 >= 0))) {
                    xv3.a("width and height must be >= 0");
                }
                tl5 tl5VarE2 = nn4Var2.e(jn1.h(i4, i4, i5, i5));
                return vn4Var2.p0(tl5VarE2.U, tl5VarE2.V, lr2Var, new d0(tl5VarE2, 26));
            case 8:
                int iIntValue6 = ((Integer) obj).intValue();
                ra3 ra3Var7 = (ra3) obj2;
                ((Integer) obj3).getClass();
                ra3Var7.a0(-199686573);
                Integer num = ((dh6) ((List) obj6).get(iIntValue6)).c;
                if (num == null) {
                    ra3Var7.a0(-332950796);
                    z2 = false;
                    ra3Var7.p(false);
                    strC = null;
                } else {
                    z2 = false;
                    ra3Var7.a0(-332950795);
                    strC = p6a.c(num.intValue(), ra3Var7);
                    ra3Var7.p(false);
                }
                if (strC == null) {
                    strC = String.valueOf(iIntValue6);
                }
                ra3Var7.p(z2);
                return strC;
            default:
                xj1 xj1Var = m7a.Y;
                xj1 xj1Var2 = m7a.b0;
                xj1 xj1Var3 = m7a.Z;
                xj1 xj1Var4 = m7a.a0;
                final en7 en7Var = (en7) obj6;
                ra3 ra3Var8 = (ra3) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (ra3Var8.R(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    iu4 iu4Var = iu4.b;
                    lu4 lu4VarK3 = ze9.k(nt6.c(nt6.p(iu4Var, 3), 1.0f), 16.0f, 0.0f, 2);
                    iu4 iu4Var2 = iu4Var;
                    long j3 = ((hn4) ra3Var8.j(jn4.a)).a.H;
                    float f2 = st6.d;
                    lu4 lu4VarE3 = ln8.e(r48.d(lu4VarK3, j3, t86.b(f2)), t86.b(f2));
                    boolean zH5 = ra3Var8.h(en7Var);
                    Object objO7 = ra3Var8.O();
                    Object obj9 = objO7;
                    if (zH5 || objO7 == obj5) {
                        Object obj10 = new x83() { // from class: an7
                            @Override // defpackage.x83
                            public final Object c() {
                                int i6 = i3;
                                mm7 mm7Var2 = mm7.a;
                                en7 en7Var2 = en7Var;
                                switch (i6) {
                                    case 0:
                                        xq7.I(en7Var2, new dn7(en7Var2, null, 0));
                                        break;
                                    default:
                                        xq7.I(en7Var2, new dn7(en7Var2, null, 0));
                                        break;
                                }
                                return mm7Var2;
                            }
                        };
                        ra3Var8.k0(obj10);
                        obj9 = obj10;
                    }
                    lu4 lu4VarI = ze9.i(u58.b(lu4VarE3, false, null, null, (x83) obj9, 15), 16.0f);
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var8, 0);
                    int iHashCode = Long.hashCode(ra3Var8.T);
                    qk5 qk5VarL = ra3Var8.l();
                    lu4 lu4VarD = x29.d(ra3Var8, lu4VarI);
                    qk1.h.getClass();
                    ra3Var8.e0();
                    boolean z3 = ra3Var8.S;
                    x83 x83Var2 = u64.M0;
                    if (z3) {
                        ra3Var8.k(x83Var2);
                    } else {
                        ra3Var8.n0();
                    }
                    t58.e(xj1Var4, ra3Var8, hh1VarA);
                    t58.e(xj1Var3, ra3Var8, qk5VarL);
                    t58.e(xj1Var2, ra3Var8, Integer.valueOf(iHashCode));
                    t58.d(ra3Var8);
                    t58.e(xj1Var, ra3Var8, lu4VarD);
                    ra3Var8.a0(289086862);
                    ArrayList arrayListX = df1.x(cn7.a, 2);
                    int size = arrayListX.size();
                    int i6 = 0;
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj11 = arrayListX.get(i7);
                        int i8 = i7 + 1;
                        int i9 = i6 + 1;
                        if (i6 < 0) {
                            qz8.q();
                            throw null;
                        }
                        List list = (List) obj11;
                        ArrayList arrayList = arrayListX;
                        iu4 iu4Var3 = iu4Var2;
                        int i10 = size;
                        lu4 lu4VarM2 = ze9.m(nt6.c(nt6.p(iu4Var3, 3), 1.0f), 0.0f, i6 == 0 ? 0.0f : cn7.b, 0.0f, 0.0f, 13);
                        f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var8, 0);
                        int iHashCode2 = Long.hashCode(ra3Var8.T);
                        qk5 qk5VarL2 = ra3Var8.l();
                        lu4 lu4VarD2 = x29.d(ra3Var8, lu4VarM2);
                        qk1.h.getClass();
                        ra3Var8.e0();
                        if (ra3Var8.S) {
                            ra3Var8.k(x83Var2);
                        } else {
                            ra3Var8.n0();
                        }
                        t58.e(xj1Var4, ra3Var8, f96VarA);
                        t58.e(xj1Var3, ra3Var8, qk5VarL2);
                        t58.e(xj1Var2, ra3Var8, Integer.valueOf(iHashCode2));
                        t58.d(ra3Var8);
                        t58.e(xj1Var, ra3Var8, lu4VarD2);
                        boolean zH6 = ra3Var8.h(en7Var);
                        Object objO8 = ra3Var8.O();
                        Object obj12 = objO8;
                        if (zH6 || objO8 == obj5) {
                            final int i11 = 1;
                            Object obj13 = new x83() { // from class: an7
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i12 = i11;
                                    mm7 mm7Var2 = mm7.a;
                                    en7 en7Var2 = en7Var;
                                    switch (i12) {
                                        case 0:
                                            xq7.I(en7Var2, new dn7(en7Var2, null, 0));
                                            break;
                                        default:
                                            xq7.I(en7Var2, new dn7(en7Var2, null, 0));
                                            break;
                                    }
                                    return mm7Var2;
                                }
                            };
                            ra3Var8.k0(obj13);
                            obj12 = obj13;
                        }
                        x83 x83Var3 = (x83) obj12;
                        cn7.a(ze9.m(g96.b(iu4Var3, 1.0f), 0.0f, 0.0f, 8.0f, 0.0f, 11), (pu5) list.get(0), x83Var3, ra3Var8, 0);
                        pu5 pu5Var = (pu5) df1.I(1, list);
                        if (pu5Var != null) {
                            ra3Var8.a0(-459397268);
                            cn7.a(g96.b(iu4Var3, 1.0f), pu5Var, x83Var3, ra3Var8, 0);
                            ra3Var8.p(false);
                        } else {
                            ra3Var8.a0(-459394289);
                            h5a.b(ra3Var8, g96.b(iu4Var3, 1.0f));
                            ra3Var8.p(false);
                        }
                        ra3Var8.p(true);
                        arrayListX = arrayList;
                        iu4Var2 = iu4Var3;
                        size = i10;
                        i3 = 0;
                        i6 = i9;
                        i7 = i8;
                    }
                    ra3Var8.p(i3);
                    ra3Var8.p(true);
                } else {
                    ra3Var8.U();
                }
                return mm7Var;
        }
    }
}
