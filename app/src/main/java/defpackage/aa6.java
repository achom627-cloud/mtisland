package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aa6 extends ba6 implements Iterator {
    public z96 U;
    public boolean V = true;
    public final /* synthetic */ ca6 W;

    public aa6(ca6 ca6Var) {
        this.W = ca6Var;
    }

    @Override // defpackage.ba6
    public final void a(z96 z96Var) {
        z96 z96Var2 = this.U;
        if (z96Var == z96Var2) {
            z96 z96Var3 = z96Var2.X;
            this.U = z96Var3;
            this.V = z96Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.V) {
            return this.W.U != null;
        }
        z96 z96Var = this.U;
        return (z96Var == null || z96Var.W == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.V) {
            this.V = false;
            this.U = this.W.U;
        } else {
            z96 z96Var = this.U;
            this.U = z96Var != null ? z96Var.W : null;
        }
        return this.U;
    }
}
