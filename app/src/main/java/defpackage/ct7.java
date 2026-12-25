package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ct7 implements k64 {
    public final kb7 b;
    public final int c;
    public final vh7 d;
    public final x83 e;

    public ct7(kb7 kb7Var, int i, vh7 vh7Var, x83 x83Var) {
        this.b = kb7Var;
        this.c = i;
        this.d = vh7Var;
        this.e = x83Var;
    }

    @Override // defpackage.k64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        tl5 tl5VarE = nn4Var.e(in1.a(j, 0, 0, 0, Integer.MAX_VALUE, 7));
        int iMin = Math.min(tl5VarE.V, in1.g(j));
        return vn4Var.p0(tl5VarE.U, iMin, lr2.U, new i00(this, tl5VarE, iMin));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ct7) {
            ct7 ct7Var = (ct7) obj;
            if (this.b == ct7Var.b && this.c == ct7Var.c && this.d.equals(ct7Var.d) && oz3.d(this.e, ct7Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + hi0.x(this.c, this.b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.b + ", cursorOffset=" + this.c + ", transformedText=" + this.d + ", textLayoutResultProvider=" + this.e + ")";
    }
}
