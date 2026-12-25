package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class dz3 extends qu4 {
    @Override // defpackage.qu4
    public final ku4 d() {
        ez3 ez3Var = new ez3(0);
        ez3Var.j0 = hz3.U;
        ez3Var.k0 = true;
        return ez3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dz3 ? (dz3) obj : null) != null;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ez3 ez3Var = (ez3) ku4Var;
        ez3Var.j0 = hz3.U;
        ez3Var.k0 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (hz3.U.hashCode() * 31);
    }
}
