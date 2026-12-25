package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pa1 extends w04 {
    public final wl0 b0;

    public pa1(wl0 wl0Var) {
        this.b0 = wl0Var;
    }

    @Override // defpackage.w04
    public final boolean r() {
        return true;
    }

    @Override // defpackage.w04
    public final void s(Throwable th) {
        f14 f14VarQ = q();
        wl0 wl0Var = this.b0;
        Throwable thS = wl0Var.s(f14VarQ);
        if (!wl0Var.B() ? false : ((ue2) wl0Var.X).r(thS)) {
            return;
        }
        wl0Var.a(thS);
        if (wl0Var.B()) {
            return;
        }
        wl0Var.q();
    }
}
