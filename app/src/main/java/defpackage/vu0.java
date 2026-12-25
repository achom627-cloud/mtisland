package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vu0 extends e67 implements p93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public /* synthetic */ Object a0;
    public /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vu0(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        int i2 = 4;
        switch (i) {
            case 0:
                vu0 vu0Var = new vu0(i2, 0, (rp1) obj4);
                vu0Var.a0 = (String) obj;
                vu0Var.Z = (Map) obj2;
                vu0Var.b0 = (xc3) obj3;
                return vu0Var.x(mm7Var);
            case 1:
                vu0 vu0Var2 = new vu0(i2, 1, (rp1) obj4);
                vu0Var2.Z = (Map) obj;
                vu0Var2.a0 = (List) obj2;
                vu0Var2.b0 = (ab1) obj3;
                return vu0Var2.x(mm7Var);
            case 2:
                vu0 vu0Var3 = new vu0(i2, 2, (rp1) obj4);
                vu0Var3.a0 = (vd6) obj;
                vu0Var3.Z = (sd6) obj2;
                vu0Var3.b0 = (List) obj3;
                return vu0Var3.x(mm7Var);
            default:
                vu0 vu0Var4 = new vu0(i2, 3, (rp1) obj4);
                vu0Var4.Z = (Map) obj;
                vu0Var4.a0 = (List) obj2;
                vu0Var4.b0 = (vg6) obj3;
                return vu0Var4.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        boolean z;
        int i = 3;
        switch (this.Y) {
            case 0:
                String str = (String) this.a0;
                Map map = (Map) this.Z;
                xc3 xc3Var = (xc3) this.b0;
                fy9.e(obj);
                i = xc3Var.w == rr.X ? 6 : 3;
                i07 i07Var = xq7.a;
                map.getClass();
                str.getClass();
                String strK = xq7.K(str);
                if (r27.G(strK)) {
                    return kr2.U;
                }
                Collection collectionValues = map.values();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : collectionValues) {
                    if (r27.w(xq7.K(((oq3) obj2).a), strK, false)) {
                        arrayList.add(obj2);
                    }
                }
                List listH0 = df1.h0(df1.g0(arrayList, new g56(4, strK)), i);
                if (!listH0.isEmpty()) {
                    return listH0;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (r27.w(xq7.K((String) entry.getKey()), strK, false)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return df1.h0(linkedHashMap.values(), i);
            case 1:
                Map map2 = (Map) this.Z;
                List list = (List) this.a0;
                ab1 ab1Var = (ab1) this.b0;
                fy9.e(obj);
                String lowerCase = ab1Var.b.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                Collection collectionValues2 = map2.values();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : collectionValues2) {
                    oq3 oq3Var = (oq3) obj3;
                    if (!r27.G(lowerCase)) {
                        String lowerCase2 = oq3Var.a.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                        if (r27.w(lowerCase2, lowerCase, false)) {
                        }
                    }
                    arrayList2.add(obj3);
                }
                List listG0 = df1.g0(arrayList2, new e53(14));
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : listG0) {
                    oq3 oq3Var2 = (oq3) obj4;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        do {
                            if (it.hasNext()) {
                            }
                        } while (!oz3.d(((x65) it.next()).b, oq3Var2.b));
                    }
                    arrayList3.add(obj4);
                }
                return df1.m0(arrayList3);
            case 2:
                vd6 vd6Var = (vd6) this.a0;
                sd6 sd6Var = (sd6) this.Z;
                List list2 = (List) this.b0;
                fy9.e(obj);
                return (vd6Var == null || sd6Var == null || !sd6Var.a(vd6Var.a) || sd6Var.n == de6.W) ? vd6Var : v7a.a(vd6Var, v7a.d(list2, vd6Var), sd6Var.d);
            default:
                Map map3 = (Map) this.Z;
                List list3 = (List) this.a0;
                vg6 vg6Var = (vg6) this.b0;
                fy9.e(obj);
                String lowerCase3 = vg6Var.b.toLowerCase(Locale.ROOT);
                lowerCase3.getClass();
                Collection collectionValues3 = map3.values();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj5 : collectionValues3) {
                    oq3 oq3Var3 = (oq3) obj5;
                    if (!r27.G(lowerCase3)) {
                        String lowerCase4 = oq3Var3.a.toLowerCase(Locale.ROOT);
                        lowerCase4.getClass();
                        if (r27.w(lowerCase4, lowerCase3, false)) {
                        }
                    }
                    arrayList4.add(obj5);
                }
                List<oq3> listG1 = df1.g0(arrayList4, new x06(i));
                ArrayList arrayList5 = new ArrayList(ye1.r(listG1, 10));
                for (oq3 oq3Var4 : listG1) {
                    if (list3 != null && list3.isEmpty()) {
                    }
                    Iterator it2 = list3.iterator();
                    while (true) {
                        z = it2.hasNext();
                        if (oz3.d(((wn7) it2.next()).b, oq3Var4.b)) {
                        }
                        break;
                        break;
                    }
                    break;
                    arrayList5.add(oq3.a(oq3Var4, true ^ z));
                }
                return df1.m0(arrayList5);
        }
    }
}
