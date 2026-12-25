package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s08 extends qu4 {
    public final float b;

    public s08(float f) {
        this.b = f;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        v08 v08Var = new v08();
        v08Var.i0 = this.b;
        return v08Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s08) && Float.compare(this.b, ((s08) obj).b) == 0;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ((v08) ku4Var).i0 = this.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return uq1.j("ZIndexElement(zIndex=", this.b, ")");
    }
}
