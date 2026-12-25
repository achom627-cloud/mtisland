package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zd7 implements vq1 {
    public final Object U;
    public final ThreadLocal V;
    public final be7 W;

    public zd7(Object obj, ThreadLocal threadLocal) {
        this.U = obj;
        this.V = threadLocal;
        this.W = new be7(threadLocal);
    }

    @Override // defpackage.xq1
    public final xq1 F(xq1 xq1Var) {
        return e69.h(this, xq1Var);
    }

    @Override // defpackage.xq1
    public final vq1 Q(wq1 wq1Var) {
        if (this.W.equals(wq1Var)) {
            return this;
        }
        return null;
    }

    @Override // defpackage.xq1
    public final Object V(n93 n93Var, Object obj) {
        return n93Var.k(obj, this);
    }

    public final void a(Object obj) {
        this.V.set(obj);
    }

    public final Object b() {
        ThreadLocal threadLocal = this.V;
        Object obj = threadLocal.get();
        threadLocal.set(this.U);
        return obj;
    }

    @Override // defpackage.xq1
    public final xq1 d0(wq1 wq1Var) {
        return this.W.equals(wq1Var) ? gr2.U : this;
    }

    @Override // defpackage.vq1
    public final wq1 getKey() {
        return this.W;
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.U + ", threadLocal = " + this.V + ')';
    }
}
