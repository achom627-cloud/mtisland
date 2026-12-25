package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lp8 {
    public static final ij1 a = new ij1(-1592066852, false, new lj1(15));
    public static final ij1 b = new ij1(1503580047, false, new lj1(16));
    public static kt3 c;
    public static kt3 d;

    public static final kt3 c() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Cloud", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(19.35f, 10.04f);
        bj5VarI.d(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
        bj5VarI.d(9.11f, 4.0f, 6.6f, 5.64f, 5.35f, 8.04f);
        bj5VarI.d(2.34f, 8.36f, 0.0f, 10.91f, 0.0f, 14.0f);
        bj5VarI.e(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        bj5VarI.g(13.0f);
        bj5VarI.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        bj5VarI.e(0.0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.ViewCarousel", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(2.0f, 7.0f);
        bj5Var.g(4.0f);
        bj5Var.o(10.0f);
        bj5Var.f(2.0f);
        bj5Var.n(7.0f);
        bj5Var.c();
        bj5Var.j(7.0f, 19.0f);
        bj5Var.g(10.0f);
        bj5Var.n(5.0f);
        bj5Var.f(7.0f);
        bj5Var.n(19.0f);
        bj5Var.c();
        hi0.B(bj5Var, 9.0f, 7.0f, 6.0f, 10.0f);
        bj5Var.f(9.0f);
        bj5Var.n(7.0f);
        bj5Var.c();
        bj5Var.j(18.0f, 7.0f);
        bj5Var.g(4.0f);
        bj5Var.o(10.0f);
        bj5Var.g(-4.0f);
        bj5Var.n(7.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }

    public abstract boolean a(ex5 ex5Var);

    public abstract Object b();
}
