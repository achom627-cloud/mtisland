package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ld9 {
    public static kt3 a;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.DoneAll", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(17.3f, 6.3f);
        bj5VarI.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarI.i(-5.64f, 5.64f);
        bj5VarI.i(1.41f, 1.41f);
        bj5VarI.h(17.3f, 7.7f);
        bj5VarI.e(0.38f, -0.38f, 0.38f, -1.02f, 0.0f, -1.4f);
        kq5.C(bj5VarI, 21.54f, 6.29f, -9.88f, 9.88f);
        bj5VarI.i(-3.48f, -3.47f);
        bj5VarI.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarI.i(4.18f, 4.18f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.h(22.95f, 7.71f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.g(-0.01f);
        bj5VarI.e(-0.38f, -0.4f, -1.01f, -0.4f, -1.4f, -0.01f);
        hi0.y(bj5VarI, 1.12f, 14.12f, 5.3f, 18.3f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.i(0.7f, -0.7f);
        bj5VarI.i(-4.88f, -4.9f);
        bj5VarI.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.42f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final int b(cn5 cn5Var) {
        cn5Var.getClass();
        int iOrdinal = cn5Var.ordinal();
        if (iOrdinal == 0) {
            return 3;
        }
        if (iOrdinal == 1) {
            return 4;
        }
        if (iOrdinal == 2) {
            return 5;
        }
        if (iOrdinal == 3) {
            return 2;
        }
        ev2.m();
        return 0;
    }

    public static final lu4 c(lu4 lu4Var, z83 z83Var) {
        return lu4Var.c(new rb5(z83Var));
    }
}
