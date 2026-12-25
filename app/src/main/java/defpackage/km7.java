package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class km7 extends qu4 {
    public final fy7 b;

    public km7(fy7 fy7Var) {
        this.b = fy7Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        lm7 lm7Var = new lm7();
        lm7Var.k0 = this.b;
        return lm7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof km7) {
            return oz3.d(((km7) obj).b, this.b);
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        lm7 lm7Var = (lm7) ku4Var;
        fy7 fy7Var = lm7Var.k0;
        fy7 fy7Var2 = this.b;
        if (oz3.d(fy7Var2, fy7Var)) {
            return;
        }
        lm7Var.k0 = fy7Var2;
        lm7Var.Y0();
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
