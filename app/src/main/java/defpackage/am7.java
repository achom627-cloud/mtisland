package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class am7 extends zq1 {
    public static final am7 W = new am7();

    @Override // defpackage.zq1
    public final void T(xq1 xq1Var, Runnable runnable) {
        r08 r08Var = (r08) xq1Var.Q(r08.W);
        if (r08Var != null) {
            r08Var.V = true;
        } else {
            b66.o("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // defpackage.zq1
    public final String toString() {
        return "Dispatchers.Unconfined";
    }

    @Override // defpackage.zq1
    public final zq1 u0(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }
}
