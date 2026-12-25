package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class be implements sn4 {
    public static final be b = new be(0);
    public static final be c = new be(1);
    public static final be d = new be(2);
    public static final be e = new be(3);
    public static final an3 f = new an3(14);
    public static final be g = new be(4);
    public static final be h = new be(5);
    public static final be i = new be(6);
    public static final be j = new be(7);
    public static final be k = new be(8);
    public static final be l = new be(9);
    public final /* synthetic */ int a;

    public /* synthetic */ be(int i2) {
        this.a = i2;
    }

    @Override // defpackage.sn4
    public final un4 f(vn4 vn4Var, List list, long j2) {
        Integer num;
        int i2 = this.a;
        int i3 = 14;
        int i4 = 0;
        lr2 lr2Var = lr2.U;
        switch (i2) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                int iJ = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < size; i6++) {
                    tl5 tl5VarE = ((nn4) list.get(i6)).e(j2);
                    iJ = Math.max(iJ, tl5VarE.U);
                    i5 = Math.max(i5, tl5VarE.V);
                    arrayList.add(tl5VarE);
                }
                if (list.isEmpty()) {
                    iJ = in1.j(j2);
                    i5 = in1.i(j2);
                }
                return vn4Var.p0(iJ, i5, lr2Var, new ae(0, arrayList));
            case 1:
                int size2 = list.size();
                if (size2 == 0) {
                    return vn4Var.p0(0, 0, lr2Var, mg.V);
                }
                if (size2 == 1) {
                    tl5 tl5VarE2 = ((nn4) list.get(0)).e(j2);
                    return vn4Var.p0(tl5VarE2.U, tl5VarE2.V, lr2Var, new ng(i4, tl5VarE2));
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i7 = 0; i7 < size3; i7++) {
                    tl5 tl5VarE3 = ((nn4) list.get(i7)).e(j2);
                    iMax = Math.max(iMax, tl5VarE3.U);
                    iMax2 = Math.max(iMax2, tl5VarE3.V);
                    arrayList2.add(tl5VarE3);
                }
                return vn4Var.p0(iMax, iMax2, lr2Var, new og(0, arrayList2));
            case 2:
                return vn4Var.p0(in1.j(j2), in1.i(j2), lr2Var, new an3(i3));
            case 3:
                return vn4Var.p0(in1.h(j2), in1.g(j2), lr2Var, f);
            case 4:
                return vn4Var.p0(in1.j(j2), in1.i(j2), lr2Var, new an3(i3));
            case 5:
                vn4Var.getClass();
                list.getClass();
                long jA = in1.a(j2, 0, 0, 0, 0, 11);
                tl5 tl5VarE4 = ((nn4) list.get(0)).e(jA);
                tl5 tl5VarE5 = ((nn4) list.get(1)).e(jA);
                int iW = vn4Var.W(14.0f) + (tl5VarE4.V / 2);
                int iMax3 = Math.max(tl5VarE4.V, tl5VarE5.V + iW);
                int iC = xu9.c(iMax3, in1.i(j2), in1.g(j2));
                return vn4Var.p0(in1.d(j2) ? in1.h(j2) : tl5VarE4.U, iC, lr2Var, new yn5(tl5VarE4, (iC - iMax3) / 2, tl5VarE5, iW, 0));
            case 6:
                ArrayList arrayList3 = new ArrayList(list.size());
                int size4 = list.size();
                int iMax4 = 0;
                int iMax5 = 0;
                while (i4 < size4) {
                    tl5 tl5VarE6 = ((nn4) list.get(i4)).e(j2);
                    iMax4 = Math.max(iMax4, tl5VarE6.U);
                    iMax5 = Math.max(iMax5, tl5VarE6.V);
                    arrayList3.add(tl5VarE6);
                    i4++;
                }
                return vn4Var.p0(iMax4, iMax5, lr2Var, new ae(3, arrayList3));
            case 7:
                return vn4Var.p0(in1.f(j2) ? in1.h(j2) : 0, in1.e(j2) ? in1.g(j2) : 0, lr2Var, new an3(i3));
            case 8:
                return vn4Var.p0(in1.j(j2), in1.i(j2), lr2Var, new an3(i3));
            default:
                vn4Var.getClass();
                list.getClass();
                ArrayList arrayList4 = new ArrayList(ye1.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    long j3 = j2;
                    arrayList4.add(((nn4) it.next()).e(in1.a(j3, 0, Integer.MAX_VALUE, 0, 0, 12)));
                    j2 = j3;
                }
                Iterator it2 = arrayList4.iterator();
                if (it2.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((tl5) it2.next()).V);
                    while (it2.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((tl5) it2.next()).V);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                    num = numValueOf;
                } else {
                    num = null;
                }
                int iIntValue = num != null ? num.intValue() : 0;
                return vn4Var.p0(0, iIntValue, lr2Var, new lt1(arrayList4, iIntValue, 7));
        }
    }
}
