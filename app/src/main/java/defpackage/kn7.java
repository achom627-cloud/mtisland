package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kn7 implements m74, Serializable {
    public x83 U;
    public Object V;

    @Override // defpackage.m74
    public final boolean e() {
        return this.V != g68.d0;
    }

    @Override // defpackage.m74
    public final Object getValue() {
        if (this.V == g68.d0) {
            x83 x83Var = this.U;
            x83Var.getClass();
            this.V = x83Var.c();
            this.U = null;
        }
        return this.V;
    }

    public final String toString() {
        return e() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
