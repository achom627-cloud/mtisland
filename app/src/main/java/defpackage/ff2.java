package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class ff2 extends qu4 {
    public final g84 b;

    public ff2(g84 g84Var) {
        this.b = g84Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        gf2 gf2Var = new gf2();
        gf2Var.i0 = this.b;
        return gf2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ff2) && oz3.d(this.b, ((ff2) obj).b);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        gf2 gf2Var = (gf2) ku4Var;
        g84 g84Var = gf2Var.i0;
        g84 g84Var2 = this.b;
        if (oz3.d(g84Var, g84Var2) || !gf2Var.U.h0) {
            return;
        }
        g84 g84Var3 = gf2Var.i0;
        g84Var3.e();
        g84Var3.d = null;
        g84Var3.b = -1;
        g84Var2.k = gf2Var;
        gf2Var.i0 = g84Var2;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsElement(animator=" + this.b + ")";
    }
}
