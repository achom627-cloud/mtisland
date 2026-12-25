package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wb4 implements ec4 {
    public final xb4 U;
    public final fc4 V;

    public wb4(fc4 fc4Var, xb4 xb4Var) {
        this.V = fc4Var;
        this.U = xb4Var;
    }

    @mb5(rb4.ON_DESTROY)
    public void onDestroy(fc4 fc4Var) {
        this.U.l(fc4Var);
    }

    @mb5(rb4.ON_START)
    public void onStart(fc4 fc4Var) {
        this.U.g(fc4Var);
    }

    @mb5(rb4.ON_STOP)
    public void onStop(fc4 fc4Var) {
        this.U.h(fc4Var);
    }
}
