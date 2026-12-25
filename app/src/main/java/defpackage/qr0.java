package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qr0 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ List V;

    public /* synthetic */ qr0(int i, List list) {
        this.U = i;
        this.V = list;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = false;
        List<qu5> list = this.V;
        switch (i) {
            case 0:
                return Long.valueOf(((dm1) list.get(((Integer) obj).intValue())).a);
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                if (iIntValue > 0 && taa.h(((dm1) list.get(iIntValue)).c) && !taa.h(((dm1) list.get(iIntValue - 1)).c)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                int iIntValue2 = ((Integer) obj).intValue();
                return Boolean.valueOf(taa.h(((dm1) list.get(iIntValue2)).c) || taa.i(((dm1) list.get(iIntValue2)).c));
            case 3:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                for (qu5 qu5Var : list) {
                    ru5 ru5Var = qu5Var.c;
                    if (ru5Var != null) {
                        j94.g(j94Var, null, new ij1(-2094275306, true, new g8(24, ru5Var)), 3);
                    }
                    final int i2 = 0;
                    for (Object obj2 : qu5Var.a) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            qz8.q();
                            throw null;
                        }
                        final int iIntValue3 = ((Number) obj2).intValue();
                        j94.g(j94Var, null, new ij1(-497205907, true, new o93() { // from class: su5
                            @Override // defpackage.o93
                            public final Object h(Object obj3, Object obj4, Object obj5) {
                                ra3 ra3Var = (ra3) obj4;
                                int iIntValue4 = ((Integer) obj5).intValue();
                                ((q74) obj3).getClass();
                                if (ra3Var.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                    zh9.b(iIntValue3, 0, ra3Var, ze9.m(iu4.b, 0.0f, i2 == 0 ? 0.0f : 14.0f, 0.0f, 0.0f, 13));
                                } else {
                                    ra3Var.U();
                                }
                                return mm7.a;
                            }
                        }), 3);
                        i2 = i3;
                    }
                    j94.g(j94Var, null, new ij1(-829484797, true, new g8(25, qu5Var)), 3);
                }
                return mm7Var;
            case 4:
                return ((er3) list.get(((Integer) obj).intValue())).name();
            case 5:
                return Integer.valueOf(((dh6) list.get(((Integer) obj).intValue())).a);
            case 6:
                return ((dh6) list.get(((Integer) obj).intValue())).c;
            case 7:
                return Boolean.valueOf(((dh6) list.get(((Integer) obj).intValue())).d);
            default:
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((db2) it.next()).b();
                }
                return mm7Var;
        }
    }
}
