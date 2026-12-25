package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class t08 extends qu4 {
    public final float b;
    public final Object c;

    public t08(Object obj, float f) {
        this.b = f;
        this.c = obj;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        u08 u08Var = new u08();
        u08Var.i0 = this.b;
        u08Var.j0 = this.c;
        return u08Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t08)) {
            return false;
        }
        t08 t08Var = (t08) obj;
        return t08Var.b == this.b && oz3.d(t08Var.c, this.c);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        u08 u08Var = (u08) ku4Var;
        u08Var.i0 = this.b;
        u08Var.j0 = this.c;
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.b) * 31;
        Object obj = this.c;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }
}
