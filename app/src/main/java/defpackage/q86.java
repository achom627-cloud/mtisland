package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q86 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final float f;
    public final float g;
    public final float h;
    public long i;

    public q86(long j, long j2, long j3, oq1 oq1Var) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        long jG = xf9.g(j, j2);
        long jG2 = xf9.g(j3, j2);
        float fC = xf9.c(jG);
        float fC2 = xf9.c(jG2);
        if (fC <= 0.0f || fC2 <= 0.0f) {
            this.d = f13.a(0.0f, 0.0f);
            this.e = f13.a(0.0f, 0.0f);
            this.f = 0.0f;
            this.g = 0.0f;
            this.h = 0.0f;
        } else {
            long jA = xf9.a(fC, jG);
            this.d = jA;
            long jA2 = xf9.a(fC2, jG2);
            this.e = jA2;
            float f = oq1Var.a;
            this.f = f;
            this.g = oq1Var.b;
            float fB = xf9.b(jA, jA2);
            float f2 = qq7.b;
            float fSqrt = (float) Math.sqrt(1.0f - (fB * fB));
            this.h = ((double) fSqrt) > 0.001d ? ((fB + 1.0f) * f) / fSqrt : 0.0f;
        }
        this.i = f13.a(0.0f, 0.0f);
    }

    public static ms1 b(float f, float f2, long j, long j2, long j3, long j4, long j5, float f3) {
        long jG = xf9.g(j2, j);
        float fC = xf9.c(jG);
        f13 f13Var = null;
        if (fC <= 0.0f) {
            ev2.o("Can't get the direction of a 0-length vector");
            return null;
        }
        long jA = xf9.a(fC, jG);
        long jH = xf9.h(j, xf9.i(1.0f + f2, xf9.i(f, jA)));
        long jA2 = xf9.a(2.0f, xf9.h(j3, j4));
        long jA3 = f13.a(qq7.b(xf9.e(j3), xf9.e(jA2), f2), qq7.b(xf9.f(j3), xf9.f(jA2), f2));
        long jH2 = xf9.h(j5, xf9.i(f3, qq7.a(xf9.e(jA3) - xf9.e(j5), xf9.f(jA3) - xf9.f(j5))));
        long jG2 = xf9.g(jH2, j5);
        long jA4 = f13.a(-xf9.f(jG2), xf9.e(jG2));
        long jA5 = f13.a(-xf9.f(jA4), xf9.e(jA4));
        float fB = xf9.b(jA, jA5);
        if (Math.abs(fB) >= 1.0E-4f) {
            float fB2 = xf9.b(xf9.g(jH2, j2), jA5);
            if (Math.abs(fB) >= Math.abs(fB2) * 1.0E-4f) {
                f13Var = new f13(xf9.h(j2, xf9.i(fB2 / fB, jA)));
            }
        }
        long j6 = f13Var != null ? f13Var.a : j3;
        long jA6 = xf9.a(3.0f, xf9.h(jH, xf9.i(2.0f, j6)));
        return new ms1(new float[]{xf9.e(jH), xf9.f(jH), xf9.e(jA6), xf9.f(jA6), xf9.e(j6), xf9.f(j6), xf9.e(jH2), xf9.f(jH2)});
    }

    public final float a(float f) {
        float fC = c();
        float f2 = this.g;
        if (f > fC) {
            return f2;
        }
        float f3 = this.h;
        if (f > f3) {
            return ((f - f3) * f2) / (c() - f3);
        }
        return 0.0f;
    }

    public final float c() {
        return (1.0f + this.g) * this.h;
    }
}
