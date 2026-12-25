package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i3a {
    public static kt3 a;
    public static kt3 b;

    public static final int a(float f, float f2, float f3, int i, int i2) {
        if (i == i2) {
            return -1;
        }
        int i3 = i - 2;
        if (i3 < 0) {
            i3 = 0;
        }
        int i4 = i - 1;
        return ln4.i((f3 * (i4 <= 1 ? i4 : 1)) + (f2 * i3) + f);
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Archive", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(20.54f, 5.23f, -1.39f, -1.68f);
        bj5VarW.d(18.88f, 3.21f, 18.47f, 3.0f, 18.0f, 3.0f);
        bj5VarW.h(6.0f, 3.0f);
        bj5VarW.e(-0.47f, 0.0f, -0.88f, 0.21f, -1.16f, 0.55f);
        bj5VarW.h(3.46f, 5.23f);
        bj5VarW.d(3.17f, 5.57f, 3.0f, 6.02f, 3.0f, 6.5f);
        bj5VarW.h(3.0f, 19.0f);
        bj5VarW.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarW.g(14.0f);
        bj5VarW.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarW.h(21.0f, 6.5f);
        bj5VarW.e(0.0f, -0.48f, -0.17f, -0.93f, -0.46f, -1.27f);
        hi0.y(bj5VarW, 11.65f, 17.15f, 6.5f, 12.0f);
        kq5.B(bj5VarW, 10.0f, 12.0f, -2.0f, 4.0f);
        bj5VarW.o(2.0f);
        bj5VarW.g(3.5f);
        bj5VarW.i(-5.15f, 5.15f);
        bj5VarW.e(-0.19f, 0.19f, -0.51f, 0.19f, -0.7f, 0.0f);
        kq5.C(bj5VarW, 5.12f, 5.0f, 0.81f, -1.0f);
        bj5VarW.g(12.0f);
        j33.x(bj5VarW, 0.94f, 1.0f, 5.12f, 5.0f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Share", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(18.0f, 16.08f);
        bj5VarI.e(-0.76f, 0.0f, -1.44f, 0.3f, -1.96f, 0.77f);
        bj5VarI.h(8.91f, 12.7f);
        bj5VarI.e(0.05f, -0.23f, 0.09f, -0.46f, 0.09f, -0.7f);
        bj5VarI.m(-0.04f, -0.47f, -0.09f, -0.7f);
        bj5VarI.i(7.05f, -4.11f);
        bj5VarI.e(0.54f, 0.5f, 1.25f, 0.81f, 2.04f, 0.81f);
        bj5VarI.e(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        bj5VarI.m(-1.34f, -3.0f, -3.0f, -3.0f);
        bj5VarI.m(-3.0f, 1.34f, -3.0f, 3.0f);
        bj5VarI.e(0.0f, 0.24f, 0.04f, 0.47f, 0.09f, 0.7f);
        bj5VarI.h(8.04f, 9.81f);
        bj5VarI.d(7.5f, 9.31f, 6.79f, 9.0f, 6.0f, 9.0f);
        bj5VarI.e(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        bj5VarI.m(1.34f, 3.0f, 3.0f, 3.0f);
        bj5VarI.e(0.79f, 0.0f, 1.5f, -0.31f, 2.04f, -0.81f);
        bj5VarI.i(7.12f, 4.16f);
        bj5VarI.e(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
        bj5VarI.e(0.0f, 1.61f, 1.31f, 2.92f, 2.92f, 2.92f);
        bj5VarI.m(2.92f, -1.31f, 2.92f, -2.92f);
        bj5VarI.m(-1.31f, -2.92f, -2.92f, -2.92f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final void d(int i, int i2) {
        if (!(i > 0 && i2 > 0)) {
            yv3.a("both minLines " + i + " and maxLines " + i2 + " must be greater than zero");
        }
        if (i <= i2) {
            return;
        }
        yv3.a("minLines " + i + " must be less than or equal to maxLines " + i2);
    }
}
