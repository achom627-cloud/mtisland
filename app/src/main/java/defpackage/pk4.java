package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pk4 {
    public static volatile ii3 a;
    public static final dm b = new dm(Float.POSITIVE_INFINITY);
    public static final em c = new em(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final fm d = new fm(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final gm e = new gm(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final dm f = new dm(Float.NEGATIVE_INFINITY);
    public static final em g = new em(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final fm h = new fm(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final gm i = new gm(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static kt3 j;
    public static kt3 k;
    public static kt3 l;

    public static lj a(float f2) {
        return new lj(Float.valueOf(f2), hv9.a, Float.valueOf(0.01f), 8);
    }

    public static final kt3 b() {
        kt3 kt3Var = j;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.CastConnected", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(1.0f, 18.0f);
        bj5Var.o(3.0f);
        bj5Var.g(3.0f);
        bj5Var.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        kq5.u(bj5Var, 1.0f, 14.0f, 2.0f);
        bj5Var.e(2.76f, 0.0f, 5.0f, 2.24f, 5.0f, 5.0f);
        bj5Var.g(2.0f);
        bj5Var.e(0.0f, -3.87f, -3.13f, -7.0f, -7.0f, -7.0f);
        kq5.u(bj5Var, 1.0f, 10.0f, 2.0f);
        bj5Var.e(4.97f, 0.0f, 9.0f, 4.03f, 9.0f, 9.0f);
        bj5Var.g(2.0f);
        bj5Var.e(0.0f, -6.08f, -4.93f, -11.0f, -11.0f, -11.0f);
        hi0.y(bj5Var, 21.0f, 3.0f, 3.0f, 3.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(3.0f);
        bj5Var.g(2.0f);
        bj5Var.h(3.0f, 5.0f);
        bj5Var.g(18.0f);
        bj5Var.o(14.0f);
        bj5Var.g(-7.0f);
        bj5Var.o(2.0f);
        bj5Var.g(7.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(23.0f, 5.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.c();
        bj5Var.j(5.0f, 7.0f);
        bj5Var.o(2.0f);
        bj5Var.g(12.0f);
        bj5Var.o(6.0f);
        bj5Var.g(-3.0f);
        bj5Var.o(2.0f);
        bj5Var.g(5.0f);
        bj5Var.h(19.0f, 7.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        j = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = k;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Looks6", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(11.0f, 15.0f);
        bj5Var.g(2.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(2.0f);
        bj5Var.c();
        bj5Var.j(19.0f, 3.0f);
        bj5Var.h(5.0f, 3.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(14.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(14.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(21.0f, 5.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        uq1.t(bj5Var, 14.0f, 9.0f, -3.0f, 2.0f);
        bj5Var.g(2.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        bj5Var.o(2.0f);
        bj5Var.e(0.0f, 1.11f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5Var.g(-2.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, -0.89f, -2.0f, -2.0f);
        bj5Var.h(9.0f, 9.0f);
        bj5Var.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5Var.g(3.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5Var.m(-0.45f, 1.0f, -1.0f, 1.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        k = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = l;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.TouchApp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i2 = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(18.19f, 12.44f, -3.24f, -1.62f);
        bj5VarW.e(1.29f, -1.0f, 2.12f, -2.56f, 2.12f, -4.32f);
        bj5VarW.e(0.0f, -3.03f, -2.47f, -5.5f, -5.5f, -5.5f);
        bj5VarW.m(-5.5f, 2.47f, -5.5f, 5.5f);
        bj5VarW.e(0.0f, 2.13f, 1.22f, 3.98f, 3.0f, 4.89f);
        bj5VarW.o(3.26f);
        bj5VarW.e(-2.15f, -0.46f, -2.02f, -0.44f, -2.26f, -0.44f);
        bj5VarW.e(-0.53f, 0.0f, -1.03f, 0.21f, -1.41f, 0.59f);
        bj5VarW.h(4.0f, 16.22f);
        bj5VarW.i(5.09f, 5.09f);
        bj5VarW.d(9.52f, 21.75f, 10.12f, 22.0f, 10.74f, 22.0f);
        bj5VarW.g(6.3f);
        bj5VarW.e(0.98f, 0.0f, 1.81f, -0.7f, 1.97f, -1.67f);
        bj5VarW.i(0.8f, -4.71f);
        bj5VarW.d(20.03f, 14.32f, 19.38f, 13.04f, 18.19f, 12.44f);
        hi0.y(bj5VarW, 17.84f, 15.29f, 17.04f, 20.0f);
        bj5VarW.g(-6.3f);
        bj5VarW.e(-0.09f, 0.0f, -0.17f, -0.04f, -0.24f, -0.1f);
        bj5VarW.i(-3.68f, -3.68f);
        bj5VarW.i(4.25f, 0.89f);
        bj5VarW.n(6.5f);
        bj5VarW.e(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        bj5VarW.e(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        bj5VarW.o(6.0f);
        bj5VarW.g(1.76f);
        bj5VarW.i(3.46f, 1.73f);
        bj5VarW.d(17.69f, 14.43f, 17.91f, 14.86f, 17.84f, 15.29f);
        bj5VarW.c();
        bj5VarW.j(8.07f, 6.5f);
        bj5VarW.e(0.0f, -1.93f, 1.57f, -3.5f, 3.5f, -3.5f);
        bj5VarW.m(3.5f, 1.57f, 3.5f, 3.5f);
        bj5VarW.e(0.0f, 0.95f, -0.38f, 1.81f, -1.0f, 2.44f);
        bj5VarW.n(6.5f);
        bj5VarW.e(0.0f, -1.38f, -1.12f, -2.5f, -2.5f, -2.5f);
        bj5VarW.e(-1.38f, 0.0f, -2.5f, 1.12f, -2.5f, 2.5f);
        bj5VarW.o(2.44f);
        bj5VarW.d(8.45f, 8.31f, 8.07f, 7.45f, 8.07f, 6.5f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        l = kt3VarB;
        return kt3VarB;
    }
}
