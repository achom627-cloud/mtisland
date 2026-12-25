package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class pu3 extends qu4 {
    public final nx4 b;
    public final ru3 c;

    public pu3(nx4 nx4Var, ru3 ru3Var) {
        this.b = nx4Var;
        this.c = ru3Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        ob2 ob2VarA = this.c.a(this.b);
        qu3 qu3Var = new qu3();
        qu3Var.k0 = ob2VarA;
        qu3Var.X0(ob2VarA);
        return qu3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pu3)) {
            return false;
        }
        pu3 pu3Var = (pu3) obj;
        return oz3.d(this.b, pu3Var.b) && oz3.d(this.c, pu3Var.c);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        qu3 qu3Var = (qu3) ku4Var;
        ob2 ob2VarA = this.c.a(this.b);
        qu3Var.Y0(qu3Var.k0);
        qu3Var.k0 = ob2VarA;
        qu3Var.X0(ob2VarA);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
