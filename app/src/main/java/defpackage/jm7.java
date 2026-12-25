package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jm7 implements fy7 {
    public final fy7 a;
    public final fy7 b;

    public jm7(fy7 fy7Var, fy7 fy7Var2) {
        this.a = fy7Var;
        this.b = fy7Var2;
    }

    @Override // defpackage.fy7
    public final int a(dc2 dc2Var) {
        return Math.max(this.a.a(dc2Var), this.b.a(dc2Var));
    }

    @Override // defpackage.fy7
    public final int b(dc2 dc2Var) {
        return Math.max(this.a.b(dc2Var), this.b.b(dc2Var));
    }

    @Override // defpackage.fy7
    public final int c(dc2 dc2Var, d64 d64Var) {
        return Math.max(this.a.c(dc2Var, d64Var), this.b.c(dc2Var, d64Var));
    }

    @Override // defpackage.fy7
    public final int d(dc2 dc2Var, d64 d64Var) {
        return Math.max(this.a.d(dc2Var, d64Var), this.b.d(dc2Var, d64Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jm7)) {
            return false;
        }
        jm7 jm7Var = (jm7) obj;
        return oz3.d(jm7Var.a, this.a) && oz3.d(jm7Var.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ")";
    }
}
