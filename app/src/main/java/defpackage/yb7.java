package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class yb7 extends qu4 {
    public final hd7 b;

    public yb7(hd7 hd7Var) {
        this.b = hd7Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new zb7(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yb7)) {
            return false;
        }
        return oz3.d(this.b, ((yb7) obj).b);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        zb7 zb7Var = (zb7) ku4Var;
        zb7Var.getClass();
        hd7 hd7VarC = haa.c(this.b, x99.h(zb7Var).t0);
        zb7Var.X0(hd7VarC, (m53) d39.b(zb7Var, ol1.k));
        xb7 xb7Var = zb7Var.k0;
        if (xb7Var == null) {
            throw j33.d("Min size state is not set.");
        }
        xb7.a(xb7Var, null, null, hd7VarC, 23);
        k8a.b(zb7Var);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
