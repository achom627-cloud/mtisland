package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pl8 implements Comparable {
    public final rb8 U;
    public final double V;

    public pl8(rb8 rb8Var, double d) {
        this.U = rb8Var;
        this.V = d;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Double.compare(this.V, ((pl8) obj).V);
    }
}
