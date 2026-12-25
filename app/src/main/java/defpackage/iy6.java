package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iy6 extends m91 {
    public int V;
    public final /* synthetic */ hy6 W;

    public iy6(hy6 hy6Var) {
        super(1);
        this.W = hy6Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.V < this.W.e();
    }

    @Override // defpackage.m91
    public final int nextInt() {
        int i = this.V;
        this.V = i + 1;
        return this.W.c(i);
    }
}
