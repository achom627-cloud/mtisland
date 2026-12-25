package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
@wl6
public final class la3 implements Comparable<la3> {
    public static final ka3 Companion = new ka3();
    public static final m74[] d0;
    public final int U;
    public final int V;
    public final int W;
    public final cx7 X;
    public final int Y;
    public final int Z;
    public final wu4 a0;
    public final int b0;
    public final long c0;

    static {
        tj2 tj2Var = new tj2(10);
        ya4 ya4Var = ya4.U;
        d0 = new m74[]{null, null, null, u8a.d(ya4Var, tj2Var), null, null, u8a.d(ya4Var, new tj2(11)), null, null};
        g82.a(0L);
    }

    public /* synthetic */ la3(int i, int i2, int i3, int i4, cx7 cx7Var, int i5, int i6, wu4 wu4Var, int i7, long j) {
        if (511 != (i & 511)) {
            mf9.d(i, 511, ja3.a.c());
            throw null;
        }
        this.U = i2;
        this.V = i3;
        this.W = i4;
        this.X = cx7Var;
        this.Y = i5;
        this.Z = i6;
        this.a0 = wu4Var;
        this.b0 = i7;
        this.c0 = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(la3 la3Var) {
        la3 la3Var2 = la3Var;
        la3Var2.getClass();
        return oz3.f(this.c0, la3Var2.c0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof la3)) {
            return false;
        }
        la3 la3Var = (la3) obj;
        return this.U == la3Var.U && this.V == la3Var.V && this.W == la3Var.W && this.X == la3Var.X && this.Y == la3Var.Y && this.Z == la3Var.Z && this.a0 == la3Var.a0 && this.b0 == la3Var.b0 && this.c0 == la3Var.c0;
    }

    public final int hashCode() {
        return Long.hashCode(this.c0) + hi0.x(this.b0, (this.a0.hashCode() + hi0.x(this.Z, hi0.x(this.Y, (this.X.hashCode() + hi0.x(this.W, hi0.x(this.V, Integer.hashCode(this.U) * 31, 31), 31)) * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        return "GMTDate(seconds=" + this.U + ", minutes=" + this.V + ", hours=" + this.W + ", dayOfWeek=" + this.X + ", dayOfMonth=" + this.Y + ", dayOfYear=" + this.Z + ", month=" + this.a0 + ", year=" + this.b0 + ", timestamp=" + this.c0 + ')';
    }

    public la3(int i, int i2, int i3, cx7 cx7Var, int i4, int i5, wu4 wu4Var, int i6, long j) {
        cx7Var.getClass();
        wu4Var.getClass();
        this.U = i;
        this.V = i2;
        this.W = i3;
        this.X = cx7Var;
        this.Y = i4;
        this.Z = i5;
        this.a0 = wu4Var;
        this.b0 = i6;
        this.c0 = j;
    }
}
