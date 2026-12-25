package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ve2 extends cc6 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater a0 = AtomicIntegerFieldUpdater.newUpdater(ve2.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    @Override // defpackage.cc6, defpackage.f14
    public final void d(Object obj) {
        e(obj);
    }

    @Override // defpackage.cc6, defpackage.f14
    public final void e(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = a0;
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 1) {
                    s69.c(o6a.c(this.Z), d29.d(obj));
                    return;
                } else {
                    ev2.r("Already resumed");
                    return;
                }
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
