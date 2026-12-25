package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dm1 {
    public final long a;
    public final int b;
    public final iu0 c;
    public final int d;
    public final int e;
    public final Integer f;
    public final Boolean g;
    public final ch2 h;
    public final hs1 i;
    public final jq3 j;
    public final Integer k;
    public final boolean l;

    public dm1(long j, int i, iu0 iu0Var, int i2, int i3, Integer num, Integer num2, int i4) {
        this(j, i, iu0Var, (i4 & 8) != 0 ? R.drawable.ic_test_dot_8 : i2, (i4 & 16) != 0 ? 344 : i3, (i4 & 32) != 0 ? null : num, null, null, j69.a, null, (i4 & 1024) != 0 ? null : num2, false);
    }

    public static dm1 a(dm1 dm1Var, long j, iu0 iu0Var, Boolean bool, ch2 ch2Var, hs1 hs1Var, jq3 jq3Var, boolean z, int i) {
        long j2 = (i & 1) != 0 ? dm1Var.a : j;
        int i2 = dm1Var.b;
        iu0 iu0Var2 = (i & 4) != 0 ? dm1Var.c : iu0Var;
        int i3 = dm1Var.d;
        int i4 = dm1Var.e;
        Integer num = dm1Var.f;
        Boolean bool2 = (i & 64) != 0 ? dm1Var.g : bool;
        ch2 ch2Var2 = (i & 128) != 0 ? dm1Var.h : ch2Var;
        hs1 hs1Var2 = (i & 256) != 0 ? dm1Var.i : hs1Var;
        jq3 jq3Var2 = (i & 512) != 0 ? dm1Var.j : jq3Var;
        Integer num2 = dm1Var.k;
        boolean z2 = (i & 2048) != 0 ? dm1Var.l : z;
        iu0Var2.getClass();
        hs1Var2.getClass();
        return new dm1(j2, i2, iu0Var2, i3, i4, num, bool2, ch2Var2, hs1Var2, jq3Var2, num2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dm1)) {
            return false;
        }
        dm1 dm1Var = (dm1) obj;
        return this.a == dm1Var.a && this.b == dm1Var.b && this.c == dm1Var.c && this.d == dm1Var.d && this.e == dm1Var.e && oz3.d(this.f, dm1Var.f) && oz3.d(this.g, dm1Var.g) && oz3.d(this.h, dm1Var.h) && this.i == dm1Var.i && this.j == dm1Var.j && oz3.d(this.k, dm1Var.k) && this.l == dm1Var.l;
    }

    public final int hashCode() {
        int iX = hi0.x(this.e, hi0.x(this.d, (this.c.hashCode() + hi0.x(this.b, Long.hashCode(this.a) * 31, 31)) * 31, 31), 31);
        Integer num = this.f;
        int iHashCode = (iX + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.g;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        ch2 ch2Var = this.h;
        int iHashCode3 = (this.i.hashCode() + ((iHashCode2 + (ch2Var == null ? 0 : Float.hashCode(ch2Var.U))) * 31)) * 31;
        jq3 jq3Var = this.j;
        int iHashCode4 = (iHashCode3 + (jq3Var == null ? 0 : jq3Var.hashCode())) * 31;
        Integer num2 = this.k;
        return Boolean.hashCode(this.l) + ((iHashCode4 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ConfigSettings(contentId=" + this.a + ", preview=" + this.b + ", type=" + this.c + ", iconResourceId=" + this.d + ", lottieResourceId=" + this.e + ", textResource=" + this.f + ", crossAvailable=" + this.g + ", crossLength=" + this.h + ", crossCutout=" + this.i + ", defaultAnimation=" + this.j + ", previewLottie=" + this.k + ", isDefault=" + this.l + ")";
    }

    public dm1(long j, int i, iu0 iu0Var, int i2, int i3, Integer num, Boolean bool, ch2 ch2Var, hs1 hs1Var, jq3 jq3Var, Integer num2, boolean z) {
        iu0Var.getClass();
        hs1Var.getClass();
        this.a = j;
        this.b = i;
        this.c = iu0Var;
        this.d = i2;
        this.e = i3;
        this.f = num;
        this.g = bool;
        this.h = ch2Var;
        this.i = hs1Var;
        this.j = jq3Var;
        this.k = num2;
        this.l = z;
    }
}
