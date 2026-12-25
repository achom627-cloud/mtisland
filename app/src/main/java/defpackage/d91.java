package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d91 extends og6 {
    public final o90 a0;
    public final /* synthetic */ AtomicReferenceArray b0;

    public d91(long j, d91 d91Var, o90 o90Var, int i) {
        super(j, d91Var, i);
        this.a0 = o90Var;
        this.b0 = new AtomicReferenceArray(q90.b * 2);
    }

    @Override // defpackage.og6
    public final int l() {
        return q90.b;
    }

    @Override // defpackage.og6
    public final void m(int i, xq1 xq1Var) {
        o90 o90Var;
        int i2 = q90.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        Object obj = this.b0.get(i * 2);
        while (true) {
            Object objQ = q(i);
            boolean z2 = objQ instanceof dw7;
            o90Var = this.a0;
            if (z2 || (objQ instanceof ew7)) {
                if (p(i, objQ, z ? q90.j : q90.k)) {
                    s(i, null);
                    r(i, !z);
                    if (z) {
                        o90Var.getClass();
                        z83 z83Var = o90Var.V;
                        if (z83Var != null) {
                            l79.b(z83Var, obj, xq1Var);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                if (objQ == q90.j || objQ == q90.k) {
                    break;
                }
                if (objQ != q90.g && objQ != q90.f) {
                    if (objQ == q90.i || objQ == q90.d || objQ == q90.l) {
                        return;
                    }
                    ev2.i(objQ, "unexpected state: ");
                    return;
                }
            }
        }
        s(i, null);
        if (z) {
            o90Var.getClass();
            z83 z83Var2 = o90Var.V;
            if (z83Var2 != null) {
                l79.b(z83Var2, obj, xq1Var);
            }
        }
    }

    public final boolean p(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i * 2) + 1;
        do {
            atomicReferenceArray = this.b0;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object q(int i) {
        return this.b0.get((i * 2) + 1);
    }

    public final void r(int i, boolean z) {
        if (z) {
            o90 o90Var = this.a0;
            o90Var.getClass();
            o90Var.V((this.Y * ((long) q90.b)) + ((long) i));
        }
        n();
    }

    public final void s(int i, Object obj) {
        this.b0.set(i * 2, obj);
    }

    public final void t(int i, Object obj) {
        this.b0.set((i * 2) + 1, obj);
    }
}
