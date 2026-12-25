package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o5a {
    public static kt3 a;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.BatteryChargingFull", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(15.67f, 4.0f);
        bj5Var.f(14.0f);
        bj5Var.n(2.0f);
        bj5Var.g(-4.0f);
        bj5Var.o(2.0f);
        bj5Var.f(8.33f);
        bj5Var.d(7.6f, 4.0f, 7.0f, 4.6f, 7.0f, 5.33f);
        bj5Var.o(15.33f);
        bj5Var.d(7.0f, 21.4f, 7.6f, 22.0f, 8.33f, 22.0f);
        bj5Var.g(7.33f);
        bj5Var.e(0.74f, 0.0f, 1.34f, -0.6f, 1.34f, -1.33f);
        bj5Var.n(5.33f);
        bj5Var.d(17.0f, 4.6f, 16.4f, 4.0f, 15.67f, 4.0f);
        bj5Var.c();
        bj5Var.j(11.0f, 20.0f);
        bj5Var.o(-5.5f);
        bj5Var.f(9.0f);
        kq5.B(bj5Var, 13.0f, 7.0f, 5.5f, 2.0f);
        bj5Var.h(11.0f, 20.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.StarBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(22.0f, 9.24f, -7.19f, -0.62f);
        bj5VarW.h(12.0f, 2.0f);
        bj5VarW.h(9.19f, 8.63f);
        bj5VarW.h(2.0f, 9.24f);
        bj5VarW.i(5.46f, 4.73f);
        bj5VarW.h(5.82f, 21.0f);
        bj5VarW.h(12.0f, 17.27f);
        bj5VarW.h(18.18f, 21.0f);
        j33.x(bj5VarW, -1.63f, -7.03f, 22.0f, 9.24f);
        bj5VarW.j(12.0f, 15.4f);
        bj5VarW.i(-3.76f, 2.27f);
        bj5VarW.i(1.0f, -4.28f);
        bj5VarW.i(-3.32f, -2.88f);
        bj5VarW.i(4.38f, -0.38f);
        bj5VarW.h(12.0f, 6.1f);
        bj5VarW.i(1.71f, 4.04f);
        bj5VarW.i(4.38f, 0.38f);
        bj5VarW.i(-3.32f, 2.88f);
        j33.x(bj5VarW, 1.0f, 4.28f, 12.0f, 15.4f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final Object c(z83 z83Var, sp1 sp1Var) {
        if (sp1Var.i().Q(tm9.Y) == null) {
            return op8.b(sp1Var.i()).a(z83Var, sp1Var);
        }
        e83.s();
        return null;
    }
}
