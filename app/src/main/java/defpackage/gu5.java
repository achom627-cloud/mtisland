package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gu5 extends we1 {
    public final fu5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu5(p34 p34Var) {
        super(p34Var);
        p34Var.getClass();
        this.b = new fu5(p34Var.c());
    }

    @Override // defpackage.z, defpackage.p34
    public final Object b(v82 v82Var) {
        return i(v82Var);
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return this.b;
    }

    @Override // defpackage.we1, defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        int iH = h(obj);
        fu5 fu5Var = this.b;
        fu5Var.getClass();
        e27 e27VarA = e27Var.a(fu5Var);
        o(e27VarA, obj, iH);
        e27VarA.w(fu5Var);
    }

    @Override // defpackage.z
    public final Object e() {
        return (eu5) k(n());
    }

    @Override // defpackage.z
    public final int f(Object obj) {
        eu5 eu5Var = (eu5) obj;
        eu5Var.getClass();
        return eu5Var.d();
    }

    @Override // defpackage.z
    public final Iterator g(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // defpackage.z
    public final Object l(Object obj) {
        eu5 eu5Var = (eu5) obj;
        eu5Var.getClass();
        return eu5Var.a();
    }

    @Override // defpackage.we1
    public final void m(int i, Object obj, Object obj2) {
        ((eu5) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public abstract Object n();

    public abstract void o(e27 e27Var, Object obj, int i);
}
