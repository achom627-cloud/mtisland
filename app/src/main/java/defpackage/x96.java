package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x96 implements rp1, ir1 {
    public static final AtomicReferenceFieldUpdater V = AtomicReferenceFieldUpdater.newUpdater(x96.class, Object.class, "result");
    public final rp1 U;
    private volatile Object result;

    public x96(rp1 rp1Var) {
        hr1 hr1Var = hr1.U;
        this.U = rp1Var;
        this.result = hr1Var;
    }

    @Override // defpackage.ir1
    public final ir1 f() {
        rp1 rp1Var = this.U;
        if (rp1Var instanceof ir1) {
            return (ir1) rp1Var;
        }
        return null;
    }

    @Override // defpackage.rp1
    public final xq1 i() {
        return this.U.i();
    }

    @Override // defpackage.rp1
    public final void j(Object obj) {
        while (true) {
            Object obj2 = this.result;
            hr1 hr1Var = hr1.V;
            if (obj2 == hr1Var) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, hr1Var, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != hr1Var) {
                    }
                }
                return;
            }
            hr1 hr1Var2 = hr1.U;
            if (obj2 != hr1Var2) {
                ev2.r("Already resumed");
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = V;
            hr1 hr1Var3 = hr1.W;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, hr1Var2, hr1Var3)) {
                    this.U.j(obj);
                    return;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == hr1Var2);
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.U;
    }
}
