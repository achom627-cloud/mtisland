package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k74 extends qu4 {
    public final float b;
    public final boolean c;

    public k74(float f, boolean z) {
        this.b = f;
        this.c = z;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        l74 l74Var = new l74();
        l74Var.i0 = this.b;
        l74Var.j0 = this.c;
        return l74Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        k74 k74Var = obj instanceof k74 ? (k74) obj : null;
        return k74Var != null && this.b == k74Var.b && this.c == k74Var.c;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        l74 l74Var = (l74) ku4Var;
        l74Var.i0 = this.b;
        l74Var.j0 = this.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Float.hashCode(this.b) * 31);
    }
}
