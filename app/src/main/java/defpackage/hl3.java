package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hl3 implements k64 {
    public final kb7 b;
    public final int c;
    public final vh7 d;
    public final x83 e;

    public hl3(kb7 kb7Var, int i, vh7 vh7Var, x83 x83Var) {
        this.b = kb7Var;
        this.c = i;
        this.d = vh7Var;
        this.e = x83Var;
    }

    @Override // defpackage.k64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        long j2;
        if (nn4Var.c0(in1.g(j)) < in1.h(j)) {
            j2 = j;
        } else {
            j2 = j;
            j = in1.a(j2, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        tl5 tl5VarE = nn4Var.e(j);
        int iMin = Math.min(tl5VarE.U, in1.h(j2));
        return vn4Var.p0(iMin, tl5VarE.V, lr2.U, new f01(iMin, 4, this, vn4Var, tl5VarE));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hl3) {
            hl3 hl3Var = (hl3) obj;
            if (this.b == hl3Var.b && this.c == hl3Var.c && this.d.equals(hl3Var.d) && oz3.d(this.e, hl3Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + hi0.x(this.c, this.b.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.b + ", cursorOffset=" + this.c + ", transformedText=" + this.d + ", textLayoutResultProvider=" + this.e + ")";
    }
}
