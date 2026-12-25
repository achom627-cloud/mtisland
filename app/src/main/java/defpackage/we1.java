package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class we1 extends z {
    public final p34 a;

    public we1(p34 p34Var) {
        this.a = p34Var;
    }

    @Override // defpackage.p34
    public void d(e27 e27Var, Object obj) {
        int iH = h(obj);
        rl6 rl6VarC = c();
        rl6VarC.getClass();
        e27 e27VarA = e27Var.a(rl6VarC);
        Iterator itG = g(obj);
        for (int i = 0; i < iH; i++) {
            e27VarA.r(c(), i, this.a, itG.next());
        }
        e27VarA.w(rl6VarC);
    }

    @Override // defpackage.z
    public void j(bl1 bl1Var, int i, Object obj) {
        m(i, obj, bl1Var.u(c(), i, this.a, null));
    }

    public abstract void m(int i, Object obj, Object obj2);
}
