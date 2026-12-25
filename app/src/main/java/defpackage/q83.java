package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q83 extends RuntimeException {
    public final r83 U;
    public final Throwable V;

    public q83(r83 r83Var, Throwable th) {
        super(th);
        this.U = r83Var;
        this.V = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.V;
    }
}
