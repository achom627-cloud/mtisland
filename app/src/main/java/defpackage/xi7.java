package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xi7 extends vi7 {
    public final wk5 X;

    public xi7(wk5 wk5Var) {
        this.X = wk5Var;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.W;
        this.W = i + 2;
        Object[] objArr = this.U;
        return new sx4(this.X, objArr[i], objArr[i + 1]);
    }
}
