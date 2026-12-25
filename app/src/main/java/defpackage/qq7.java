package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qq7 {
    public static final long a = f13.a(0.0f, 0.0f);
    public static final float b = 3.1415927f;

    public static final long a(float f, float f2) {
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        if (fSqrt > 0.0f) {
            return f13.a(f / fSqrt, f2 / fSqrt);
        }
        ev2.o("Required distance greater than zero");
        return 0L;
    }

    public static final float b(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    public static final float c(float f) {
        return ((f % 1.0f) + 1.0f) % 1.0f;
    }

    public static long d(float f, float f2) {
        double d = f2;
        return xf9.h(xf9.i(f, f13.a((float) Math.cos(d), (float) Math.sin(d))), a);
    }
}
