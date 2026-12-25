package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eq0 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ tn4 V;

    public /* synthetic */ eq0(tn4 tn4Var, int i) {
        this.U = i;
        this.V = tn4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        Integer num;
        int i = this.U;
        tn4 tn4Var = this.V;
        int i2 = 1;
        switch (i) {
            case 0:
                int i3 = tn4Var.a;
                n37 n37Var = (n37) obj;
                n37Var.getClass();
                List listM = n37Var.M(new ij1(1629017180, true, new eq0(tn4Var, i2)), "measure");
                ArrayList arrayList = new ArrayList(ye1.r(listM, 10));
                Iterator it = listM.iterator();
                while (it.hasNext()) {
                    arrayList.add(((nn4) it.next()).e(jn1.a(i3, i3, 0, Integer.MAX_VALUE)));
                }
                ei1 ei1Var = tn4Var.c;
                Iterator it2 = arrayList.iterator();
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
                if (!ei1Var.Z()) {
                    ei1Var.e0(new tx3((((long) i3) << 32) | (((long) iIntValue) & 4294967295L)));
                }
                return n37Var.p0(0, 0, lr2.U, new c60(8));
            default:
                ra3 ra3Var = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    tn4Var.b.k(ra3Var, 0);
                } else {
                    ra3Var.U();
                }
                return mm7.a;
        }
    }
}
