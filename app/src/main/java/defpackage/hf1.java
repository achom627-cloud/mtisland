package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hf1 {
    public final long a;
    public final int b;
    public final int c;
    public final int d;
    public final Integer e;
    public final Integer f;
    public final Integer g;

    public /* synthetic */ hf1(int i, int i2, int i3, int i4, long j) {
        this((i4 & 1) != 0 ? 0L : j, (i4 & 2) != 0 ? -1 : i, (i4 & 4) != 0 ? -65536 : i2, (i4 & 8) != 0 ? -256 : i3, null, null, null);
    }

    public static hf1 a(hf1 hf1Var, long j, int i, int i2, int i3, Integer num, Integer num2, Integer num3, int i4) {
        if ((i4 & 1) != 0) {
            j = hf1Var.a;
        }
        long j2 = j;
        if ((i4 & 2) != 0) {
            i = hf1Var.b;
        }
        int i5 = i;
        if ((i4 & 4) != 0) {
            i2 = hf1Var.c;
        }
        int i6 = i2;
        if ((i4 & 8) != 0) {
            i3 = hf1Var.d;
        }
        int i7 = i3;
        if ((i4 & 16) != 0) {
            num = hf1Var.e;
        }
        return new hf1(j2, i5, i6, i7, num, (i4 & 32) != 0 ? hf1Var.f : num2, (i4 & 64) != 0 ? hf1Var.g : num3);
    }

    public final long b(boolean z) {
        Integer num;
        int iIntValue = this.d;
        if (z && (num = this.g) != null) {
            iIntValue = num.intValue();
        }
        return hw4.b(iIntValue);
    }

    public final long c(boolean z) {
        Integer num;
        int iIntValue = this.b;
        if (z && (num = this.e) != null) {
            iIntValue = num.intValue();
        }
        return hw4.b(iIntValue);
    }

    public final long d(boolean z) {
        Integer num;
        int iIntValue = this.c;
        if (z && (num = this.f) != null) {
            iIntValue = num.intValue();
        }
        return hw4.b(iIntValue);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf1)) {
            return false;
        }
        hf1 hf1Var = (hf1) obj;
        return this.a == hf1Var.a && this.b == hf1Var.b && this.c == hf1Var.c && this.d == hf1Var.d && oz3.d(this.e, hf1Var.e) && oz3.d(this.f, hf1Var.f) && oz3.d(this.g, hf1Var.g);
    }

    public final int hashCode() {
        int iX = hi0.x(this.d, hi0.x(this.c, hi0.x(this.b, Long.hashCode(this.a) * 31, 31), 31), 31);
        Integer num = this.e;
        int iHashCode = (iX + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.g;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "ColorCombinationThreeDayNight(id=" + this.a + ", colorOne=" + this.b + ", colorTwo=" + this.c + ", colorThree=" + this.d + ", colorOneNight=" + this.e + ", colorTwoNight=" + this.f + ", colorThreeNight=" + this.g + ")";
    }

    public hf1(long j, int i, int i2, int i3, Integer num, Integer num2, Integer num3) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = num;
        this.f = num2;
        this.g = num3;
    }
}
