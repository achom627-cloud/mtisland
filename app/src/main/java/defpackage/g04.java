package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g04 extends w04 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c0 = AtomicIntegerFieldUpdater.newUpdater(g04.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;
    public final z83 b0;

    public g04(z83 z83Var) {
        this.b0 = z83Var;
    }

    @Override // defpackage.w04
    public final boolean r() {
        return true;
    }

    @Override // defpackage.w04
    public final void s(Throwable th) {
        if (c0.compareAndSet(this, 0, 1)) {
            this.b0.n(th);
        }
    }
}
