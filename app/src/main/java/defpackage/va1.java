package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class va1 extends qu4 {
    public final c60 b;

    public va1(c60 c60Var) {
        this.b = c60Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        ua1 ua1Var = new ua1();
        ua1Var.i0 = this.b;
        return ua1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof va1) {
            return this.b == ((va1) obj).b;
        }
        return false;
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        ua1 ua1Var = (ua1) ku4Var;
        ua1Var.i0 = this.b;
        o1a.c(ua1Var);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
