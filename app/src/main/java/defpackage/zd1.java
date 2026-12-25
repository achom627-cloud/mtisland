package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zd1 implements AutoCloseable, gr1 {
    public final xq1 U;

    public zd1(xq1 xq1Var) {
        xq1Var.getClass();
        this.U = xq1Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        u6a.a(this.U, null);
    }

    @Override // defpackage.gr1
    public final xq1 g() {
        return this.U;
    }
}
