package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g77 implements m74, Serializable {
    public x83 U;
    public volatile Object V = g68.d0;
    public final Object W = this;

    public g77(x83 x83Var) {
        this.U = x83Var;
    }

    @Override // defpackage.m74
    public final boolean e() {
        return this.V != g68.d0;
    }

    @Override // defpackage.m74
    public final Object getValue() {
        Object objC;
        Object obj = this.V;
        g68 g68Var = g68.d0;
        if (obj != g68Var) {
            return obj;
        }
        synchronized (this.W) {
            objC = this.V;
            if (objC == g68Var) {
                x83 x83Var = this.U;
                x83Var.getClass();
                objC = x83Var.c();
                this.V = objC;
                this.U = null;
            }
        }
        return objC;
    }

    public final String toString() {
        return e() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
