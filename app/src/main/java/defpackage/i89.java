package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i89 {
    public static kt3 a;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.DarkMode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(9.37f, 5.51f);
        bj5VarI.d(9.19f, 6.15f, 9.1f, 6.82f, 9.1f, 7.5f);
        bj5VarI.e(0.0f, 4.08f, 3.32f, 7.4f, 7.4f, 7.4f);
        bj5VarI.e(0.68f, 0.0f, 1.35f, -0.09f, 1.99f, -0.27f);
        bj5VarI.d(17.45f, 17.19f, 14.93f, 19.0f, 12.0f, 19.0f);
        bj5VarI.e(-3.86f, 0.0f, -7.0f, -3.14f, -7.0f, -7.0f);
        bj5VarI.d(5.0f, 9.07f, 6.81f, 6.55f, 9.37f, 5.51f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 3.0f);
        bj5VarI.e(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        bj5VarI.m(4.03f, 9.0f, 9.0f, 9.0f);
        bj5VarI.m(9.0f, -4.03f, 9.0f, -9.0f);
        bj5VarI.e(0.0f, -0.46f, -0.04f, -0.92f, -0.1f, -1.36f);
        bj5VarI.e(-0.98f, 1.37f, -2.58f, 2.26f, -4.4f, 2.26f);
        bj5VarI.e(-2.98f, 0.0f, -5.4f, -2.42f, -5.4f, -5.4f);
        bj5VarI.e(0.0f, -1.81f, 0.89f, -3.42f, 2.26f, -4.4f);
        bj5VarI.d(12.92f, 3.04f, 12.46f, 3.0f, 12.0f, 3.0f);
        bj5VarI.h(12.0f, 3.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final int b(lg5 lg5Var) {
        return (int) (lg5Var.e == vd5.U ? lg5Var.i() & 4294967295L : lg5Var.i() >> 32);
    }

    public static void c(Object obj, String str, boolean z) {
        if (!z) {
            throw new ii1(d89.j(str, obj));
        }
    }
}
