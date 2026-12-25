package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zb2 implements fo2 {
    public final int a;
    public final int b;

    public zb2(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i >= 0 && i2 >= 0) {
            return;
        }
        wv3.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.");
    }

    @Override // defpackage.fo2
    public final void a(op2 op2Var) {
        int i = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = i + 1;
            int i4 = op2Var.b;
            if (i4 <= i3) {
                i = i4;
                break;
            }
            i = (Character.isHighSurrogate(op2Var.b((i4 - i3) + (-1))) && Character.isLowSurrogate(op2Var.b(op2Var.b - i3))) ? i + 2 : i3;
        }
        int iC = 0;
        for (int i5 = 0; i5 < this.b; i5++) {
            int i6 = iC + 1;
            int i7 = op2Var.c;
            vp vpVar = (vp) op2Var.f;
            if (i7 + i6 >= vpVar.c()) {
                iC = vpVar.c() - op2Var.c;
                break;
            }
            iC = (Character.isHighSurrogate(op2Var.b((op2Var.c + i6) + (-1))) && Character.isLowSurrogate(op2Var.b(op2Var.c + i6))) ? iC + 2 : i6;
        }
        int i8 = op2Var.c;
        op2Var.a(i8, iC + i8);
        int i9 = op2Var.b;
        op2Var.a(i9 - i, i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zb2)) {
            return false;
        }
        zb2 zb2Var = (zb2) obj;
        return this.a == zb2Var.a && this.b == zb2Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return kq5.k(this.a, this.b, "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=", ", lengthAfterCursor=", ")");
    }
}
