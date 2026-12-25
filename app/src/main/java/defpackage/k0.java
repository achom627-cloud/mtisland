package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends l0 implements RandomAccess {
    public final l0 U;
    public final int V;
    public final int W;

    public k0(l0 l0Var, int i, int i2) {
        this.U = l0Var;
        this.V = i;
        py9.f(i, i2, l0Var.b());
        this.W = i2 - i;
    }

    @Override // defpackage.y
    public final int b() {
        return this.W;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.W;
        if (i < 0 || i >= i2) {
            ev2.j(hi0.i(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.U.get(this.V + i);
    }

    @Override // defpackage.l0, java.util.List
    public final List subList(int i, int i2) {
        py9.f(i, i2, this.W);
        int i3 = this.V;
        return new k0(this.U, i + i3, i3 + i2);
    }
}
