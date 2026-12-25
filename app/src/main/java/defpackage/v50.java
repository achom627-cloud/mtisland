package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v50 extends qu4 {
    public final float b;
    public final ex6 c;
    public final mo6 d;

    public v50(float f, ex6 ex6Var, mo6 mo6Var) {
        this.b = f;
        this.c = ex6Var;
        this.d = mo6Var;
    }

    @Override // defpackage.qu4
    public final ku4 d() {
        return new u50(this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v50)) {
            return false;
        }
        v50 v50Var = (v50) obj;
        return ch2.b(this.b, v50Var.b) && this.c.equals(v50Var.c) && oz3.d(this.d, v50Var.d);
    }

    @Override // defpackage.qu4
    public final void g(ku4 ku4Var) {
        u50 u50Var = (u50) ku4Var;
        float f = u50Var.l0;
        nc0 nc0Var = u50Var.o0;
        float f2 = this.b;
        if (!ch2.b(f, f2)) {
            u50Var.l0 = f2;
            nc0Var.X0();
        }
        ex6 ex6Var = u50Var.m0;
        ex6 ex6Var2 = this.c;
        if (!oz3.d(ex6Var, ex6Var2)) {
            u50Var.m0 = ex6Var2;
            nc0Var.X0();
        }
        mo6 mo6Var = u50Var.n0;
        mo6 mo6Var2 = this.d;
        if (oz3.d(mo6Var, mo6Var2)) {
            return;
        }
        u50Var.n0 = mo6Var2;
        nc0Var.X0();
        o1a.c(u50Var);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (Float.hashCode(this.b) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ch2.c(this.b) + ", brush=" + this.c + ", shape=" + this.d + ")";
    }
}
