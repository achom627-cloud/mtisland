package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rg2 extends IllegalStateException {
    public final String U;

    public rg2(en3 en3Var) {
        en3Var.getClass();
        this.U = "Response already received: " + en3Var;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.U;
    }
}
