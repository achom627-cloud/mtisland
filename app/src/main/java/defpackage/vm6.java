package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vm6 implements fo2 {
    public final int a;
    public final int b;

    public vm6(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.fo2
    public final void a(op2 op2Var) {
        int iC = xu9.c(this.a, 0, ((vp) op2Var.f).c());
        int iC2 = xu9.c(this.b, 0, ((vp) op2Var.f).c());
        if (iC < iC2) {
            op2Var.f(iC, iC2);
        } else {
            op2Var.f(iC2, iC);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vm6)) {
            return false;
        }
        vm6 vm6Var = (vm6) obj;
        return this.a == vm6Var.a && this.b == vm6Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return kq5.k(this.a, this.b, "SetSelectionCommand(start=", ", end=", ")");
    }
}
