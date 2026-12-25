package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class s43 extends qu4 {
    public final r43 b;

    public s43(r43 r43Var) {
        this.b = r43Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        u43 u43Var = new u43();
        u43Var.i0 = this.b;
        return u43Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s43) && oz3.d(this.b, ((s43) obj).b);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        u43 u43Var = (u43) ku4Var;
        u43Var.i0.a.m(u43Var);
        r43 r43Var = this.b;
        u43Var.i0 = r43Var;
        r43Var.a.c(u43Var);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.b + ")";
    }
}
