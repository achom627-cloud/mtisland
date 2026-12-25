package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class um6 implements fo2 {
    public final nm a;
    public final int b;

    public um6(String str, int i) {
        this.a = new nm(str);
        this.b = i;
    }

    @Override // defpackage.fo2
    public final void a(op2 op2Var) {
        int i = op2Var.d;
        nm nmVar = this.a;
        if (i != -1) {
            int i2 = op2Var.e;
            String str = nmVar.V;
            String str2 = nmVar.V;
            op2Var.d(i, i2, str);
            if (str2.length() > 0) {
                op2Var.e(i, str2.length() + i);
            }
        } else {
            int i3 = op2Var.b;
            int i4 = op2Var.c;
            String str3 = nmVar.V;
            String str4 = nmVar.V;
            op2Var.d(i3, i4, str3);
            if (str4.length() > 0) {
                op2Var.e(i3, str4.length() + i3);
            }
        }
        int i5 = op2Var.b;
        int i6 = op2Var.c;
        int i7 = i5 == i6 ? i6 : -1;
        int i8 = this.b;
        int iC = xu9.c(i8 > 0 ? (i7 + i8) - 1 : (i7 + i8) - nmVar.V.length(), 0, ((vp) op2Var.f).c());
        op2Var.f(iC, iC);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof um6)) {
            return false;
        }
        um6 um6Var = (um6) obj;
        return oz3.d(this.a.V, um6Var.a.V) && this.b == um6Var.b;
    }

    public final int hashCode() {
        return (this.a.V.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return "SetComposingTextCommand(text='" + this.a.V + "', newCursorPosition=" + this.b + ")";
    }
}
