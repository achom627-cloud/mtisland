package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ly2 extends ny2 {
    @Override // defpackage.ny2
    public final ny2 a(cq5 cq5Var) {
        pd4 pd4VarG = qz8.g();
        List list = this.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            pd4VarG.add(((ms1) list.get(i)).e(cq5Var));
        }
        pd4 pd4VarF = qz8.f(pd4VarG);
        pd4VarF.getClass();
        return new ly2(pd4VarF);
    }

    public final String toString() {
        return "Edge";
    }
}
