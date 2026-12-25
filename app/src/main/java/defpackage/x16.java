package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x16 {
    public static final x16 e = new x16(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public x16(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static x16 b(x16 x16Var, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = x16Var.a;
        }
        float f3 = (i & 2) != 0 ? x16Var.b : Float.NEGATIVE_INFINITY;
        if ((i & 4) != 0) {
            f2 = x16Var.c;
        }
        return new x16(f, f3, f2, (i & 8) != 0 ? x16Var.d : Float.POSITIVE_INFINITY);
    }

    public final boolean a(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (fIntBitsToFloat >= this.a) & (fIntBitsToFloat < this.c) & (fIntBitsToFloat2 >= this.b) & (fIntBitsToFloat2 < this.d);
    }

    public final long c() {
        float f = this.c;
        float f2 = this.a;
        float fX = uq1.x(f, f2, 2.0f, f2);
        float f3 = this.b;
        float fX2 = uq1.x(this.d, f3, 2.0f, f3);
        return (((long) Float.floatToRawIntBits(fX)) << 32) | (((long) Float.floatToRawIntBits(fX2)) & 4294967295L);
    }

    public final long d() {
        float f = this.c - this.a;
        return (((long) Float.floatToRawIntBits(this.d - this.b)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public final long e() {
        return (((long) Float.floatToRawIntBits(this.a)) << 32) | (((long) Float.floatToRawIntBits(this.b)) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x16)) {
            return false;
        }
        x16 x16Var = (x16) obj;
        return Float.compare(this.a, x16Var.a) == 0 && Float.compare(this.b, x16Var.b) == 0 && Float.compare(this.c, x16Var.c) == 0 && Float.compare(this.d, x16Var.d) == 0;
    }

    public final x16 f(x16 x16Var) {
        return new x16(Math.max(this.a, x16Var.a), Math.max(this.b, x16Var.b), Math.min(this.c, x16Var.c), Math.min(this.d, x16Var.d));
    }

    public final boolean g() {
        return (this.a >= this.c) | (this.b >= this.d);
    }

    public final boolean h(x16 x16Var) {
        return (this.a < x16Var.c) & (x16Var.a < this.c) & (this.b < x16Var.d) & (x16Var.b < this.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + kq5.d(this.c, kq5.d(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final x16 i(float f, float f2) {
        return new x16(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final x16 j(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new x16(Float.intBitsToFloat(i) + this.a, Float.intBitsToFloat(i2) + this.b, Float.intBitsToFloat(i) + this.c, Float.intBitsToFloat(i2) + this.d);
    }

    public final String toString() {
        String strD = o1a.d(this.a);
        String strD2 = o1a.d(this.b);
        return hi0.m(uq1.o("Rect.fromLTRB(", strD, ", ", strD2, ", "), o1a.d(this.c), ", ", o1a.d(this.d), ")");
    }
}
