package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ap1 {
    public final long a;
    public long b;
    public final boolean c;
    public final float d;

    public ap1(float f, int i, long j, boolean z) {
        if ((i & 1) != 0) {
            j = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        z = (i & 4) != 0 ? false : z;
        f = (i & 8) != 0 ? 0.0f : f;
        this.a = j;
        this.b = 0L;
        this.c = z;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ap1)) {
            return false;
        }
        ap1 ap1Var = (ap1) obj;
        return ht6.a(this.a, ap1Var.a) && lx3.b(this.b, ap1Var.b) && this.c == ap1Var.c && Float.compare(this.d, ap1Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + kq5.g(uq1.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("ContentSizeAndPosition(size=", ht6.g(this.a), ", offset=", lx3.e(this.b), ", isText=");
        sbO.append(this.c);
        sbO.append(", inset=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
