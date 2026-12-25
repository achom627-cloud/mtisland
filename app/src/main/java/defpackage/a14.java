package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a14 extends w04 {
    public final ch6 b0;
    public final /* synthetic */ f14 c0;

    public a14(f14 f14Var, ch6 ch6Var) {
        this.c0 = f14Var;
        this.b0 = ch6Var;
    }

    @Override // defpackage.w04
    public final boolean r() {
        return false;
    }

    @Override // defpackage.w04
    public final void s(Throwable th) {
        f14 f14Var = this.c0;
        Object objS = f14Var.S();
        if (!(objS instanceof hi1)) {
            objS = l99.b(objS);
        }
        ((bh6) this.b0).j(f14Var, objS);
    }
}
