package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ks7 extends qu4 {
    public final fi7 b;
    public final ai7 c;
    public final ys2 d;
    public final zw2 e;
    public final fq6 f;

    public ks7(fi7 fi7Var, ai7 ai7Var, ys2 ys2Var, zw2 zw2Var, fq6 fq6Var) {
        this.b = fi7Var;
        this.c = ai7Var;
        this.d = ys2Var;
        this.e = zw2Var;
        this.f = fq6Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        ms7 ms7Var = new ms7();
        ms7Var.i0 = this.c;
        ms7Var.j0 = this.d;
        ms7Var.k0 = this.e;
        ms7Var.l0 = this.f;
        return ms7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ks7) {
            ks7 ks7Var = (ks7) obj;
            return this.b == ks7Var.b && oz3.d(this.c, ks7Var.c) && this.d.equals(ks7Var.d) && oz3.d(this.e, ks7Var.e) && this.f == ks7Var.f;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ms7 ms7Var = (ms7) ku4Var;
        ms7Var.getClass();
        ms7Var.i0 = this.c;
        ms7Var.j0 = this.d;
        ms7Var.k0 = this.e;
        ms7Var.l0 = this.f;
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "VeilModifierElement(transition=" + this.b + ", veilAnimation=" + this.c + ", enter=" + this.d + ", exit=" + this.e + ", mutableTransformState=" + this.f + ")";
    }
}
