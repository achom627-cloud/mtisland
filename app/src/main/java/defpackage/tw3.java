package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class tw3 extends qu4 {
    public final fy7 b;

    public tw3(fy7 fy7Var) {
        this.b = fy7Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new uw3(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tw3) {
            return oz3.d(((tw3) obj).b, this.b);
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        uw3 uw3Var = (uw3) ku4Var;
        fy7 fy7Var = uw3Var.k0;
        fy7 fy7Var2 = this.b;
        if (oz3.d(fy7Var2, fy7Var)) {
            return;
        }
        uw3Var.k0 = fy7Var2;
        uw3Var.Y0();
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
