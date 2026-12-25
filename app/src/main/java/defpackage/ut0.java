package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ut0 extends qu4 {
    public final x83 b;
    public final long c;
    public final float d;
    public final x83 e;

    public ut0(x83 x83Var, long j, float f, x83 x83Var2) {
        x83Var.getClass();
        this.b = x83Var;
        this.c = j;
        this.d = f;
        this.e = x83Var2;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new vt0(this.b, this.c, this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut0)) {
            return false;
        }
        ut0 ut0Var = (ut0) obj;
        return oz3.d(this.b, ut0Var.b) && ef1.d(this.c, ut0Var.c) && ch2.b(this.d, ut0Var.d) && this.e.equals(ut0Var.e);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        vt0 vt0Var = (vt0) ku4Var;
        vt0Var.getClass();
        x83 x83Var = this.b;
        x83Var.getClass();
        vt0Var.i0 = x83Var;
        vt0Var.j0 = this.c;
        vt0Var.k0 = this.d;
        vt0Var.l0 = this.e;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        int i = ef1.k;
        return this.e.hashCode() + kq5.d(this.d, uq1.c(iHashCode, 31, this.c), 31);
    }

    public final String toString() {
        return "CapsuleOutlineElement(shape=" + this.b + ", color=" + ef1.j(this.c) + ", width=" + ch2.c(this.d) + ", widthScale=" + this.e + ")";
    }
}
