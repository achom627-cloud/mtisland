package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ef1 {
    public static final long b = hw4.c(4278190080L);
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final long h;
    public static final long i;
    public static final long j;
    public static final /* synthetic */ int k = 0;
    public final long a;

    static {
        hw4.c(4282664004L);
        c = hw4.c(4287137928L);
        d = hw4.c(4291611852L);
        e = hw4.c(4294967295L);
        f = hw4.c(4294901760L);
        g = hw4.c(4278255360L);
        h = hw4.c(4278190335L);
        hw4.c(4294967040L);
        hw4.c(4278255615L);
        hw4.c(4294902015L);
        i = hw4.b(0);
        float[] fArr = kg1.a;
        j = hw4.a(0.0f, 0.0f, 0.0f, 0.0f, kg1.u);
    }

    public /* synthetic */ ef1(long j2) {
        this.a = j2;
    }

    public static final long a(long j2, ig1 ig1Var) {
        bn1 bn1VarD;
        ig1 ig1VarG = g(j2);
        int i2 = ig1VarG.c;
        int i3 = ig1Var.c;
        if ((i2 | i3) < 0) {
            bn1VarD = n19.d(ig1VarG, ig1Var);
        } else {
            lx4 lx4Var = cn1.a;
            int i4 = i2 | (i3 << 6);
            Object objB = lx4Var.b(i4);
            if (objB == null) {
                objB = n19.d(ig1VarG, ig1Var);
                lx4Var.i(i4, objB);
            }
            bn1VarD = (bn1) objB;
        }
        return bn1VarD.a(j2);
    }

    public static long b(float f2, long j2) {
        return hw4.a(i(j2), h(j2), f(j2), f2, g(j2));
    }

    public static boolean c(long j2, Object obj) {
        return (obj instanceof ef1) && j2 == ((ef1) obj).a;
    }

    public static final boolean d(long j2, long j3) {
        return j2 == j3;
    }

    public static final float e(long j2) {
        float fQ;
        float f2;
        if ((63 & j2) == 0) {
            fQ = (float) o58.q((j2 >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fQ = (float) o58.q((j2 >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fQ / f2;
    }

    public static final float f(long j2) {
        int i2;
        int i3;
        int i4;
        if ((63 & j2) == 0) {
            return ((float) o58.q((j2 >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 16) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - z03.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final ig1 g(long j2) {
        float[] fArr = kg1.a;
        return kg1.y[(int) (j2 & 63)];
    }

    public static final float h(long j2) {
        int i2;
        int i3;
        int i4;
        if ((63 & j2) == 0) {
            return ((float) o58.q((j2 >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 32) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - z03.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final float i(long j2) {
        int i2;
        int i3;
        int i4;
        if ((63 & j2) == 0) {
            return ((float) o58.q((j2 >>> 48) & 255)) / 255.0f;
        }
        short s = (short) ((j2 >>> 48) & 65535);
        int i5 = Short.MIN_VALUE & s;
        int i6 = ((65535 & s) >>> 10) & 31;
        int i7 = s & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - z03.a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static String j(long j2) {
        float fI = i(j2);
        float fH = h(j2);
        float f2 = f(j2);
        float fE = e(j2);
        String str = g(j2).a;
        StringBuilder sbP = hi0.p("Color(", fI, ", ", fH, ", ");
        hi0.v(sbP, f2, ", ", fE, ", ");
        return kq5.q(sbP, str, ")");
    }

    public final boolean equals(Object obj) {
        return c(this.a, obj);
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return j(this.a);
    }
}
