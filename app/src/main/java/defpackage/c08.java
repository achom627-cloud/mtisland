package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class c08 extends qu4 {
    public final me2 b;
    public final boolean c;
    public final n93 d;
    public final Object e;

    public c08(me2 me2Var, boolean z, n93 n93Var, Object obj) {
        this.b = me2Var;
        this.c = z;
        this.d = n93Var;
        this.e = obj;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        d08 d08Var = new d08();
        d08Var.i0 = this.b;
        d08Var.j0 = this.c;
        d08Var.k0 = this.d;
        return d08Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c08.class != obj.getClass()) {
            return false;
        }
        c08 c08Var = (c08) obj;
        return this.b == c08Var.b && this.c == c08Var.c && oz3.d(this.e, c08Var.e);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        d08 d08Var = (d08) ku4Var;
        d08Var.i0 = this.b;
        d08Var.j0 = this.c;
        d08Var.k0 = this.d;
    }

    public final int hashCode() {
        return this.e.hashCode() + kq5.g(this.b.hashCode() * 31, 31, this.c);
    }
}
