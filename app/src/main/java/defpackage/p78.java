package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p78 extends Exception {
    public final nm1 U;

    public p78(nm1 nm1Var) {
        ni9.a("ResolvableConnectionException can only be created with a connection result containing a resolution.", (nm1Var.V == 0 || nm1Var.W == null) ? false : true);
        this.U = nm1Var;
    }
}
