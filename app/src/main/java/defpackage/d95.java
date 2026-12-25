package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d95 implements p34 {
    public final m74 a = u8a.d(ya4.U, new e04(29, this));

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        rl6 rl6VarC = c();
        bl1 bl1VarA = v82Var.A(rl6VarC);
        int i = bl1VarA.i(c());
        if (i != -1) {
            throw new xl6(kq5.n("Unexpected index ", i));
        }
        bl1VarA.p(rl6VarC);
        return mm7.a;
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return (rl6) this.a.getValue();
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        obj.getClass();
        e27Var.a(c()).w(c());
    }
}
