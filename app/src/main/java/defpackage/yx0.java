package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class yx0 extends qu4 {
    public final x83 b;
    public final long c;

    public yx0(long j, x83 x83Var) {
        x83Var.getClass();
        this.b = x83Var;
        this.c = j;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new zx0(this.c, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yx0)) {
            return false;
        }
        yx0 yx0Var = (yx0) obj;
        return oz3.d(this.b, yx0Var.b) && ef1.d(this.c, yx0Var.c) && Float.compare(1.5f, 1.5f) == 0 && ch2.b(0.0f, 0.0f);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        zx0 zx0Var = (zx0) ku4Var;
        zx0Var.getClass();
        x83 x83Var = this.b;
        x83Var.getClass();
        zx0Var.i0 = x83Var;
        zx0Var.j0 = this.c;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        int i = ef1.k;
        return Boolean.hashCode(true) + kq5.d(0.0f, kq5.d(1.5f, uq1.c(iHashCode, 961, this.c), 961), 31);
    }

    public final String toString() {
        String strJ = ef1.j(this.c);
        String strC = ch2.c(0.0f);
        StringBuilder sb = new StringBuilder("CapsuleShadowElement(shape=");
        sb.append(this.b);
        sb.append(", color=");
        sb.append(strJ);
        sb.append(", maxElevation=null, growth=1.5, radius=null, offsetY=");
        return kq5.q(sb, strC, ", cutOut=true)");
    }
}
