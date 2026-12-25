package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class et8 extends s79 {
    public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(ht8.class, Thread.class, "a");
    public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(ht8.class, ht8.class, "b");
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(kt8.class, ht8.class, "W");
    public static final AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(kt8.class, ct8.class, "V");
    public static final AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(kt8.class, Object.class, "U");

    @Override // defpackage.s79
    public final ct8 e(kv8 kv8Var) {
        return (ct8) f.getAndSet(kv8Var, ct8.d);
    }

    @Override // defpackage.s79
    public final ht8 f(kv8 kv8Var) {
        return (ht8) e.getAndSet(kv8Var, ht8.c);
    }

    @Override // defpackage.s79
    public final void g(ht8 ht8Var, ht8 ht8Var2) {
        d.lazySet(ht8Var, ht8Var2);
    }

    @Override // defpackage.s79
    public final void h(ht8 ht8Var, Thread thread) {
        c.lazySet(ht8Var, thread);
    }

    @Override // defpackage.s79
    public final boolean i(kv8 kv8Var, ct8 ct8Var, ct8 ct8Var2) {
        return u79.g(f, kv8Var, ct8Var, ct8Var2);
    }

    @Override // defpackage.s79
    public final boolean j(kt8 kt8Var, Object obj, Object obj2) {
        return u79.g(g, kt8Var, obj, obj2);
    }

    @Override // defpackage.s79
    public final boolean k(kt8 kt8Var, ht8 ht8Var, ht8 ht8Var2) {
        return u79.g(e, kt8Var, ht8Var, ht8Var2);
    }
}
