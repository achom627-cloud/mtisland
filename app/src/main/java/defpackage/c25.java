package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
final class c25 extends qu4 {
    public final y15 b;
    public final b25 c;

    public c25(y15 y15Var, b25 b25Var) {
        this.b = y15Var;
        this.c = b25Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new f25(this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c25)) {
            return false;
        }
        c25 c25Var = (c25) obj;
        return oz3.d(c25Var.b, this.b) && oz3.d(c25Var.c, this.c);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        f25 f25Var = (f25) ku4Var;
        f25Var.i0 = this.b;
        b25 b25Var = f25Var.j0;
        if (b25Var.a == f25Var) {
            b25Var.a = null;
            b25Var.d = null;
            b25Var.c = oc9.a;
        }
        b25 b25Var2 = this.c;
        if (b25Var2 == null) {
            f25Var.j0 = new b25();
        } else if (b25Var2 != b25Var) {
            f25Var.j0 = b25Var2;
        }
        if (f25Var.h0) {
            b25 b25Var3 = f25Var.j0;
            b25Var3.a = f25Var;
            b25Var3.b = null;
            f25Var.k0 = null;
            b25Var3.c = new nz2(26, f25Var);
            b25Var3.d = f25Var.L0();
        }
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        b25 b25Var = this.c;
        return iHashCode + (b25Var != null ? b25Var.hashCode() : 0);
    }
}
