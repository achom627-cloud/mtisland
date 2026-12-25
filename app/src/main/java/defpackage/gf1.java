package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gf1 {
    public final long a;
    public final int b;
    public final Integer c;

    public /* synthetic */ gf1(int i, int i2, long j) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? -1 : i, (Integer) null);
    }

    public static gf1 a(gf1 gf1Var, long j, int i, Integer num, int i2) {
        if ((i2 & 1) != 0) {
            j = gf1Var.a;
        }
        if ((i2 & 2) != 0) {
            i = gf1Var.b;
        }
        if ((i2 & 4) != 0) {
            num = gf1Var.c;
        }
        return new gf1(j, i, num);
    }

    public final long b(boolean z) {
        Integer num;
        int iIntValue = this.b;
        if (z && (num = this.c) != null) {
            iIntValue = num.intValue();
        }
        return hw4.b(iIntValue);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gf1)) {
            return false;
        }
        gf1 gf1Var = (gf1) obj;
        return this.a == gf1Var.a && this.b == gf1Var.b && oz3.d(this.c, gf1Var.c);
    }

    public final int hashCode() {
        int iX = hi0.x(this.b, Long.hashCode(this.a) * 31, 31);
        Integer num = this.c;
        return iX + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "ColorCombinationOneDayNight(id=" + this.a + ", colorOneDay=" + this.b + ", colorOneNight=" + this.c + ")";
    }

    public gf1(long j, int i, Integer num) {
        this.a = j;
        this.b = i;
        this.c = num;
    }
}
