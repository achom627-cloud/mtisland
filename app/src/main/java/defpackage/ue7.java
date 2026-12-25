package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ue7 extends qu4 {
    public final nx4 b;
    public final boolean c;
    public final d03 d;

    public ue7(nx4 nx4Var, boolean z, d03 d03Var) {
        this.b = nx4Var;
        this.c = z;
        this.d = d03Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        we7 we7Var = new we7();
        we7Var.i0 = this.b;
        we7Var.j0 = this.c;
        we7Var.k0 = this.d;
        we7Var.o0 = Float.NaN;
        we7Var.p0 = Float.NaN;
        return we7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ue7)) {
            return false;
        }
        ue7 ue7Var = (ue7) obj;
        return oz3.d(this.b, ue7Var.b) && this.c == ue7Var.c && oz3.d(this.d, ue7Var.d);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        we7 we7Var = (we7) ku4Var;
        we7Var.i0 = this.b;
        boolean z = we7Var.j0;
        boolean z2 = this.c;
        if (z != z2) {
            k8a.b(we7Var);
        }
        we7Var.j0 = z2;
        we7Var.k0 = this.d;
        if (we7Var.n0 == null && !Float.isNaN(we7Var.p0)) {
            we7Var.n0 = pk4.a(we7Var.p0);
        }
        if (we7Var.m0 != null || Float.isNaN(we7Var.o0)) {
            return;
        }
        we7Var.m0 = pk4.a(we7Var.o0);
    }

    public final int hashCode() {
        return this.d.hashCode() + kq5.g(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.b + ", checked=" + this.c + ", animationSpec=" + this.d + ")";
    }
}
