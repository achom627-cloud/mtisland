package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ok<S> extends qu4 {
    public final ai7 b;
    public final oy4 c;
    public final sk d;

    public ok(ai7 ai7Var, oy4 oy4Var, sk skVar) {
        this.b = ai7Var;
        this.c = oy4Var;
        this.d = skVar;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new rk(this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ok)) {
            return false;
        }
        ok okVar = (ok) obj;
        return oz3.d(okVar.b, this.b) && okVar.c.equals(this.c);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        rk rkVar = (rk) ku4Var;
        rkVar.j0 = this.b;
        rkVar.k0 = this.c;
        rkVar.l0 = this.d;
    }

    public final int hashCode() {
        int iHashCode = this.d.hashCode() * 31;
        ai7 ai7Var = this.b;
        return this.c.hashCode() + ((iHashCode + (ai7Var != null ? ai7Var.hashCode() : 0)) * 31);
    }
}
