package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z43 extends qb2 implements l95, kl1 {
    public final b53 k0;
    public s84 l0;

    public z43() {
        b53 b53Var = new b53(0, new mn(2, this, z43.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, 0, 1), 9);
        X0(b53Var);
        this.k0 = b53Var;
    }

    @Override // defpackage.l95
    public final void Q() {
        j26 j26Var = new j26();
        b79.a(this, new zy2(2, j26Var, this));
        s84 s84Var = (s84) j26Var.U;
        if (this.k0.c1().b()) {
            s84 s84Var2 = this.l0;
            if (s84Var2 != null) {
                s84Var2.b();
            }
            if (s84Var != null) {
                s84Var.a();
            } else {
                s84Var = null;
            }
            this.l0 = s84Var;
        }
    }
}
