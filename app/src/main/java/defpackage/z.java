package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z implements p34 {
    @Override // defpackage.p34
    public Object b(v82 v82Var) {
        return i(v82Var);
    }

    public abstract Object e();

    public abstract int f(Object obj);

    public abstract Iterator g(Object obj);

    public abstract int h(Object obj);

    public final Object i(v82 v82Var) {
        Object objE = e();
        int iF = f(objE);
        bl1 bl1VarA = v82Var.A(c());
        while (true) {
            int i = bl1VarA.i(c());
            if (i == -1) {
                bl1VarA.p(c());
                return l(objE);
            }
            j(bl1VarA, i + iF, objE);
        }
    }

    public abstract void j(bl1 bl1Var, int i, Object obj);

    public abstract Object k(Object obj);

    public abstract Object l(Object obj);
}
