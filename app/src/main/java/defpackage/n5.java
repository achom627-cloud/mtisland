package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n5 extends e67 implements o93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n5(Object obj, rp1 rp1Var, int i) {
        super(3, rp1Var);
        this.Y = i;
        this.a0 = obj;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        int i2 = 3;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                n5 n5Var = new n5(i2, 0, (rp1) obj3);
                n5Var.Z = (Map) obj;
                n5Var.a0 = (l5) obj2;
                return n5Var.x(mm7Var);
            case 1:
                n5 n5Var2 = new n5(i2, 1, (rp1) obj3);
                n5Var2.Z = (String) obj;
                n5Var2.a0 = (Set) obj2;
                return n5Var2.x(mm7Var);
            case 2:
                n5 n5Var3 = new n5(i2, 2, (rp1) obj3);
                n5Var3.Z = (List) obj;
                n5Var3.a0 = (List) obj2;
                return n5Var3.x(mm7Var);
            case 3:
                n5 n5Var4 = new n5(i2, i2, (rp1) obj3);
                n5Var4.Z = (Map) obj;
                n5Var4.a0 = (Set) obj2;
                return n5Var4.x(mm7Var);
            case 4:
                n5 n5Var5 = new n5(i2, 4, (rp1) obj3);
                n5Var5.Z = (Map) obj;
                n5Var5.a0 = (xa1) obj2;
                return n5Var5.x(mm7Var);
            case 5:
                n5 n5Var6 = new n5((z92) this.a0, (rp1) obj3, 5);
                n5Var6.Z = (ll5) obj;
                n5Var6.x(mm7Var);
                return mm7Var;
            case 6:
                n5 n5Var7 = new n5(i2, 6, (rp1) obj3);
                n5Var7.Z = (List) obj;
                n5Var7.a0 = (r45) obj2;
                return n5Var7.x(mm7Var);
            case 7:
                n5 n5Var8 = new n5(i2, 7, (rp1) obj3);
                n5Var8.Z = (Map) obj;
                n5Var8.a0 = (List) obj2;
                return n5Var8.x(mm7Var);
            case 8:
                n5 n5Var9 = new n5((jl5) this.a0, (rp1) obj3, 8);
                n5Var9.Z = (Throwable) obj2;
                n5Var9.x(mm7Var);
                return mm7Var;
            case 9:
                n5 n5Var10 = new n5(i2, 9, (rp1) obj3);
                n5Var10.Z = (vd6) obj;
                n5Var10.a0 = (sd6) obj2;
                return n5Var10.x(mm7Var);
            default:
                n5 n5Var11 = new n5(i2, 10, (rp1) obj3);
                n5Var11.Z = (List) obj;
                n5Var11.a0 = (eb1) obj2;
                return n5Var11.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        int i2 = 8;
        int i3 = 13;
        int i4 = 3;
        boolean z = true;
        int i5 = 0;
        switch (i) {
            case 0:
                Map map = (Map) this.Z;
                l5 l5Var = (l5) this.a0;
                fy9.e(obj);
                String lowerCase = l5Var.b.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                Collection collectionValues = map.values();
                collectionValues.getClass();
                return nl6.f(new bc2(i4, nl6.c(new cf1(0, collectionValues), new m5(lowerCase, i5)), new e53(6)));
            case 1:
                String str = (String) this.Z;
                Set set = (Set) this.a0;
                fy9.e(obj);
                return Boolean.valueOf(set.contains(str));
            case 2:
                List list = (List) this.Z;
                List list2 = (List) this.a0;
                fy9.e(obj);
                int iD = xl4.d(ye1.r(list2, 10));
                if (iD < 16) {
                    iD = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
                for (Object obj2 : list2) {
                    linkedHashMap.put(new Long(((y31) obj2).a.a), obj2);
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    y31 y31Var = (y31) linkedHashMap.get(new Long(((Number) it.next()).longValue()));
                    if (y31Var != null) {
                        arrayList.add(y31Var);
                    }
                }
                return arrayList;
            case 3:
                Map map2 = (Map) this.Z;
                Set set2 = (Set) this.a0;
                fy9.e(obj);
                Collection collectionValues2 = map2.values();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : collectionValues2) {
                    if (!((oq3) obj3).b.equals("com.pryshedko.mtisland")) {
                        arrayList2.add(obj3);
                    }
                }
                List<oq3> listG0 = df1.g0(arrayList2, new e53(12));
                ArrayList arrayList3 = new ArrayList(ye1.r(listG0, 10));
                for (oq3 oq3Var : listG0) {
                    arrayList3.add(oq3.a(oq3Var, !set2.contains(oq3Var.b)));
                }
                return arrayList3;
            case 4:
                Map map3 = (Map) this.Z;
                xa1 xa1Var = (xa1) this.a0;
                fy9.e(obj);
                String lowerCase2 = xa1Var.b.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                Collection collectionValues3 = map3.values();
                collectionValues3.getClass();
                return nl6.f(new bc2(i4, nl6.c(new cf1(0, collectionValues3), new m5(lowerCase2, i2)), new e53(i3)));
            case 5:
                ll5 ll5Var = (ll5) this.Z;
                fy9.e(obj);
                String string = ((no3) ll5Var.U).a.toString();
                y92 y92Var = new y92();
                z92 z92Var = (z92) this.a0;
                no3 no3Var = (no3) ll5Var.U;
                ij3 ij3Var = no3Var.c;
                ij3 ij3Var2 = y92Var.a;
                q6a.a(ij3Var2, ij3Var);
                Map map4 = (Map) ij3Var2.b;
                lj3 lj3VarH = ij3Var2.H();
                z92Var.a.n(y92Var);
                for (Map.Entry entry : lj3VarH.a()) {
                    String str2 = (String) entry.getKey();
                    List list3 = (List) entry.getValue();
                    List listB = ij3Var2.b(str2);
                    if (listB == null) {
                        ij3Var2.d(str2, list3);
                    } else if (!listB.equals(list3) && !str2.equals("Cookie")) {
                        map4.remove(str2);
                        ij3Var2.d(str2, list3);
                        List list4 = (List) map4.get(str2);
                        Set setR0 = list4 != null ? df1.r0(list4) : qr2.U;
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj4 : listB) {
                            if (!setR0.contains((String) obj4)) {
                                arrayList4.add(obj4);
                            }
                        }
                        ij3Var2.d(str2, arrayList4);
                    }
                }
                no7 no7VarB = y92Var.b.b();
                cl7 cl7Var = no7VarB.a0;
                z09 z09Var = z92.b;
                al7 al7Var = no3Var.a;
                if (al7Var.d == null) {
                    al7Var.d = cl7Var;
                }
                if (al7Var.a.length() <= 0) {
                    al7 al7Var2 = new al7();
                    al7Var2.d = cl7Var;
                    String str3 = no7VarB.U;
                    str3.getClass();
                    al7Var2.a = str3;
                    int i6 = no7VarB.V;
                    Integer numValueOf = i6 != 0 ? Integer.valueOf(i6) : null;
                    al7Var2.f(numValueOf != null ? numValueOf.intValue() : no7VarB.b0.V);
                    b58.h(al7Var2, (String) no7VarB.c0.getValue());
                    al7Var2.e = (String) no7VarB.e0.getValue();
                    al7Var2.f = (String) no7VarB.f0.getValue();
                    ij3 ij3Var3 = new ij3(1);
                    ij3Var3.i(st9.i((String) no7VarB.d0.getValue()));
                    al7Var2.i = ij3Var3;
                    al7Var2.j = new kl0((ci5) ij3Var3);
                    String str4 = (String) no7VarB.g0.getValue();
                    str4.getClass();
                    al7Var2.g = str4;
                    al7Var2.b = no7VarB.Y;
                    al7Var2.d = al7Var.d;
                    int i7 = al7Var.c;
                    if (i7 != 0) {
                        al7Var2.f(i7);
                    }
                    List listF = al7Var2.h;
                    List list5 = al7Var.h;
                    if (!list5.isEmpty()) {
                        if (listF.isEmpty() || ((CharSequence) df1.F(list5)).length() == 0) {
                            listF = list5;
                        } else {
                            pd4 pd4Var = new pd4((list5.size() + listF.size()) - 1);
                            int size = listF.size() - 1;
                            while (i5 < size) {
                                pd4Var.add(listF.get(i5));
                                i5++;
                            }
                            pd4Var.addAll(list5);
                            listF = qz8.f(pd4Var);
                        }
                    }
                    al7Var2.e(listF);
                    if (al7Var.g.length() > 0) {
                        String str5 = al7Var.g;
                        str5.getClass();
                        al7Var2.g = str5;
                    }
                    ij3 ij3Var4 = new ij3(1);
                    q6a.a(ij3Var4, al7Var2.i);
                    ci5 ci5Var = al7Var.i;
                    ci5Var.getClass();
                    al7Var2.i = ci5Var;
                    al7Var2.j = new kl0(ci5Var);
                    for (Map.Entry entry2 : ij3Var4.a()) {
                        String str6 = (String) entry2.getKey();
                        List list6 = (List) entry2.getValue();
                        if (!al7Var2.i.contains(str6)) {
                            al7Var2.i.d(str6, list6);
                        }
                    }
                    d58.f(al7Var, al7Var2);
                }
                wl1 wl1Var = y92Var.c;
                for (pu puVar : df1.m0(wl1Var.c().keySet())) {
                    pu puVar2 = nn3.a;
                    if (oz3.d(puVar, puVar2)) {
                        Map map5 = (Map) no3Var.f.a(puVar2, new gg1(27));
                        for (Map.Entry entry3 : ((Map) wl1Var.b(puVar2)).entrySet()) {
                            mn3 mn3Var = (mn3) entry3.getKey();
                            Object value = entry3.getValue();
                            if (!map5.containsKey(mn3Var)) {
                                map5.put(mn3Var, value);
                            }
                        }
                    } else {
                        wl1 wl1Var2 = no3Var.f;
                        wl1Var2.getClass();
                        puVar.getClass();
                        if (!wl1Var2.c().containsKey(puVar)) {
                            no3Var.f.e(puVar, wl1Var.b(puVar));
                        }
                    }
                }
                no3Var.c.clear();
                no3Var.c.i(ij3Var2.H());
                eg4 eg4Var = aa2.a;
                if (dba.a(eg4Var)) {
                    StringBuilder sbN = uq1.n("Applied DefaultRequest to ", string, ". New url: ");
                    sbN.append(no3Var.a);
                    eg4Var.f(sbN.toString());
                }
                return mm7Var;
            case 6:
                List list7 = (List) this.Z;
                r45 r45Var = (r45) this.a0;
                fy9.e(obj);
                if (r45Var == null) {
                    return list7;
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj5 : list7) {
                    if (((r45) obj5).a != r45Var.a) {
                        arrayList5.add(obj5);
                    }
                }
                return arrayList5;
            case 7:
                Map map6 = (Map) this.Z;
                List list8 = (List) this.a0;
                fy9.e(obj);
                Collection collectionValues4 = map6.values();
                ArrayList arrayList6 = new ArrayList();
                for (Object obj6 : collectionValues4) {
                    oq3 oq3Var2 = (oq3) obj6;
                    if (list8 == null || !list8.isEmpty()) {
                        Iterator it2 = list8.iterator();
                        while (it2.hasNext()) {
                            if (oz3.d(((x65) it2.next()).b, oq3Var2.b)) {
                                arrayList6.add(obj6);
                            }
                            break;
                        }
                    }
                }
                return df1.m0(arrayList6);
            case 8:
                fy9.e(obj);
                Throwable th = (Throwable) this.Z;
                Log.e("PipePresenceSrc", "Error in camera ID flow collection.", th);
                jl5 jl5Var = (jl5) this.a0;
                if (jl5Var.b0.get()) {
                    jl5Var.d(null, th);
                } else {
                    c7a.a(Log.d("PipePresenceSrc", "Ignoring error because monitoring is stopped."));
                }
                return mm7Var;
            case 9:
                vd6 vd6Var = (vd6) this.Z;
                sd6 sd6Var = (sd6) this.a0;
                fy9.e(obj);
                if (vd6Var != null && sd6Var != null && !sd6Var.a(vd6Var.a)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                List list9 = (List) this.Z;
                eb1 eb1Var = (eb1) this.a0;
                fy9.e(obj);
                String lowerCase3 = eb1Var.c.toLowerCase(Locale.ROOT);
                lowerCase3.getClass();
                list9.getClass();
                return nl6.f(new bc2(i4, nl6.c(new cf1(0, list9), new bq5(lowerCase3, i3)), new x06(i2)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n5(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }
}
