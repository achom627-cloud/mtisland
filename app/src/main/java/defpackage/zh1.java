package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zh1 implements fo2 {
    public final nm a;
    public final int b;

    public zh1(String str, int i) {
        this(new nm(str), i);
    }

    @Override // defpackage.fo2
    public final void a(op2 op2Var) {
        int i = op2Var.d;
        nm nmVar = this.a;
        if (i != -1) {
            op2Var.d(i, op2Var.e, nmVar.V);
        } else {
            op2Var.d(op2Var.b, op2Var.c, nmVar.V);
        }
        int i2 = op2Var.b;
        int i3 = op2Var.c;
        int i4 = i2 == i3 ? i3 : -1;
        int i5 = this.b;
        int iC = xu9.c(i5 > 0 ? (i4 + i5) - 1 : (i4 + i5) - nmVar.V.length(), 0, ((vp) op2Var.f).c());
        op2Var.f(iC, iC);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zh1)) {
            return false;
        }
        zh1 zh1Var = (zh1) obj;
        return oz3.d(this.a.V, zh1Var.a.V) && this.b == zh1Var.b;
    }

    public final int hashCode() {
        return (this.a.V.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return "CommitTextCommand(text='" + this.a.V + "', newCursorPosition=" + this.b + ")";
    }

    public zh1(nm nmVar, int i) {
        this.a = nmVar;
        this.b = i;
    }
}
