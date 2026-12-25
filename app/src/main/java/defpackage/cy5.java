package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class cy5 extends qu4 {
    public final float b;

    public cy5(float f) {
        this.b = f;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new dy5(this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cy5) && Float.compare(this.b, ((cy5) obj).b) == 0;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        dy5 dy5Var = (dy5) ku4Var;
        dy5Var.getClass();
        dy5Var.i0 = this.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return uq1.j("PulseGlowFallbackElement(progress=", this.b, ")");
    }
}
