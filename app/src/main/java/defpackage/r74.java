package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r74 extends qu4 {
    public final d03 b;
    public final xy6 c;
    public final d03 d;

    public r74(d03 d03Var, xy6 xy6Var, d03 d03Var2) {
        this.b = d03Var;
        this.c = xy6Var;
        this.d = d03Var2;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        s74 s74Var = new s74();
        s74Var.i0 = this.b;
        s74Var.j0 = this.c;
        s74Var.k0 = this.d;
        return s74Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r74)) {
            return false;
        }
        r74 r74Var = (r74) obj;
        return this.b.equals(r74Var.b) && this.c.equals(r74Var.c) && this.d.equals(r74Var.d);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        s74 s74Var = (s74) ku4Var;
        s74Var.i0 = this.b;
        s74Var.j0 = this.c;
        s74Var.k0 = this.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.b + ", placementSpec=" + this.c + ", fadeOutSpec=" + this.d + ")";
    }
}
