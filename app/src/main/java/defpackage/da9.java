package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class da9 extends x79 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public da9(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.x79
    public final void p(qk9 qk9Var, qk9 qk9Var2) {
        this.b.lazySet(qk9Var, qk9Var2);
    }

    @Override // defpackage.x79
    public final void q(qk9 qk9Var, Thread thread) {
        this.a.lazySet(qk9Var, thread);
    }

    @Override // defpackage.x79
    public final boolean r(np9 np9Var, u39 u39Var, u39 u39Var2) {
        return f99.c(this.d, np9Var, u39Var, u39Var2);
    }

    @Override // defpackage.x79
    public final boolean s(np9 np9Var, Object obj, Object obj2) {
        return f99.c(this.e, np9Var, obj, obj2);
    }

    @Override // defpackage.x79
    public final boolean t(np9 np9Var, qk9 qk9Var, qk9 qk9Var2) {
        return f99.c(this.c, np9Var, qk9Var, qk9Var2);
    }
}
