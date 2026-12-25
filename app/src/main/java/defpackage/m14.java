package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m14 implements p34 {
    public static final m14 a = new m14();
    public static final l14 b = l14.b;

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        s27.c(v82Var);
        return new k14((List) new ss(c24.a, 0).i(v82Var));
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return b;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        k14 k14Var = (k14) obj;
        k14Var.getClass();
        s27.a(e27Var);
        c24 c24Var = c24.a;
        tl6 tl6Var = c24.b;
        tl6Var.getClass();
        ps psVar = new ps(tl6Var, 1);
        List list = k14Var.U;
        int size = list.size();
        e27 e27VarA = e27Var.a(psVar);
        Iterator it = list.iterator();
        for (int i = 0; i < size; i++) {
            e27VarA.r(psVar, i, c24Var, it.next());
        }
        e27VarA.w(psVar);
    }
}
