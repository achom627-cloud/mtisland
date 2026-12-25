package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xu9 {
    public static final fa6 a = new fa6(25);

    public static double a(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static float b(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int c(int i, int i2, int i3) {
        if (i2 <= i3) {
            if (i < i2) {
                return i2;
            }
            return i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static long d(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        StringBuilder sbS = kq5.s(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbS.append(j2);
        sbS.append('.');
        throw new IllegalArgumentException(sbS.toString());
    }

    public static Comparable e(ch2 ch2Var, ch2 ch2Var2, Comparable comparable) {
        ch2Var.getClass();
        if (ch2Var2.compareTo(comparable) <= 0) {
            if (ch2Var.compareTo(ch2Var2) < 0) {
                return ch2Var2;
            }
            return ch2Var.compareTo(comparable) > 0 ? comparable : ch2Var;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + comparable + " is less than minimum " + ch2Var2 + '.');
    }

    public static Comparable f(Float f, be1 be1Var) {
        be1Var.getClass();
        float f2 = be1Var.b;
        float f3 = be1Var.a;
        if (f3 <= f2) {
            if (!be1Var.a(f, Float.valueOf(f3)) || be1Var.a(Float.valueOf(f3), f)) {
                return (!be1Var.a(Float.valueOf(f2), f) || be1Var.a(f, Float.valueOf(f2))) ? f : Float.valueOf(f2);
            }
            return Float.valueOf(f3);
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + be1Var + '.');
    }

    public static final hd7 g(int i, ra3 ra3Var) {
        ck7 ck7Var = ((hn4) ra3Var.j(jn4.a)).b;
        hd7 hd7Var = ck7Var.j;
        if (i == 3) {
            return ck7Var.a;
        }
        if (i == 4) {
            return ck7Var.b;
        }
        if (i == 5) {
            return ck7Var.c;
        }
        if (i == 6) {
            return ck7Var.d;
        }
        if (i == 7) {
            return ck7Var.e;
        }
        if (i == 8) {
            return ck7Var.f;
        }
        if (i == 12) {
            return ck7Var.g;
        }
        if (i == 13) {
            return ck7Var.h;
        }
        if (i == 14) {
            return ck7Var.i;
        }
        if (i == 0) {
            return hd7Var;
        }
        if (i == 1) {
            return ck7Var.k;
        }
        if (i == 2) {
            return ck7Var.l;
        }
        if (i == 9) {
            return ck7Var.m;
        }
        if (i == 10) {
            return ck7Var.n;
        }
        if (i == 11) {
            return ck7Var.o;
        }
        if (i == 18) {
            return ck7Var.p;
        }
        if (i == 19) {
            return ck7Var.q;
        }
        if (i == 20) {
            return ck7Var.r;
        }
        if (i == 21) {
            return ck7Var.s;
        }
        if (i == 22) {
            return ck7Var.t;
        }
        if (i == 23) {
            return ck7Var.u;
        }
        if (i == 27) {
            return ck7Var.v;
        }
        if (i == 28) {
            return ck7Var.w;
        }
        if (i == 29) {
            return ck7Var.x;
        }
        if (i == 15) {
            return ck7Var.y;
        }
        if (i == 16) {
            return ck7Var.z;
        }
        if (i == 17) {
            return ck7Var.A;
        }
        if (i == 24) {
            return ck7Var.B;
        }
        if (i == 25) {
            return ck7Var.C;
        }
        return i == 26 ? ck7Var.D : hd7Var;
    }

    public static mx3 h(ox3 ox3Var, int i) {
        ox3Var.getClass();
        boolean z = i > 0;
        Integer numValueOf = Integer.valueOf(i);
        if (!z) {
            throw new IllegalArgumentException("Step must be positive, was: " + numValueOf + '.');
        }
        int i2 = ox3Var.U;
        int i3 = ox3Var.V;
        if (ox3Var.W <= 0) {
            i = -i;
        }
        return new mx3(i2, i3, i);
    }

    public static ox3 i(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new ox3(i, i2 - 1, 1);
        }
        ox3 ox3Var = ox3.X;
        return ox3.X;
    }

    public static final Throwable j(Throwable th) {
        th.getClass();
        Throwable cause = th;
        while (cause instanceof CancellationException) {
            CancellationException cancellationException = (CancellationException) cause;
            if (!cause.equals(cancellationException.getCause())) {
                cause = cancellationException.getCause();
            }
        }
        return cause == null ? th : cause;
    }
}
