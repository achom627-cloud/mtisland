package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t97 implements q97 {
    public final long U;
    public final /* synthetic */ u97 V;

    public t97(u97 u97Var, long j) {
        this.V = u97Var;
        this.U = j;
    }

    @Override // defpackage.q97
    public final p97 B0() {
        return h9a.b(this.V);
    }

    @Override // defpackage.q97
    public final long i(c64 c64Var) {
        c64 c64Var2 = (c64) this.V.l0.getValue();
        if (c64Var2 != null) {
            if (c64Var2.F()) {
                return c64Var.z(c64Var2.c(this.U));
            }
            return 0L;
        }
        yv3.d("Tried to open context menu before the anchor was placed.");
        ev2.q();
        return 0L;
    }

    @Override // defpackage.q97
    public final x16 p(c64 c64Var) {
        return nv9.c(i(c64Var), 0L);
    }
}
