package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x05 implements p93 {
    public final /* synthetic */ jg6 U;
    public final /* synthetic */ uz4 V;
    public final /* synthetic */ ha6 W;
    public final /* synthetic */ oy4 X;
    public final /* synthetic */ qz6 Y;

    public x05(jg6 jg6Var, uz4 uz4Var, ia6 ia6Var, oy4 oy4Var, qz6 qz6Var) {
        this.U = jg6Var;
        this.V = uz4Var;
        this.W = ia6Var;
        this.X = oy4Var;
        this.Y = qz6Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        Object objPrevious;
        lk lkVar = (lk) obj;
        uz4 uz4Var = (uz4) obj2;
        ra3 ra3Var = (ra3) obj3;
        ((Number) obj4).intValue();
        boolean zD = oz3.d(this.U.d.getValue(), this.V);
        if (!((Boolean) this.X.getValue()).booleanValue() && !zD) {
            List list = (List) this.Y.getValue();
            ListIterator listIterator = list.listIterator(list.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!oz3.d(uz4Var, (uz4) objPrevious));
            uz4Var = (uz4) objPrevious;
        }
        if (uz4Var == null) {
            ra3Var.a0(105930796);
        } else {
            ra3Var.a0(-1520603531);
            r19.b(uz4Var, this.W, i29.c(-1263531443, new a41(3, uz4Var, lkVar), ra3Var), ra3Var, 384);
        }
        ra3Var.p(false);
        return mm7.a;
    }
}
