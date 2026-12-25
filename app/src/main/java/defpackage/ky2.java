package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ky2 extends ny2 {
    public final boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky2(List list, boolean z) {
        super(list);
        list.getClass();
        this.b = z;
    }

    @Override // defpackage.ny2
    public final ny2 a(cq5 cq5Var) {
        pd4 pd4VarG = qz8.g();
        List list = this.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            pd4VarG.add(((ms1) list.get(i)).e(cq5Var));
        }
        return new ky2(qz8.f(pd4VarG), this.b);
    }

    public final String toString() {
        return "Corner: cubics=" + df1.O(this.a, ", ", null, null, new sd2(18), 30) + " convex=" + this.b;
    }
}
