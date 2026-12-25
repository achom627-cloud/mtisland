package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o8a {
    public static kt3 a;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Cached", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(18.65f, 8.35f, -2.79f, 2.79f);
        bj5VarW.e(-0.32f, 0.32f, -0.1f, 0.86f, 0.35f, 0.86f);
        bj5VarW.f(18.0f);
        bj5VarW.e(0.0f, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
        bj5VarW.e(-0.79f, 0.0f, -1.56f, -0.15f, -2.25f, -0.44f);
        bj5VarW.e(-0.36f, -0.15f, -0.77f, -0.04f, -1.04f, 0.23f);
        bj5VarW.e(-0.51f, 0.51f, -0.33f, 1.37f, 0.34f, 1.64f);
        bj5VarW.e(0.91f, 0.37f, 1.91f, 0.57f, 2.95f, 0.57f);
        bj5VarW.e(4.42f, 0.0f, 8.0f, -3.58f, 8.0f, -8.0f);
        bj5VarW.g(1.79f);
        bj5VarW.e(0.45f, 0.0f, 0.67f, -0.54f, 0.35f, -0.85f);
        bj5VarW.i(-2.79f, -2.79f);
        bj5VarW.e(-0.19f, -0.2f, -0.51f, -0.2f, -0.7f, -0.01f);
        bj5VarW.c();
        bj5VarW.j(6.0f, 12.0f);
        bj5VarW.e(0.0f, -3.31f, 2.69f, -6.0f, 6.0f, -6.0f);
        bj5VarW.e(0.79f, 0.0f, 1.56f, 0.15f, 2.25f, 0.44f);
        bj5VarW.e(0.36f, 0.15f, 0.77f, 0.04f, 1.04f, -0.23f);
        bj5VarW.e(0.51f, -0.51f, 0.33f, -1.37f, -0.34f, -1.64f);
        bj5VarW.d(14.04f, 4.2f, 13.04f, 4.0f, 12.0f, 4.0f);
        bj5VarW.e(-4.42f, 0.0f, -8.0f, 3.58f, -8.0f, 8.0f);
        bj5VarW.f(2.21f);
        bj5VarW.e(-0.45f, 0.0f, -0.67f, 0.54f, -0.35f, 0.85f);
        bj5VarW.i(2.79f, 2.79f);
        bj5VarW.e(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
        bj5VarW.i(2.79f, -2.79f);
        bj5VarW.e(0.31f, -0.31f, 0.09f, -0.85f, -0.36f, -0.85f);
        bj5VarW.f(6.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final Object b(nn4 nn4Var) {
        Object objL = nn4Var.l();
        h64 h64Var = objL instanceof h64 ? (h64) objL : null;
        if (h64Var != null) {
            return h64Var.i0;
        }
        return null;
    }

    public static final int c(int i, int i2) {
        if (i == Integer.MAX_VALUE) {
            return i;
        }
        int i3 = i - i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }
}
