package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a92 extends ku4 implements kj2 {
    public final nx4 i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;

    public a92(nx4 nx4Var) {
        this.i0 = nx4Var;
    }

    @Override // defpackage.ku4
    public final void P0() {
        t7a.e(L0(), null, null, new r3(this, null, 17), 3);
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        w64Var.a();
        cm0 cm0Var = w64Var.U;
        if (this.j0) {
            lj2.x0(w64Var, ef1.b(0.3f, ef1.b), 0L, cm0Var.d(), 0.0f, null, 0, 122);
        } else if (this.k0 || this.l0) {
            lj2.x0(w64Var, ef1.b(0.1f, ef1.b), 0L, cm0Var.d(), 0.0f, null, 0, 122);
        }
    }
}
