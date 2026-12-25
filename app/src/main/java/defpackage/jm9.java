package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jm9 {
    public static e68 a;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(14.06f, 9.02f, 0.92f, 0.92f);
        bj5VarW.h(5.92f, 19.0f);
        bj5VarW.h(5.0f, 19.0f);
        bj5VarW.o(-0.92f);
        bj5VarW.i(9.06f, -9.06f);
        bj5VarW.j(17.66f, 3.0f);
        bj5VarW.e(-0.25f, 0.0f, -0.51f, 0.1f, -0.7f, 0.29f);
        bj5VarW.i(-1.83f, 1.83f);
        bj5VarW.i(3.75f, 3.75f);
        bj5VarW.i(1.83f, -1.83f);
        bj5VarW.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarW.i(-2.34f, -2.34f);
        bj5VarW.e(-0.2f, -0.2f, -0.45f, -0.29f, -0.71f, -0.29f);
        hi0.y(bj5VarW, 14.06f, 6.19f, 3.0f, 17.25f);
        bj5VarW.h(3.0f, 21.0f);
        bj5VarW.g(3.75f);
        bj5VarW.h(17.81f, 9.94f);
        bj5VarW.i(-3.75f, -3.75f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final fi5 b(float f) {
        return new fi5(f);
    }

    public static final lu4 c(lu4 lu4Var, lf6 lf6Var, vd5 vd5Var, ie ieVar, boolean z, v03 v03Var, nx4 nx4Var, m80 m80Var) {
        vd5 vd5Var2 = vd5.U;
        iu4 iu4Var = iu4.b;
        return lu4Var.c(vd5Var == vd5Var2 ? ln8.e(iu4Var, il3.d) : ln8.e(iu4Var, il3.b)).c(new bf6(ieVar, m80Var, v03Var, nx4Var, vd5Var, lf6Var, z, false));
    }
}
