package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class k77 extends qu4 {
    public final z83 b;

    public k77(z83 z83Var) {
        this.b = z83Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        l77 l77Var = new l77(tv9.a);
        l77Var.l0 = this.b;
        return l77Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k77) {
            return this.b == ((k77) obj).b;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        l77 l77Var = (l77) ku4Var;
        z83 z83Var = l77Var.l0;
        z83 z83Var2 = this.b;
        if (z83Var != z83Var2) {
            l77Var.l0 = z83Var2;
            cz7 cz7Var = l77Var.m0;
            if (cz7Var != null) {
                fy7 fy7Var = (fy7) z83Var2.n(cz7Var);
                if (oz3.d(fy7Var, l77Var.k0)) {
                    return;
                }
                l77Var.k0 = fy7Var;
                l77Var.Y0();
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
