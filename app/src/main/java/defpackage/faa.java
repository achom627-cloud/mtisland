package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class faa {
    public static kt3 a;

    public static final long a(int i, int i2) {
        if (i < 0 || i2 < 0) {
            wv3.a("start and end cannot be negative. [start: " + i + ", end: " + i2 + "]");
        }
        long j = (((long) i2) & 4294967295L) | (((long) i) << 32);
        int i3 = ad7.c;
        return j;
    }

    public static final long b(int i, long j) {
        int i2 = ad7.c;
        int i3 = (int) (j >> 32);
        int i4 = i3 < 0 ? 0 : i3;
        if (i4 > i) {
            i4 = i;
        }
        int i5 = (int) (4294967295L & j);
        int i6 = i5 >= 0 ? i5 : 0;
        if (i6 <= i) {
            i = i6;
        }
        return (i4 == i3 && i == i5) ? j : a(i4, i);
    }

    public static ke2 c() {
        if (ke2.V != null) {
            return ke2.V;
        }
        synchronized (ke2.class) {
            try {
                if (ke2.V == null) {
                    ke2.V = new ke2(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ke2.V;
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.LightMode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 9.0f);
        bj5VarI.e(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
        bj5VarI.m(-1.35f, 3.0f, -3.0f, 3.0f);
        bj5VarI.m(-3.0f, -1.35f, -3.0f, -3.0f);
        bj5VarI.l(10.35f, 9.0f, 12.0f, 9.0f);
        bj5VarI.j(12.0f, 7.0f);
        bj5VarI.e(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        bj5VarI.m(2.24f, 5.0f, 5.0f, 5.0f);
        bj5VarI.m(5.0f, -2.24f, 5.0f, -5.0f);
        bj5VarI.l(14.76f, 7.0f, 12.0f, 7.0f);
        hi0.z(bj5VarI, 12.0f, 7.0f, 2.0f, 13.0f);
        bj5VarI.i(2.0f, 0.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.i(-2.0f, 0.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.l(1.45f, 13.0f, 2.0f, 13.0f);
        kq5.C(bj5VarI, 20.0f, 13.0f, 2.0f, 0.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.i(-2.0f, 0.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.l(19.45f, 13.0f, 20.0f, 13.0f);
        kq5.u(bj5VarI, 11.0f, 2.0f, 2.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.n(2.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.l(11.0f, 1.45f, 11.0f, 2.0f);
        kq5.u(bj5VarI, 11.0f, 20.0f, 2.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-2.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.d(11.45f, 19.0f, 11.0f, 19.45f, 11.0f, 20.0f);
        bj5VarI.c();
        bj5VarI.j(5.99f, 4.58f);
        bj5VarI.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        bj5VarI.i(1.06f, 1.06f);
        bj5VarI.e(0.39f, 0.39f, 1.03f, 0.39f, 1.41f, 0.0f);
        bj5VarI.m(0.39f, -1.03f, 0.0f, -1.41f);
        hi0.z(bj5VarI, 5.99f, 4.58f, 18.36f, 16.95f);
        bj5VarI.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        bj5VarI.i(1.06f, 1.06f);
        bj5VarI.e(0.39f, 0.39f, 1.03f, 0.39f, 1.41f, 0.0f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
        hi0.z(bj5VarI, 18.36f, 16.95f, 19.42f, 5.99f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
        bj5VarI.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        bj5VarI.i(-1.06f, 1.06f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        bj5VarI.m(1.03f, 0.39f, 1.41f, 0.0f);
        hi0.z(bj5VarI, 19.42f, 5.99f, 7.05f, 18.36f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
        bj5VarI.e(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        bj5VarI.i(-1.06f, 1.06f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        bj5VarI.m(1.03f, 0.39f, 1.41f, 0.0f);
        bj5VarI.h(7.05f, 18.36f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static xj3 e() {
        if (xj3.W != null) {
            return xj3.W;
        }
        synchronized (xj3.class) {
            try {
                if (xj3.W == null) {
                    xj3.W = new xj3(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return xj3.W;
    }

    public static w46 f() {
        if (w46.W != null) {
            return w46.W;
        }
        synchronized (w46.class) {
            try {
                if (w46.W == null) {
                    w46.W = new w46();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return w46.W;
    }

    public static ii3 g() {
        if (pk4.a != null) {
            return pk4.a;
        }
        synchronized (pk4.class) {
            try {
                if (pk4.a == null) {
                    pk4.a = new ii3(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return pk4.a;
    }
}
