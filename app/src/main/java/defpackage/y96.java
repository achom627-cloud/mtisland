package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y96 extends ba6 implements Iterator {
    public z96 U;
    public z96 V;

    @Override // defpackage.ba6
    public final void a(z96 z96Var) {
        z96 z96Var2 = null;
        if (this.U == z96Var && z96Var == this.V) {
            this.V = null;
            this.U = null;
        }
        z96 z96Var3 = this.U;
        if (z96Var3 == z96Var) {
            this.U = z96Var3.X;
        }
        z96 z96Var4 = this.V;
        if (z96Var4 == z96Var) {
            z96 z96Var5 = this.U;
            if (z96Var4 != z96Var5 && z96Var5 != null) {
                z96Var2 = z96Var4.W;
            }
            this.V = z96Var2;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.V != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        z96 z96Var = this.V;
        z96 z96Var2 = this.U;
        this.V = (z96Var == z96Var2 || z96Var2 == null) ? null : z96Var.W;
        return z96Var;
    }
}
