package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class zr0 extends qu4 {
    public final x83 b;
    public final long c;

    public zr0(long j, x83 x83Var) {
        x83Var.getClass();
        this.b = x83Var;
        this.c = j;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        x83 x83Var = this.b;
        x83Var.getClass();
        as0 as0Var = new as0();
        as0Var.i0 = x83Var;
        as0Var.j0 = this.c;
        return as0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zr0)) {
            return false;
        }
        zr0 zr0Var = (zr0) obj;
        return oz3.d(this.b, zr0Var.b) && ef1.d(this.c, zr0Var.c);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        as0 as0Var = (as0) ku4Var;
        as0Var.getClass();
        x83 x83Var = this.b;
        x83Var.getClass();
        as0Var.i0 = x83Var;
        as0Var.j0 = this.c;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        int i = ef1.k;
        return Long.hashCode(this.c) + iHashCode;
    }

    public final String toString() {
        return "CapsuleFillElement(shape=" + this.b + ", color=" + ef1.j(this.c) + ")";
    }
}
