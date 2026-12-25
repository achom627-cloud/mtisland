package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uh5 {
    public final uf a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;

    public uh5(uf ufVar, int i, int i2, int i3, int i4, float f, float f2) {
        this.a = ufVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = f;
        this.g = f2;
    }

    public final x16 a(x16 x16Var) {
        return x16Var.j((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(this.f)) & 4294967295L));
    }

    public final long b(long j, boolean z) {
        if (z) {
            long j2 = ad7.b;
            if (ad7.b(j, j2)) {
                return j2;
            }
        }
        int i = ad7.c;
        int i2 = this.b;
        return faa.a(((int) (j >> 32)) + i2, ((int) (j & 4294967295L)) + i2);
    }

    public final x16 c(x16 x16Var) {
        float f = -this.f;
        return x16Var.j((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
    }

    public final int d(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return xu9.c(i, i3, i2) - i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof uh5) {
            uh5 uh5Var = (uh5) obj;
            if (this.a == uh5Var.a && this.b == uh5Var.b && this.c == uh5Var.c && this.d == uh5Var.d && this.e == uh5Var.e && Float.compare(this.f, uh5Var.f) == 0 && Float.compare(this.g, uh5Var.g) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + kq5.d(this.f, hi0.x(this.e, hi0.x(this.d, hi0.x(this.c, hi0.x(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ParagraphInfo(paragraph=" + this.a + ", startIndex=" + this.b + ", endIndex=" + this.c + ", startLineIndex=" + this.d + ", endLineIndex=" + this.e + ", top=" + this.f + ", bottom=" + this.g + ")";
    }
}
