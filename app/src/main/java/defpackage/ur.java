package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ur extends qu4 implements ok6 {
    public final boolean b;
    public final z83 c;

    public ur(z83 z83Var, boolean z) {
        this.b = z;
        this.c = z83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new yp1(this.b, false, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur)) {
            return false;
        }
        ur urVar = (ur) obj;
        return this.b == urVar.b && this.c == urVar.c;
    }

    @Override // defpackage.ok6
    public final nk6 f() {
        nk6 nk6Var = new nk6();
        nk6Var.W = this.b;
        this.c.n(nk6Var);
        return nk6Var;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        yp1 yp1Var = (yp1) ku4Var;
        yp1Var.i0 = this.b;
        yp1Var.k0 = this.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (Boolean.hashCode(this.b) * 31);
    }
}
