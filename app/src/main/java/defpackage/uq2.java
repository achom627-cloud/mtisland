package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uq2 implements tq2 {
    public final int U;
    public int V = -1;
    public int W = -1;

    public uq2(int i) {
        this.U = i;
    }

    @Override // defpackage.tq2
    public final boolean n(CharSequence charSequence, int i, int i2, vj7 vj7Var) {
        int i3 = this.U;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.V = i;
        this.W = i2;
        return false;
    }

    @Override // defpackage.tq2
    public final Object b() {
        return this;
    }
}
