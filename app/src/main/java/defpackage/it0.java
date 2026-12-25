package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class it0 extends qu4 {
    public final x83 b;
    public final rc4 c;

    public it0(x83 x83Var, rc4 rc4Var) {
        x83Var.getClass();
        this.b = x83Var;
        this.c = rc4Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new kt0(this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof it0)) {
            return false;
        }
        it0 it0Var = (it0) obj;
        return oz3.d(this.b, it0Var.b) && this.c.equals(it0Var.c);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        kt0 kt0Var = (kt0) ku4Var;
        kt0Var.getClass();
        x83 x83Var = this.b;
        x83Var.getClass();
        kt0Var.i0 = x83Var;
        kt0Var.j0 = this.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "CapsuleLightElement(shape=" + this.b + ", params=" + this.c + ", overContent=true)";
    }
}
