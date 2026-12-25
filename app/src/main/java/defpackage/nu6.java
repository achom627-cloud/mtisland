package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nu6 implements sn4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public nu6(bv6 bv6Var, oy4 oy4Var) {
        this.a = 0;
        this.b = bv6Var;
    }

    @Override // defpackage.sn4
    public final un4 f(vn4 vn4Var, List list, long j) {
        int iMax;
        int i;
        int i2;
        int iMax2;
        int i3 = this.a;
        lr2 lr2Var = lr2.U;
        Object obj = this.b;
        switch (i3) {
            case 0:
                bv6 bv6Var = (bv6) obj;
                int i4 = bv6Var.U;
                float[] fArr = bv6Var.b0;
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    nn4 nn4Var = (nn4) list.get(i5);
                    if (z99.b(nn4Var) == zt6.U) {
                        tl5 tl5VarE = nn4Var.e(j);
                        int size2 = list.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            nn4 nn4Var2 = (nn4) list.get(i6);
                            if (z99.b(nn4Var2) == zt6.V) {
                                boolean z = true;
                                tl5 tl5VarE2 = bv6Var.e() ? nn4Var2.e(in1.a(jn1.j(0, -tl5VarE.V, 1, j), 0, 0, 0, 0, 14)) : nn4Var2.e(in1.a(jn1.j(-tl5VarE.U, 0, 2, j), 0, 0, 0, 0, 11));
                                h26 h26Var = new h26();
                                h26 h26Var2 = new h26();
                                float fC = bv6Var.c();
                                fArr.getClass();
                                if (!oz3.c(fC, fArr.length == 0 ? null : Float.valueOf(fArr[0])) && !oz3.c(fC, bt.E(fArr))) {
                                    z = false;
                                }
                                int iI0 = tl5VarE2.i0(ru6.a);
                                int i7 = iI0 != Integer.MIN_VALUE ? iI0 : 0;
                                int i8 = tl5VarE.U;
                                int i9 = tl5VarE.V;
                                boolean zE = bv6Var.e();
                                int i10 = tl5VarE2.U;
                                if (zE) {
                                    iMax2 = Math.max(i10, i8);
                                    int i11 = tl5VarE2.V;
                                    iMax = i9 + i11;
                                    i = (iMax2 - tl5VarE2.U) / 2;
                                    i2 = i9 / 2;
                                    h26Var.U = (iMax2 - tl5VarE.U) / 2;
                                    h26Var2.U = (i2 - (tl5VarE.V / 2)) + ((i4 <= 0 || z) ? ln4.i(i11 * fC) : ln4.i((i11 - (i7 * 2)) * fC) + i7);
                                } else {
                                    int i12 = i8 + i10;
                                    iMax = Math.max(tl5VarE2.V, i9);
                                    i = i8 / 2;
                                    i2 = (iMax - tl5VarE2.V) / 2;
                                    h26Var.U = (((i4 <= 0 || z) ? ln4.i(tl5VarE2.U * fC) : ln4.i((tl5VarE2.U - (i7 * 2)) * fC) + i7) + i) - (tl5VarE.U / 2);
                                    h26Var2.U = (iMax - tl5VarE.V) / 2;
                                    iMax2 = i12;
                                }
                                int i13 = i2;
                                int i14 = i;
                                bv6Var.c0.i(iMax2);
                                bv6Var.d0.i(iMax);
                                return vn4Var.p0(iMax2, iMax, lr2Var, new p70(tl5VarE2, i14, i13, tl5VarE, h26Var, h26Var2));
                            }
                        }
                        je4.b("Collection contains no element matching the predicate.");
                        ev2.q();
                        return null;
                    }
                }
                je4.b("Collection contains no element matching the predicate.");
                ev2.q();
                return null;
            case 1:
                bv6 bv6Var2 = (bv6) obj;
                vn4Var.getClass();
                list.getClass();
                int size3 = list.size();
                for (int i15 = 0; i15 < size3; i15++) {
                    nn4 nn4Var3 = (nn4) list.get(i15);
                    if (z99.b(nn4Var3) == yt6.U) {
                        final tl5 tl5VarE3 = nn4Var3.e(j);
                        int size4 = list.size();
                        for (int i16 = 0; i16 < size4; i16++) {
                            nn4 nn4Var4 = (nn4) list.get(i16);
                            if (z99.b(nn4Var4) == yt6.V) {
                                final tl5 tl5VarE4 = nn4Var4.e(in1.a(jn1.j(-tl5VarE3.U, 0, 2, j), 0, 0, 0, 0, 11));
                                float fC2 = bv6Var2.c();
                                int i17 = tl5VarE3.U + tl5VarE4.U;
                                int iMax3 = Math.max(tl5VarE4.V, tl5VarE3.V);
                                final int i18 = tl5VarE3.U / 2;
                                final int i19 = (iMax3 - tl5VarE4.V) / 2;
                                final int i20 = ln4.i(tl5VarE4.U * fC2);
                                final int i21 = (iMax3 - tl5VarE3.V) / 2;
                                bv6Var2.c0.i(i17);
                                bv6Var2.d0.i(iMax3);
                                return vn4Var.p0(i17, iMax3, lr2Var, new z83() { // from class: uw7
                                    @Override // defpackage.z83
                                    public final Object n(Object obj2) {
                                        sl5 sl5Var = (sl5) obj2;
                                        sl5Var.getClass();
                                        sl5.l(sl5Var, tl5VarE4, i18, i19);
                                        sl5.l(sl5Var, tl5VarE3, i20, i21);
                                        return mm7.a;
                                    }
                                });
                            }
                        }
                        je4.b("Collection contains no element matching the predicate.");
                        ev2.q();
                        return null;
                    }
                }
                je4.b("Collection contains no element matching the predicate.");
                ev2.q();
                return null;
            default:
                List list2 = (List) obj;
                vn4Var.getClass();
                list.getClass();
                long jA = in1.a(j, 0, 0, 0, 0, 11);
                int iD = xl4.d(ye1.r(list, 10));
                if (iD < 16) {
                    iD = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    nn4 nn4Var5 = (nn4) it.next();
                    linkedHashMap.put(z99.b(nn4Var5), nn4Var5.e(jA));
                }
                Iterator it2 = list2.iterator();
                int i22 = 0;
                while (it2.hasNext()) {
                    tl5 tl5Var = (tl5) linkedHashMap.get(Long.valueOf(((Number) it2.next()).longValue()));
                    i22 += tl5Var != null ? tl5Var.V : 0;
                }
                return vn4Var.p0(in1.h(j), i22, lr2Var, new s61(14, list2, linkedHashMap));
        }
    }

    public /* synthetic */ nu6(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
