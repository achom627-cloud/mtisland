package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pa9 {
    public static final qg a = new qg(5);
    public static kt3 b;
    public static kt3 c;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Description", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(8.0f, 16.0f);
        bj5Var.g(8.0f);
        bj5Var.o(2.0f);
        hi0.z(bj5Var, 8.0f, 18.0f, 8.0f, 12.0f);
        bj5Var.g(8.0f);
        bj5Var.o(2.0f);
        bj5Var.h(8.0f, 14.0f);
        bj5Var.c();
        bj5Var.j(14.0f, 2.0f);
        bj5Var.h(6.0f, 2.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(16.0f);
        bj5Var.e(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
        bj5Var.h(18.0f, 22.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(20.0f, 8.0f);
        bj5Var.i(-6.0f, -6.0f);
        bj5Var.c();
        bj5Var.j(18.0f, 20.0f);
        bj5Var.h(6.0f, 20.0f);
        uq1.B(bj5Var, 6.0f, 4.0f, 7.0f, 5.0f);
        bj5Var.g(5.0f);
        bj5Var.o(11.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Person", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 6.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarI.m(-0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.m(-2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.m(0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.k(0.0f, 10.0f);
        bj5VarI.e(2.7f, 0.0f, 5.8f, 1.29f, 6.0f, 2.0f);
        bj5VarI.h(6.0f, 18.0f);
        bj5VarI.e(0.23f, -0.72f, 3.31f, -2.0f, 6.0f, -2.0f);
        bj5VarI.k(0.0f, -12.0f);
        bj5VarI.d(9.79f, 4.0f, 8.0f, 5.79f, 8.0f, 8.0f);
        bj5VarI.m(1.79f, 4.0f, 4.0f, 4.0f);
        bj5VarI.m(4.0f, -1.79f, 4.0f, -4.0f);
        bj5VarI.m(-1.79f, -4.0f, -4.0f, -4.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 14.0f);
        bj5VarI.e(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        bj5VarI.o(2.0f);
        bj5VarI.g(16.0f);
        bj5VarI.o(-2.0f);
        bj5VarI.e(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final int c(o84 o84Var, boolean z) {
        int iF;
        int iA;
        if (z) {
            iF = o84Var.e();
            iA = o84Var.k();
        } else {
            iF = o84Var.f();
            iA = o84Var.a();
        }
        return iA + iF;
    }
}
