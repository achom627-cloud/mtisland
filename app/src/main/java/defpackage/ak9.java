package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ak9 {
    public static kt3 a;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(3.0f, 17.46f, 3.04f);
        bj5VarI.e(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        bj5VarI.g(3.04f);
        bj5VarI.e(0.13f, 0.0f, 0.26f, -0.05f, 0.35f, -0.15f);
        bj5VarI.h(17.81f, 9.94f);
        bj5VarI.i(-3.75f, -3.75f);
        bj5VarI.h(3.15f, 17.1f);
        bj5VarI.e(-0.1f, 0.1f, -0.15f, 0.22f, -0.15f, 0.36f);
        bj5VarI.c();
        bj5VarI.j(20.71f, 7.04f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.i(-2.34f, -2.34f);
        bj5VarI.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarI.i(-1.83f, 1.83f);
        j33.t(bj5VarI, 3.75f, 3.75f, 1.83f, -1.83f);
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Preview", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarJ = j33.j(19.0f, 3.0f, 5.0f);
        bj5VarJ.d(3.89f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        bj5VarJ.o(14.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(14.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(5.0f);
        bj5VarJ.d(21.0f, 3.9f, 20.11f, 3.0f, 19.0f, 3.0f);
        bj5VarJ.c();
        bj5VarJ.j(19.0f, 19.0f);
        bj5VarJ.f(5.0f);
        bj5VarJ.n(7.0f);
        kq5.v(bj5VarJ, 14.0f, 19.0f, 12.0f, 10.5f);
        bj5VarJ.e(1.84f, 0.0f, 3.48f, 0.96f, 4.34f, 2.5f);
        bj5VarJ.e(-0.86f, 1.54f, -2.5f, 2.5f, -4.34f, 2.5f);
        bj5VarJ.l(8.52f, 14.54f, 7.66f, 13.0f);
        bj5VarJ.d(8.52f, 11.46f, 10.16f, 10.5f, 12.0f, 10.5f);
        bj5VarJ.j(12.0f, 9.0f);
        bj5VarJ.e(-2.73f, 0.0f, -5.06f, 1.66f, -6.0f, 4.0f);
        bj5VarJ.e(0.94f, 2.34f, 3.27f, 4.0f, 6.0f, 4.0f);
        bj5VarJ.m(5.06f, -1.66f, 6.0f, -4.0f);
        bj5VarJ.d(17.06f, 10.66f, 14.73f, 9.0f, 12.0f, 9.0f);
        hi0.z(bj5VarJ, 12.0f, 9.0f, 12.0f, 14.5f);
        bj5VarJ.e(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        bj5VarJ.m(0.67f, -1.5f, 1.5f, -1.5f);
        bj5VarJ.m(1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarJ.l(12.83f, 14.5f, 12.0f, 14.5f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final ze6 c(ra3 ra3Var) {
        Object[] objArr = new Object[0];
        boolean zD = ra3Var.d(0);
        Object objO = ra3Var.O();
        if (zD || objO == wk1.a) {
            objO = new ba5(23);
            ra3Var.k0(objO);
        }
        return (ze6) iw9.d(objArr, ze6.k, (x83) objO, ra3Var, 0);
    }

    public static lu4 d(lu4 lu4Var, ze6 ze6Var) {
        return lu4Var.c(ln8.e(iu4.b, il3.d)).c(new bf6(null, null, null, ze6Var.e, vd5.U, ze6Var, true, true)).c(new tf6(ze6Var));
    }
}
