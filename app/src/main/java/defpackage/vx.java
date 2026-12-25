package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vx implements rl0 {
    public final ux[] U;

    public vx(ux[] uxVarArr) {
        this.U = uxVarArr;
    }

    @Override // defpackage.rl0
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (ux uxVar : this.U) {
            mf2 mf2Var = uxVar.c0;
            if (mf2Var == null) {
                oz3.i("handle");
                throw null;
            }
            mf2Var.a();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.U + ']';
    }
}
