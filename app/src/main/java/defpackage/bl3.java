package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bl3 extends qu4 {
    public final z20 b;

    public bl3(z20 z20Var) {
        this.b = z20Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        cl3 cl3Var = new cl3();
        cl3Var.i0 = this.b;
        return cl3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        bl3 bl3Var = obj instanceof bl3 ? (bl3) obj : null;
        if (bl3Var == null) {
            return false;
        }
        return this.b.equals(bl3Var.b);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((cl3) ku4Var).i0 = this.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a);
    }
}
