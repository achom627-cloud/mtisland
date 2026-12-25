package defpackage;

import android.content.res.Resources;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v25 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ v25(tw6 tw6Var, List list, long j, vw6 vw6Var, ij1 ij1Var) {
        this.U = 2;
        this.W = tw6Var;
        this.X = list;
        this.V = j;
        this.Y = vw6Var;
        this.Z = ij1Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        Object obj4;
        mm7 mm7Var;
        ArrayList arrayList;
        int i = this.U;
        e04 e04Var = u64.M0;
        lo8 lo8Var = wk1.a;
        final long j = this.V;
        iu4 iu4Var = iu4.b;
        mm7 mm7Var2 = mm7.a;
        Object obj5 = this.Z;
        Object obj6 = this.Y;
        Object obj7 = this.X;
        Object obj8 = this.W;
        switch (i) {
            case 0:
                dc2 dc2Var = (dc2) obj8;
                w25 w25Var = (w25) obj7;
                hd7 hd7Var = (hd7) obj6;
                Resources resources = (Resources) obj5;
                u70 u70Var = (u70) obj;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                u70Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ra3Var.f(u70Var) ? 4 : 2;
                }
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ra3Var.U();
                    return mm7Var2;
                }
                long jA = dc2Var.A(u70Var.c() * 0.475f);
                long jA2 = dc2Var.A(u70Var.c() * 0.34f);
                float fC = u70Var.c() * 0.035f;
                lu4 lu4VarK = ze9.k(nt6.c, u70Var.c() * 0.1f, 0.0f, 2);
                hh1 hh1VarA = gh1.a(i18.d, ro3.i0, ra3Var, 54);
                int iHashCode = Long.hashCode(ra3Var.T);
                qk5 qk5VarL = ra3Var.l();
                lu4 lu4VarD = x29.d(ra3Var, lu4VarK);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, hh1VarA);
                t58.e(m7a.Z, ra3Var, qk5VarL);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD);
                String str = w25Var.a;
                lu4 lu4VarE = bd9.e(nt6.p(nt6.c(iu4Var, 1.0f), 1), 0.0f, fC, 1);
                hd7 hd7VarI = f9a.i(hd7Var, jA);
                n63 n63Var = n63.d0;
                hd7 hd7VarA = hd7.a(hd7VarI, 0L, 0L, n63Var, null, 0L, 0L, null, null, 0, 16777211);
                jaa.a(jA);
                vv vvVar = new vv(jaa.g(kd7.c(jA) * 0.5f, jA & 1095216660480L), jA, jaa.e(0.5d));
                z87 z87Var = new z87(3);
                long j2 = this.V;
                nc7.b(str, lu4VarE, j2, vvVar, 0L, null, null, 0L, z87Var, 0L, 0, false, 1, 0, hd7VarA, ra3Var, 0, 27648, 105456);
                resources.getClass();
                String string = resources.getString(w25Var.b);
                string.getClass();
                String string2 = r27.Z(r27.V(string, '/')).toString();
                lu4 lu4VarE2 = bd9.e(nt6.p(nt6.c(iu4Var, 1.0f), 1), 0.0f, -fC, 1);
                hd7 hd7VarA2 = hd7.a(f9a.i(hd7Var, jA2), 0L, 0L, n63Var, null, 0L, 0L, null, null, 0, 16777211);
                jaa.a(jA2);
                nc7.b(string2, lu4VarE2, j2, new vv(jaa.g(kd7.c(jA2) * 0.5f, jA2 & 1095216660480L), jA2, jaa.e(0.5d)), 0L, null, null, 0L, new z87(3), 0L, 0, false, 1, 0, hd7VarA2, ra3Var, 0, 27648, 105456);
                ra3Var.p(true);
                return mm7Var2;
            case 1:
                ug5 ug5Var = (ug5) obj8;
                oy4 oy4Var = (oy4) obj7;
                final List list = (List) obj6;
                final ij1 ij1Var = (ij1) obj5;
                u70 u70Var2 = (u70) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                u70Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var2.f(u70Var2) ? 4 : 2;
                }
                if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    float f = nh5.a;
                    float f2 = f * 0.3f;
                    float f3 = nh5.b + f2;
                    ch2 ch2Var = new ch2((u70Var2.d() - f3) - f);
                    ch2 ch2Var2 = new ch2(0.0f);
                    if (ch2Var.compareTo(ch2Var2) < 0) {
                        ch2Var = ch2Var2;
                    }
                    lu4 lu4VarE3 = x79.e(nt6.c, 0.0f, f2, 0.0f, ra3Var2, 11);
                    yf5 yf5Var = new yf5(f);
                    float f4 = nh5.c;
                    wf5 wf5VarD = ze9.d(f3, 0.0f, ch2Var.U, 0.0f, 10);
                    a30 a30Var = ro3.f0;
                    xv6 xv6VarD = f89.d(ug5Var, new og5(8), ra3Var2, 196608, 28);
                    boolean zF = ra3Var2.f(oy4Var);
                    Object objO = ra3Var2.O();
                    if (zF || objO == lo8Var) {
                        objO = new sh(oy4Var, 19);
                        ra3Var2.k0(objO);
                    }
                    g89.d(ug5Var, lu4VarE3, wf5VarD, yf5Var, f4, a30Var, xv6VarD, false, (z83) objO, null, null, null, i29.c(-137003392, new p93() { // from class: mh5
                        @Override // defpackage.p93
                        public final Object s(Object obj9, Object obj10, Object obj11, Object obj12) {
                            int i2;
                            int i3;
                            float f5;
                            Integer num = (Integer) obj10;
                            int iIntValue3 = num.intValue();
                            ra3 ra3Var3 = (ra3) obj11;
                            int iIntValue4 = ((Integer) obj12).intValue();
                            ((mg5) obj9).getClass();
                            if ((iIntValue4 & 48) == 0) {
                                iIntValue4 |= ra3Var3.d(iIntValue3) ? 32 : 16;
                            }
                            if (ra3Var3.R(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                                List list2 = list;
                                ih5 ih5Var = (ih5) df1.I(iIntValue3, list2);
                                boolean z = ih5Var != null && ih5Var.b;
                                if (list2.isEmpty()) {
                                    i2 = 0;
                                } else {
                                    Iterator it = list2.iterator();
                                    i2 = 0;
                                    while (it.hasNext()) {
                                        if (((ih5) it.next()).b && (i2 = i2 + 1) < 0) {
                                            qz8.p();
                                            throw null;
                                        }
                                    }
                                }
                                if (i2 == 0) {
                                    f5 = 0.0f;
                                } else {
                                    int size = list2.size() - 1;
                                    if (iIntValue3 > size) {
                                        iIntValue3 = size;
                                    }
                                    Iterable ox3Var = new ox3(0, iIntValue3, 1);
                                    if ((ox3Var instanceof Collection) && ((Collection) ox3Var).isEmpty()) {
                                        i3 = 0;
                                    } else {
                                        Iterator it2 = ox3Var.iterator();
                                        i3 = 0;
                                        while (((nx3) it2).X) {
                                            if (((ih5) list2.get(((m91) it2).nextInt())).b && (i3 = i3 + 1) < 0) {
                                                qz8.p();
                                                throw null;
                                            }
                                        }
                                    }
                                    f5 = (i3 - (i2 / 2.0f)) * dj6.k;
                                }
                                lu4 lu4VarN = nt6.n(bd9.e(iu4.b, f5, 0.0f, 2), nh5.a);
                                boolean zG = ra3Var3.g(z);
                                long j3 = j;
                                boolean zE = zG | ra3Var3.e(j3);
                                Object objO2 = ra3Var3.O();
                                if (zE || objO2 == wk1.a) {
                                    objO2 = new i41(15, j3, z);
                                    ra3Var3.k0(objO2);
                                }
                                lu4 lu4VarB = d79.b(lu4VarN, (z83) objO2);
                                sn4 sn4VarD = o70.d(ro3.Z, false);
                                int iHashCode2 = Long.hashCode(ra3Var3.T);
                                qk5 qk5VarL2 = ra3Var3.l();
                                lu4 lu4VarD2 = x29.d(ra3Var3, lu4VarB);
                                qk1.h.getClass();
                                ra3Var3.e0();
                                if (ra3Var3.S) {
                                    ra3Var3.k(u64.M0);
                                } else {
                                    ra3Var3.n0();
                                }
                                t58.e(m7a.a0, ra3Var3, sn4VarD);
                                t58.e(m7a.Z, ra3Var3, qk5VarL2);
                                t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode2));
                                t58.d(ra3Var3);
                                t58.e(m7a.Y, ra3Var3, lu4VarD2);
                                ij1Var.h(num, ra3Var3, Integer.valueOf((iIntValue4 >> 3) & 14));
                                ra3Var3.p(true);
                            } else {
                                ra3Var3.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var2), ra3Var2, 1769472, 24576, 15120);
                } else {
                    ra3Var2.U();
                }
                return mm7Var2;
            default:
                xj1 xj1Var = m7a.Y;
                xj1 xj1Var2 = m7a.b0;
                xj1 xj1Var3 = m7a.Z;
                xj1 xj1Var4 = m7a.a0;
                tw6 tw6Var = (tw6) obj8;
                List list2 = (List) obj7;
                vw6 vw6Var = (vw6) obj6;
                final ij1 ij1Var2 = (ij1) obj5;
                u70 u70Var3 = (u70) obj;
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                u70Var3.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ra3Var3.f(u70Var3) ? 4 : 2;
                }
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    ra3Var3.U();
                    return mm7Var2;
                }
                float fD = u70Var3.d();
                float f5 = nh5.e;
                float f6 = nh5.d;
                int i2 = (int) ((fD + f5) / (f6 + f5));
                if (i2 < 1) {
                    i2 = 1;
                }
                float fD2 = i2 > 1 ? (u70Var3.d() - (f6 * i2)) / (i2 - 1) : 0.0f;
                pd4 pd4VarG = qz8.g();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = qz8.h(tw6Var).iterator();
                mm7 mm7Var3 = mm7Var2;
                ArrayList arrayList3 = arrayList2;
                while (((nx3) it).X) {
                    int iNextInt = ((m91) it).nextInt();
                    if (!((ih5) tw6Var.get(iNextInt)).b || arrayList3.isEmpty()) {
                        arrayList = arrayList3;
                    } else {
                        pd4VarG.add(arrayList3);
                        arrayList = new ArrayList();
                    }
                    vw6 vw6Var2 = vw6Var;
                    arrayList.add(Integer.valueOf(iNextInt));
                    arrayList3 = arrayList;
                    vw6Var = vw6Var2;
                }
                ArrayList arrayList4 = arrayList3;
                vw6 vw6Var3 = vw6Var;
                if (!arrayList4.isEmpty()) {
                    pd4VarG.add(arrayList4);
                }
                pd4 pd4VarF = qz8.f(pd4VarG);
                Object objO2 = ra3Var3.O();
                if (objO2 == lo8Var) {
                    ArrayList arrayList5 = new ArrayList(ye1.r(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList5.add(((ih5) it2.next()).a);
                    }
                    objO2 = df1.r0(arrayList5);
                    ra3Var3.k0(objO2);
                }
                Set set = (Set) objO2;
                lo8 lo8Var2 = lo8Var;
                lu4 lu4VarA = rv4.a(iu4Var, u2a.e(0.8f, 400.0f, null, 4), 2);
                tw6 tw6Var2 = tw6Var;
                hh1 hh1VarA2 = gh1.a(new ls(nh5.f, true, new ev2(2)), ro3.h0, ra3Var3, 6);
                int iHashCode2 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL2 = ra3Var3.l();
                lu4 lu4VarD2 = x29.d(ra3Var3, lu4VarA);
                qk1.h.getClass();
                ra3Var3.e0();
                if (ra3Var3.S) {
                    ra3Var3.k(e04Var);
                } else {
                    ra3Var3.n0();
                }
                t58.e(xj1Var4, ra3Var3, hh1VarA2);
                t58.e(xj1Var3, ra3Var3, qk5VarL2);
                t58.e(xj1Var2, ra3Var3, Integer.valueOf(iHashCode2));
                t58.d(ra3Var3);
                t58.e(xj1Var, ra3Var3, lu4VarD2);
                ra3Var3.a0(1848551480);
                ListIterator listIterator = pd4VarF.listIterator(0);
                int i3 = 0;
                while (true) {
                    hk3 hk3Var = (hk3) listIterator;
                    if (!hk3Var.hasNext()) {
                        mm7 mm7Var4 = mm7Var3;
                        ra3Var3.p(false);
                        ra3Var3.p(true);
                        return mm7Var4;
                    }
                    Object next = hk3Var.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        qz8.q();
                        throw null;
                    }
                    List list3 = (List) next;
                    if (i3 > 0) {
                        ra3Var3.a0(-1136351305);
                        lu4 lu4VarK2 = ze9.k(nt6.c(iu4Var, 1.0f), 0.0f, nh5.g, 1);
                        sn4 sn4VarD = o70.d(ro3.Z, false);
                        int iHashCode3 = Long.hashCode(ra3Var3.T);
                        qk5 qk5VarL3 = ra3Var3.l();
                        lu4 lu4VarD3 = x29.d(ra3Var3, lu4VarK2);
                        qk1.h.getClass();
                        ra3Var3.e0();
                        if (ra3Var3.S) {
                            ra3Var3.k(e04Var);
                        } else {
                            ra3Var3.n0();
                        }
                        t58.e(xj1Var4, ra3Var3, sn4VarD);
                        t58.e(xj1Var3, ra3Var3, qk5VarL3);
                        t58.e(xj1Var2, ra3Var3, Integer.valueOf(iHashCode3));
                        t58.d(ra3Var3);
                        t58.e(xj1Var, ra3Var3, lu4VarD3);
                        int i5 = st6.a;
                        o70.a(r48.d(nt6.e(nt6.n(iu4Var, 38.4f), 2.0f), j, t86.a), ra3Var3, 0);
                        ra3Var3.p(true);
                        ra3Var3.p(false);
                    } else {
                        ra3Var3.a0(-866634106);
                        ra3Var3.p(false);
                    }
                    ra3Var3.a0(1848571709);
                    ArrayList arrayListX = df1.x(list3, i2);
                    int size = arrayListX.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj9 = arrayListX.get(i6);
                        int i7 = i6 + 1;
                        List list4 = (List) obj9;
                        ArrayList arrayList6 = arrayListX;
                        f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var3, 0);
                        int i8 = i2;
                        int iHashCode4 = Long.hashCode(ra3Var3.T);
                        qk5 qk5VarL4 = ra3Var3.l();
                        lu4 lu4VarD4 = x29.d(ra3Var3, iu4Var);
                        qk1.h.getClass();
                        ra3Var3.e0();
                        int i9 = size;
                        if (ra3Var3.S) {
                            ra3Var3.k(e04Var);
                        } else {
                            ra3Var3.n0();
                        }
                        t58.e(xj1Var4, ra3Var3, f96VarA);
                        t58.e(xj1Var3, ra3Var3, qk5VarL4);
                        t58.e(xj1Var2, ra3Var3, Integer.valueOf(iHashCode4));
                        t58.d(ra3Var3);
                        t58.e(xj1Var, ra3Var3, lu4VarD4);
                        ra3Var3.a0(1794172497);
                        Iterator it3 = list4.iterator();
                        final int i10 = 0;
                        while (it3.hasNext()) {
                            Object next2 = it3.next();
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                qz8.q();
                                throw null;
                            }
                            tw6 tw6Var3 = tw6Var2;
                            final ih5 ih5Var = (ih5) tw6Var3.get(((Number) next2).intValue());
                            String str2 = ih5Var.a;
                            xj1 xj1Var5 = xj1Var;
                            ra3Var3.Y(-1152793437, str2);
                            Object objO3 = ra3Var3.O();
                            xj1 xj1Var6 = xj1Var2;
                            lo8 lo8Var3 = lo8Var2;
                            if (objO3 == lo8Var3) {
                                sy4 sy4Var = new sy4(Boolean.valueOf(set.contains(str2)));
                                sy4Var.d.setValue(Boolean.TRUE);
                                ra3Var3.k0(sy4Var);
                                obj4 = sy4Var;
                            } else {
                                obj4 = objO3;
                            }
                            sy4 sy4Var2 = (sy4) obj4;
                            boolean zD = oz3.d(vw6Var3.get(str2), Boolean.TRUE);
                            sy4Var2.d.setValue(Boolean.valueOf(!zD));
                            ji5 ji5Var = sy4Var2.c;
                            if (!zD || !oz3.d(ji5Var.getValue(), sy4Var2.d.getValue()) || ((Boolean) ((ji5) sy4Var2.b).getValue()).booleanValue() || ((Boolean) ji5Var.getValue()).booleanValue()) {
                                tw6Var2 = tw6Var3;
                                mm7Var = mm7Var3;
                                ra3Var3.a0(-1376098553);
                                ra3Var3.p(false);
                            } else {
                                ra3Var3.a0(-1152774885);
                                boolean zH = ra3Var3.h(str2);
                                Object objO4 = ra3Var3.O();
                                if (zH || objO4 == lo8Var3) {
                                    tw6Var2 = tw6Var3;
                                    objO4 = new wc3(tw6Var2, vw6Var3, str2, (rp1) null, 9);
                                    ra3Var3.k0(objO4);
                                } else {
                                    tw6Var2 = tw6Var3;
                                }
                                mm7Var = mm7Var3;
                                f79.c((n93) objO4, ra3Var3, mm7Var);
                                ra3Var3.p(false);
                            }
                            final float f7 = fD2;
                            nh5.a(sy4Var2, i29.c(585680044, new n93() { // from class: lh5
                                @Override // defpackage.n93
                                public final Object k(Object obj10, Object obj11) {
                                    ra3 ra3Var4 = (ra3) obj10;
                                    int iIntValue4 = ((Integer) obj11).intValue();
                                    if (ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                        float f8 = i10 > 0 ? f7 : 0.0f;
                                        iu4 iu4Var2 = iu4.b;
                                        lu4 lu4VarN = nt6.n(ze9.m(iu4Var2, f8, 0.0f, 0.0f, 0.0f, 14), nh5.d);
                                        int i12 = st6.a;
                                        lu4 lu4VarE4 = nt6.e(lu4VarN, 40.0f);
                                        sn4 sn4VarD2 = o70.d(ro3.Z, false);
                                        int iHashCode5 = Long.hashCode(ra3Var4.T);
                                        qk5 qk5VarL5 = ra3Var4.l();
                                        lu4 lu4VarD5 = x29.d(ra3Var4, lu4VarE4);
                                        qk1.h.getClass();
                                        ra3Var4.e0();
                                        boolean z = ra3Var4.S;
                                        e04 e04Var2 = u64.M0;
                                        if (z) {
                                            ra3Var4.k(e04Var2);
                                        } else {
                                            ra3Var4.n0();
                                        }
                                        xj1 xj1Var7 = m7a.a0;
                                        t58.e(xj1Var7, ra3Var4, sn4VarD2);
                                        xj1 xj1Var8 = m7a.Z;
                                        t58.e(xj1Var8, ra3Var4, qk5VarL5);
                                        Integer numValueOf = Integer.valueOf(iHashCode5);
                                        xj1 xj1Var9 = m7a.b0;
                                        t58.e(xj1Var9, ra3Var4, numValueOf);
                                        t58.d(ra3Var4);
                                        xj1 xj1Var10 = m7a.Y;
                                        t58.e(xj1Var10, ra3Var4, lu4VarD5);
                                        lu4 lu4VarQ = nt6.q(iu4Var2, 1);
                                        Object objO5 = ra3Var4.O();
                                        if (objO5 == wk1.a) {
                                            objO5 = new p75(17);
                                            ra3Var4.k0(objO5);
                                        }
                                        lu4 lu4VarB = j89.b(lu4VarQ, (z83) objO5);
                                        sn4 sn4VarD3 = o70.d(ro3.V, false);
                                        int iHashCode6 = Long.hashCode(ra3Var4.T);
                                        qk5 qk5VarL6 = ra3Var4.l();
                                        lu4 lu4VarD6 = x29.d(ra3Var4, lu4VarB);
                                        ra3Var4.e0();
                                        if (ra3Var4.S) {
                                            ra3Var4.k(e04Var2);
                                        } else {
                                            ra3Var4.n0();
                                        }
                                        t58.e(xj1Var7, ra3Var4, sn4VarD3);
                                        t58.e(xj1Var8, ra3Var4, qk5VarL6);
                                        hi0.r(iHashCode6, ra3Var4, xj1Var9, ra3Var4);
                                        t58.e(xj1Var10, ra3Var4, lu4VarD6);
                                        ij1Var2.h(ih5Var, ra3Var4, 0);
                                        ra3Var4.p(true);
                                        ra3Var4.p(true);
                                    } else {
                                        ra3Var4.U();
                                    }
                                    return mm7.a;
                                }
                            }, ra3Var3), ra3Var3, 48);
                            ra3Var3.p(false);
                            i10 = i11;
                            mm7Var3 = mm7Var;
                            it3 = it3;
                            xj1Var = xj1Var5;
                            xj1Var4 = xj1Var4;
                            lo8Var2 = lo8Var3;
                            xj1Var2 = xj1Var6;
                        }
                        ra3Var3.p(false);
                        ra3Var3.p(true);
                        i6 = i7;
                        arrayListX = arrayList6;
                        i2 = i8;
                        size = i9;
                        xj1Var2 = xj1Var2;
                        xj1Var4 = xj1Var4;
                    }
                    ra3Var3.p(false);
                    listIterator = listIterator;
                    i3 = i4;
                    i2 = i2;
                    xj1Var2 = xj1Var2;
                    xj1Var4 = xj1Var4;
                }
                break;
        }
    }

    public /* synthetic */ v25(Object obj, Object obj2, Object obj3, long j, Object obj4, int i) {
        this.U = i;
        this.W = obj;
        this.X = obj2;
        this.Y = obj3;
        this.V = j;
        this.Z = obj4;
    }
}
