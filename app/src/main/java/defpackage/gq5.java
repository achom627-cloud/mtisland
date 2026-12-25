package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gq5 extends qu4 {
    public final fg b;

    public gq5(fg fgVar) {
        this.b = fgVar;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new hq5(this.b, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gq5) && this.b.equals(((gq5) obj).b);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        hq5 hq5Var = (hq5) ku4Var;
        fg fgVar = hq5Var.j0;
        fg fgVar2 = this.b;
        if (oz3.d(fgVar, fgVar2)) {
            return;
        }
        hq5Var.j0 = fgVar2;
        if (hq5Var.k0) {
            hq5Var.Z0();
        }
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.b.b * 31);
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.b + ", overrideDescendants=false)";
    }
}
