package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class vf5 extends qu4 {
    public final wf5 b;

    public vf5(wf5 wf5Var) {
        this.b = wf5Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        xf5 xf5Var = new xf5();
        xf5Var.i0 = this.b;
        return xf5Var;
    }

    public final boolean equals(Object obj) {
        vf5 vf5Var = obj instanceof vf5 ? (vf5) obj : null;
        if (vf5Var == null) {
            return false;
        }
        return oz3.d(this.b, vf5Var.b);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((xf5) ku4Var).i0 = this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
