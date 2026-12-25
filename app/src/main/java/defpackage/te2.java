package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class te2 extends Exception {
    public final Throwable U;

    public te2(Throwable th, zq1 zq1Var, xq1 xq1Var) {
        super("Coroutine dispatcher " + zq1Var + " threw an exception, context = " + xq1Var, th);
        this.U = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.U;
    }
}
