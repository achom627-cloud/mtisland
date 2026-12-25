package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class it6 extends qu4 {
    public final d03 b;
    public final b30 c;

    public it6(d03 d03Var, b30 b30Var) {
        this.b = d03Var;
        this.c = b30Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new lt6(this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof it6)) {
            return false;
        }
        it6 it6Var = (it6) obj;
        return oz3.d(it6Var.b, this.b) && it6Var.c.equals(this.c);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        lt6 lt6Var = (lt6) ku4Var;
        lt6Var.j0 = this.b;
        lt6Var.k0 = this.c;
    }

    public final int hashCode() {
        return (this.c.hashCode() + (this.b.hashCode() * 31)) * 31;
    }
}
