package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class if1 {
    public final long a;
    public int b;
    public int c;
    public Integer d;
    public Integer e;

    public /* synthetic */ if1(int i, int i2, int i3, long j) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? -1 : i, (i3 & 4) != 0 ? -65536 : i2, null, null);
    }

    public static if1 a(if1 if1Var, int i) {
        long j = (i & 1) != 0 ? if1Var.a : 0L;
        int i2 = if1Var.b;
        int i3 = if1Var.c;
        Integer num = if1Var.d;
        Integer num2 = if1Var.e;
        if1Var.getClass();
        return new if1(j, i2, i3, num, num2);
    }

    public final long b(boolean z) {
        Integer num;
        return hw4.b((!z || (num = this.d) == null) ? this.b : num.intValue());
    }

    public final long c(boolean z) {
        Integer num;
        return hw4.b((!z || (num = this.e) == null) ? this.c : num.intValue());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof if1)) {
            return false;
        }
        if1 if1Var = (if1) obj;
        return this.a == if1Var.a && this.b == if1Var.b && this.c == if1Var.c && oz3.d(this.d, if1Var.d) && oz3.d(this.e, if1Var.e);
    }

    public final int hashCode() {
        int iX = hi0.x(this.c, hi0.x(this.b, Long.hashCode(this.a) * 31, 31), 31);
        Integer num = this.d;
        int iHashCode = (iX + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "ColorCombinationTwoDayNight(id=" + this.a + ", colorOneDay=" + this.b + ", colorTwoDay=" + this.c + ", colorOneNight=" + this.d + ", colorTwoNight=" + this.e + ")";
    }

    public if1(long j, int i, int i2, Integer num, Integer num2) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = num;
        this.e = num2;
    }
}
