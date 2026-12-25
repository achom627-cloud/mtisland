package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w9a {
    public static kt3 a;

    public static final boolean a(x16 x16Var, float f, float f2) {
        float f3 = x16Var.a;
        if (f > x16Var.c || f3 > f) {
            return false;
        }
        return f2 <= x16Var.d && x16Var.b <= f2;
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.TextFields", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(2.5f, 5.5f);
        bj5VarI.d(2.5f, 6.33f, 3.17f, 7.0f, 4.0f, 7.0f);
        bj5VarI.g(3.5f);
        bj5VarI.o(10.5f);
        bj5VarI.e(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        bj5VarI.m(1.5f, -0.67f, 1.5f, -1.5f);
        bj5VarI.n(7.0f);
        bj5VarI.f(14.0f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        bj5VarI.l(14.83f, 4.0f, 14.0f, 4.0f);
        bj5VarI.f(4.0f);
        bj5VarI.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        hi0.t(bj5VarI, 20.0f, 9.0f, -6.0f);
        bj5VarI.e(-0.83f, 0.0f, -1.5f, 0.67f, -1.5f, 1.5f);
        bj5VarI.l(13.17f, 12.0f, 14.0f, 12.0f);
        bj5VarI.g(1.5f);
        bj5VarI.o(5.5f);
        bj5VarI.e(0.0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f);
        bj5VarI.m(1.5f, -0.67f, 1.5f, -1.5f);
        bj5VarI.n(12.0f);
        bj5VarI.f(20.0f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        bj5VarI.l(20.83f, 9.0f, 20.0f, 9.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
