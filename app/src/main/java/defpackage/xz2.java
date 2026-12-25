package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class xz2 extends qu4 {
    public final me2 b;
    public final float c;

    public xz2(me2 me2Var, float f) {
        this.b = me2Var;
        this.c = f;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        yz2 yz2Var = new yz2();
        yz2Var.i0 = this.b;
        yz2Var.j0 = this.c;
        return yz2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xz2)) {
            return false;
        }
        xz2 xz2Var = (xz2) obj;
        return this.b == xz2Var.b && this.c == xz2Var.c;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        yz2 yz2Var = (yz2) ku4Var;
        yz2Var.i0 = this.b;
        yz2Var.j0 = this.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (this.b.hashCode() * 31);
    }
}
