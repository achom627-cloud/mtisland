package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p86 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    static {
        py9.c(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public p86(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final float a() {
        return this.d - this.b;
    }

    public final float b() {
        return this.c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p86)) {
            return false;
        }
        p86 p86Var = (p86) obj;
        return Float.compare(this.a, p86Var.a) == 0 && Float.compare(this.b, p86Var.b) == 0 && Float.compare(this.c, p86Var.c) == 0 && Float.compare(this.d, p86Var.d) == 0 && w59.b(this.e, p86Var.e) && w59.b(this.f, p86Var.f) && w59.b(this.g, p86Var.g) && w59.b(this.h, p86Var.h);
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + uq1.c(uq1.c(uq1.c(kq5.d(this.d, kq5.d(this.c, kq5.d(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        String strD = o1a.d(this.a);
        String strD2 = o1a.d(this.b);
        String strD3 = o1a.d(this.c);
        String strD4 = o1a.d(this.d);
        StringBuilder sb = new StringBuilder();
        sb.append(strD);
        sb.append(", ");
        sb.append(strD2);
        sb.append(", ");
        sb.append(strD3);
        String strQ = kq5.q(sb, ", ", strD4);
        long j = this.e;
        long j2 = this.f;
        boolean zB = w59.b(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (zB && w59.b(j2, j3) && w59.b(j3, j4)) {
            int i = (int) (j >> 32);
            int i2 = (int) (j & 4294967295L);
            if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
                return j33.o("RoundRect(rect=", strQ, ", radius=", o1a.d(Float.intBitsToFloat(i)), ")");
            }
            String strD5 = o1a.d(Float.intBitsToFloat(i));
            return kq5.q(uq1.o("RoundRect(rect=", strQ, ", x=", strD5, ", y="), o1a.d(Float.intBitsToFloat(i2)), ")");
        }
        String strD6 = w59.d(j);
        String strD7 = w59.d(j2);
        String strD8 = w59.d(j3);
        String strD9 = w59.d(j4);
        StringBuilder sbO = uq1.o("RoundRect(rect=", strQ, ", topLeft=", strD6, ", topRight=");
        hi0.w(sbO, strD7, ", bottomRight=", strD8, ", bottomLeft=");
        return kq5.q(sbO, strD9, ")");
    }
}
