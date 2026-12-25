package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 extends ty9 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public z0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.ty9
    public final boolean a(c1 c1Var, y0 y0Var, y0 y0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(c1Var, y0Var, y0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(c1Var) == y0Var);
        return false;
    }

    @Override // defpackage.ty9
    public final boolean b(c1 c1Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(c1Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(c1Var) == obj);
        return false;
    }

    @Override // defpackage.ty9
    public final boolean c(c1 c1Var, b1 b1Var, b1 b1Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(c1Var, b1Var, b1Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(c1Var) == b1Var);
        return false;
    }

    @Override // defpackage.ty9
    public final void f(b1 b1Var, b1 b1Var2) {
        this.b.lazySet(b1Var, b1Var2);
    }

    @Override // defpackage.ty9
    public final void g(b1 b1Var, Thread thread) {
        this.a.lazySet(b1Var, thread);
    }
}
