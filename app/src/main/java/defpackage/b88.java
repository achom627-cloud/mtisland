package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b88 implements Iterator {
    public int U;
    public final /* synthetic */ c88 V;

    public /* synthetic */ b88(c88 c88Var) {
        Objects.requireNonNull(c88Var);
        this.V = c88Var;
        this.U = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        c88 c88Var = this.V;
        c88Var.c();
        return this.U + 1 < c88Var.V;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        c88 c88Var = this.V;
        c88Var.c();
        int i = this.U + 1;
        if (i < c88Var.V) {
            this.U = i;
            return (a88) c88Var.U[i];
        }
        e83.b();
        return null;
    }
}
