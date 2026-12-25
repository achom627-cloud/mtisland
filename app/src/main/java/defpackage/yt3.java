package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yt3 extends l0 {
    public final s0 U;
    public final int V;
    public final int W;

    public yt3(s0 s0Var, int i, int i2) {
        this.U = s0Var;
        this.V = i;
        laa.d(i, i2, s0Var.b());
        this.W = i2 - i;
    }

    @Override // defpackage.y
    public final int b() {
        return this.W;
    }

    @Override // java.util.List
    public final Object get(int i) {
        laa.b(i, this.W);
        return this.U.get(this.V + i);
    }

    @Override // defpackage.l0, java.util.List
    public final List subList(int i, int i2) {
        laa.d(i, i2, this.W);
        int i3 = this.V;
        return new yt3(this.U, i + i3, i3 + i2);
    }
}
