package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h39 {
    public static final ij1 a = new ij1(-782441802, false, new lj1(26));
    public static kt3 b;
    public static kt3 c;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Navigation", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(12.0f, 7.27f, 4.28f, 10.43f);
        bj5VarW.i(-3.47f, -1.53f);
        bj5VarW.i(-0.81f, -0.36f);
        bj5VarW.i(-0.81f, 0.36f);
        bj5VarW.i(-3.47f, 1.53f);
        bj5VarW.h(12.0f, 7.27f);
        bj5VarW.j(12.0f, 2.0f);
        bj5VarW.h(4.5f, 20.29f);
        bj5VarW.i(0.71f, 0.71f);
        bj5VarW.h(12.0f, 18.0f);
        bj5VarW.i(6.79f, 3.0f);
        j33.x(bj5VarW, 0.71f, -0.71f, 12.0f, 2.0f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.WbAuto", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(7.0f, 7.0f);
        bj5Var.i(-3.2f, 9.0f);
        bj5Var.g(1.9f);
        bj5Var.i(0.7f, -2.0f);
        bj5Var.g(3.2f);
        bj5Var.i(0.7f, 2.0f);
        bj5Var.g(1.9f);
        hi0.A(bj5Var, 9.0f, 7.0f, 7.0f, 7.0f);
        bj5Var.j(6.85f, 12.65f);
        bj5Var.h(8.0f, 9.0f);
        bj5Var.i(1.15f, 3.65f);
        bj5Var.g(-2.3f);
        bj5Var.c();
        bj5Var.j(22.0f, 7.0f);
        bj5Var.i(-1.2f, 6.29f);
        bj5Var.h(19.3f, 7.0f);
        bj5Var.g(-1.6f);
        bj5Var.i(-1.49f, 6.29f);
        bj5Var.h(15.0f, 7.0f);
        bj5Var.g(-0.76f);
        bj5Var.i(-0.01f, 0.01f);
        bj5Var.d(12.76f, 5.18f, 10.53f, 4.0f, 8.0f, 4.0f);
        bj5Var.e(-4.42f, 0.0f, -8.0f, 3.58f, -8.0f, 8.0f);
        bj5Var.m(3.58f, 8.0f, 8.0f, 8.0f);
        bj5Var.e(2.96f, 0.0f, 5.55f, -1.61f, 6.93f, -4.0f);
        bj5Var.e(0.03f, -0.06f, 0.05f, -0.12f, 0.08f, -0.18f);
        bj5Var.e(0.05f, -0.08f, 0.09f, -0.17f, 0.14f, -0.25f);
        bj5Var.i(0.1f, 0.43f);
        bj5Var.h(17.0f, 16.0f);
        bj5Var.i(1.5f, -6.1f);
        bj5Var.h(20.0f, 16.0f);
        bj5Var.g(1.75f);
        j33.x(bj5Var, 2.05f, -9.0f, 22.0f, 7.0f);
        bj5Var.j(13.37f, 14.67f);
        bj5Var.d(12.38f, 16.64f, 10.35f, 18.0f, 8.0f, 18.0f);
        bj5Var.e(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        bj5Var.m(2.69f, -6.0f, 6.0f, -6.0f);
        bj5Var.m(6.0f, 2.69f, 6.0f, 6.0f);
        bj5Var.e(0.0f, 0.96f, -0.23f, 1.86f, -0.63f, 2.67f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final Object c(qk5 qk5Var, dx5 dx5Var) {
        dx5Var.getClass();
        Object objB = qk5Var.get(dx5Var);
        if (objB == null) {
            objB = dx5Var.b();
        }
        return ((hr7) objB).a(qk5Var);
    }

    public static final qk5 d(gx5[] gx5VarArr, qk5 qk5Var, qk5 qk5Var2) {
        qk5 qk5Var3 = qk5.X;
        pk5 pk5Var = new pk5(qk5Var3);
        pk5Var.a0 = qk5Var3;
        for (gx5 gx5Var : gx5VarArr) {
            dx5 dx5Var = gx5Var.a;
            if (gx5Var.g || !qk5Var.containsKey(dx5Var)) {
                pk5Var.put(dx5Var, dx5Var.d(gx5Var, (hr7) qk5Var2.get(dx5Var)));
            }
        }
        return pk5Var.a();
    }
}
