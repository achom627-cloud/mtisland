package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jn8 extends d79 {
    public final AtomicIntegerFieldUpdater b;

    public /* synthetic */ jn8(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.b = atomicIntegerFieldUpdater;
    }

    @Override // defpackage.d79
    public final boolean e(nn8 nn8Var) {
        return this.b.compareAndSet(nn8Var, 0, -1);
    }

    @Override // defpackage.d79
    public final void f(nn8 nn8Var) {
        this.b.set(nn8Var, 0);
    }
}
