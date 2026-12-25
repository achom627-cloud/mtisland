package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j6a {
    public static kt3 a;

    public static final int a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    public static final int b(CharSequence charSequence, int i) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Blinds", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 19.0f);
        bj5Var.n(5.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.f(6.0f);
        bj5Var.d(4.9f, 3.0f, 4.0f, 3.9f, 4.0f, 5.0f);
        bj5Var.o(14.0f);
        bj5Var.f(3.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(0.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.g(18.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.o(0.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.f(20.0f);
        bj5Var.c();
        bj5Var.j(16.0f, 9.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.g(-2.0f);
        bj5Var.n(9.0f);
        bj5Var.c();
        bj5Var.j(14.0f, 11.0f);
        bj5Var.f(6.0f);
        bj5Var.n(9.0f);
        kq5.v(bj5Var, 8.0f, 11.0f, 18.0f, 7.0f);
        bj5Var.g(-2.0f);
        bj5Var.n(5.0f);
        bj5Var.g(2.0f);
        bj5Var.n(7.0f);
        bj5Var.c();
        bj5Var.j(14.0f, 5.0f);
        bj5Var.o(2.0f);
        bj5Var.f(6.0f);
        bj5Var.n(5.0f);
        bj5Var.f(14.0f);
        bj5Var.c();
        bj5Var.j(6.0f, 19.0f);
        bj5Var.o(-6.0f);
        bj5Var.g(8.0f);
        bj5Var.o(1.82f);
        bj5Var.e(-0.45f, 0.32f, -0.75f, 0.84f, -0.75f, 1.43f);
        bj5Var.e(0.0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f);
        bj5Var.m(1.75f, -0.78f, 1.75f, -1.75f);
        bj5Var.e(0.0f, -0.59f, -0.3f, -1.12f, -0.75f, -1.43f);
        bj5Var.n(13.0f);
        bj5Var.g(2.0f);
        bj5Var.o(6.0f);
        bj5Var.f(6.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final px3 d(x16 x16Var) {
        return new px3(Math.round(x16Var.a), Math.round(x16Var.b), Math.round(x16Var.c), Math.round(x16Var.d));
    }
}
