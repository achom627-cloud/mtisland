package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hb2 extends zq1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater Y = AtomicIntegerFieldUpdater.newUpdater(hb2.class, "X");
    public final zq1 W;
    public volatile /* synthetic */ int X = 1;

    public hb2(zq1 zq1Var) {
        this.W = zq1Var;
    }

    @Override // defpackage.zq1
    public final void T(xq1 xq1Var, Runnable runnable) {
        v0().T(xq1Var, runnable);
    }

    @Override // defpackage.zq1
    public final void o0(xq1 xq1Var, Runnable runnable) {
        v0().o0(xq1Var, runnable);
    }

    @Override // defpackage.zq1
    public final boolean t0(xq1 xq1Var) {
        return v0().t0(xq1Var);
    }

    @Override // defpackage.zq1
    public final String toString() {
        return "DeferredDispatchCoroutineDispatcher(delegate=" + this.W + ")";
    }

    @Override // defpackage.zq1
    public final zq1 u0(int i) {
        return v0().u0(i);
    }

    public final zq1 v0() {
        return Y.get(this) == 1 ? af2.b : this.W;
    }
}
