package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class jz3 extends qu4 {
    @Override // defpackage.qu4
    public final ku4 d() {
        lz3 lz3Var = new lz3(0);
        lz3Var.j0 = hz3.V;
        lz3Var.k0 = true;
        return lz3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jz3 ? (jz3) obj : null) != null;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        lz3 lz3Var = (lz3) ku4Var;
        lz3Var.j0 = hz3.V;
        lz3Var.k0 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (hz3.V.hashCode() * 31);
    }
}
