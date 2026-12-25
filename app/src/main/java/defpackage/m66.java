package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m66 extends w04 {
    public final x04 b0;

    public m66(x04 x04Var) {
        this.b0 = x04Var;
    }

    @Override // defpackage.w04
    public final boolean r() {
        return false;
    }

    @Override // defpackage.w04
    public final void s(Throwable th) {
        Object objS = q().S();
        boolean z = objS instanceof hi1;
        x04 x04Var = this.b0;
        if (z) {
            x04Var.j(fy9.c(((hi1) objS).a));
        } else {
            x04Var.j(l99.b(objS));
        }
    }
}
