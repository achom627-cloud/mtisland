package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tm6 implements fo2 {
    public final int a;
    public final int b;

    public tm6(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.fo2
    public final void a(op2 op2Var) {
        boolean z = op2Var.d != -1;
        vp vpVar = (vp) op2Var.f;
        if (z) {
            op2Var.d = -1;
            op2Var.e = -1;
        }
        int iC = xu9.c(this.a, 0, vpVar.c());
        int iC2 = xu9.c(this.b, 0, vpVar.c());
        if (iC != iC2) {
            if (iC < iC2) {
                op2Var.e(iC, iC2);
            } else {
                op2Var.e(iC2, iC);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tm6)) {
            return false;
        }
        tm6 tm6Var = (tm6) obj;
        return this.a == tm6Var.a && this.b == tm6Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return kq5.k(this.a, this.b, "SetComposingRegionCommand(start=", ", end=", ")");
    }
}
