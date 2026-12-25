package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k4a {
    public static kt3 a;

    public static final Long a(k92 k92Var) {
        k92Var.getClass();
        String strE = k92Var.a().e("Content-Length");
        if (strE != null) {
            return y27.v(strE);
        }
        return null;
    }

    public static final gp1 b(xn3 xn3Var) {
        xn3Var.getClass();
        String strS = xn3Var.a().s("Content-Type");
        if (strS == null) {
            return null;
        }
        gp1 gp1Var = gp1.e;
        return g59.a(strS);
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SkipPrevious", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(6.0f, 6.0f);
        bj5Var.g(2.0f);
        bj5Var.o(12.0f);
        hi0.z(bj5Var, 6.0f, 18.0f, 9.5f, 12.0f);
        bj5Var.i(8.5f, 6.0f);
        bj5Var.h(18.0f, 6.0f);
        bj5Var.i(-8.5f, 6.0f);
        bj5Var.c();
        bj5Var.j(16.0f, 14.14f);
        bj5Var.h(12.97f, 12.0f);
        j33.s(bj5Var, 16.0f, 9.86f, 4.28f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
