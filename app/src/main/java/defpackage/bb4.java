package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class bb4 extends qu4 {
    public final jf b;
    public final hb4 c;
    public final rb7 d;

    public bb4(jf jfVar, hb4 hb4Var, rb7 rb7Var) {
        this.b = jfVar;
        this.c = hb4Var;
        this.d = rb7Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new cb4(this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bb4) {
            bb4 bb4Var = (bb4) obj;
            return oz3.d(this.b, bb4Var.b) && this.c == bb4Var.c && this.d == bb4Var.d;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) throws Throwable {
        cb4 cb4Var = (cb4) ku4Var;
        if (cb4Var.h0) {
            cb4Var.i0.g();
            cb4Var.i0.k(cb4Var);
        }
        jf jfVar = this.b;
        cb4Var.i0 = jfVar;
        if (cb4Var.h0) {
            if (jfVar.a != null) {
                yv3.c("Expected textInputModifierNode to be null");
            }
            jfVar.a = cb4Var;
        }
        cb4Var.j0 = this.c;
        cb4Var.k0 = this.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.b + ", legacyTextFieldState=" + this.c + ", textFieldSelectionManager=" + this.d + ")";
    }
}
