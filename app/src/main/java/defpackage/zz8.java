package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zz8 extends x89 {
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(e09.class, Thread.class, "a");
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(e09.class, e09.class, "b");
    public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(h09.class, e09.class, "W");
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(h09.class, xz8.class, "V");
    public static final AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(h09.class, Object.class, "U");

    @Override // defpackage.x89
    public final void d(e09 e09Var, Thread thread) {
        b.lazySet(e09Var, thread);
    }

    @Override // defpackage.x89
    public final void e(e09 e09Var, e09 e09Var2) {
        c.lazySet(e09Var, e09Var2);
    }

    @Override // defpackage.x89
    public final boolean f(h09 h09Var, e09 e09Var, e09 e09Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = d;
            if (atomicReferenceFieldUpdater.compareAndSet(h09Var, e09Var, e09Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(h09Var) == e09Var);
        return false;
    }

    @Override // defpackage.x89
    public final boolean g(h09 h09Var, xz8 xz8Var, xz8 xz8Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = e;
            if (atomicReferenceFieldUpdater.compareAndSet(h09Var, xz8Var, xz8Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(h09Var) == xz8Var);
        return false;
    }

    @Override // defpackage.x89
    public final e09 h(o29 o29Var) {
        return (e09) d.getAndSet(o29Var, e09.c);
    }

    @Override // defpackage.x89
    public final xz8 i(o29 o29Var) {
        return (xz8) e.getAndSet(o29Var, xz8.d);
    }

    @Override // defpackage.x89
    public final boolean j(h09 h09Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f;
            if (atomicReferenceFieldUpdater.compareAndSet(h09Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(h09Var) == obj);
        return false;
    }
}
