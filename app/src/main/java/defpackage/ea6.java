package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ea6 implements m74, Serializable {
    public static final AtomicReferenceFieldUpdater W = AtomicReferenceFieldUpdater.newUpdater(ea6.class, Object.class, "V");
    public volatile x83 U;
    public volatile Object V;

    @Override // defpackage.m74
    public final boolean e() {
        return this.V != g68.d0;
    }

    @Override // defpackage.m74
    public final Object getValue() {
        Object obj = this.V;
        g68 g68Var = g68.d0;
        if (obj != g68Var) {
            return obj;
        }
        x83 x83Var = this.U;
        if (x83Var != null) {
            Object objC = x83Var.c();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = W;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, g68Var, objC)) {
                if (atomicReferenceFieldUpdater.get(this) != g68Var) {
                }
            }
            this.U = null;
            return objC;
        }
        return this.V;
    }

    public final String toString() {
        return e() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
