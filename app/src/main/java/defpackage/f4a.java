package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f4a {
    public static kt3 a;
    public static kt3 b;

    public static final ju a(boolean z) {
        ju juVar = new ju();
        juVar.a = z ? 1 : 0;
        return juVar;
    }

    public static final lu b(int i) {
        lu luVar = new lu();
        luVar.a = i;
        return luVar;
    }

    public static final ou c(Object obj) {
        ou ouVar = new ou();
        ouVar.a = obj;
        return ouVar;
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.HowToVote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(18.0f, 13.0f);
        bj5Var.g(-0.68f);
        bj5Var.i(-2.0f, 2.0f);
        bj5Var.g(1.91f);
        bj5Var.h(19.0f, 17.0f);
        bj5Var.h(5.0f, 17.0f);
        bj5Var.i(1.78f, -2.0f);
        bj5Var.g(2.05f);
        bj5Var.i(-2.0f, -2.0f);
        bj5Var.h(6.0f, 13.0f);
        bj5Var.i(-3.0f, 3.0f);
        bj5Var.o(4.0f);
        bj5Var.e(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
        bj5Var.h(19.0f, 22.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        bj5Var.o(-4.0f);
        bj5Var.i(-3.0f, -3.0f);
        bj5Var.c();
        bj5Var.j(19.0f, 20.0f);
        kq5.B(bj5Var, 5.0f, 20.0f, -1.0f, 14.0f);
        bj5Var.o(1.0f);
        bj5Var.c();
        bj5Var.j(11.34f, 15.02f);
        bj5Var.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5Var.i(6.36f, -6.36f);
        bj5Var.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5Var.h(14.16f, 2.3f);
        bj5Var.e(-0.38f, -0.4f, -1.01f, -0.4f, -1.4f, -0.01f);
        bj5Var.h(6.39f, 8.66f);
        bj5Var.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5Var.i(4.95f, 4.95f);
        bj5Var.c();
        bj5Var.j(13.46f, 4.41f);
        bj5Var.h(17.0f, 7.95f);
        bj5Var.i(-4.95f, 4.95f);
        j33.t(bj5Var, -3.54f, -3.54f, 4.95f, -4.95f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 e() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.SkipNext", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(7.58f, 16.89f, 5.77f, -4.07f);
        bj5VarW.e(0.56f, -0.4f, 0.56f, -1.24f, 0.0f, -1.63f);
        bj5VarW.h(7.58f, 7.11f);
        bj5VarW.d(6.91f, 6.65f, 6.0f, 7.12f, 6.0f, 7.93f);
        bj5VarW.o(8.14f);
        bj5VarW.e(0.0f, 0.81f, 0.91f, 1.28f, 1.58f, 0.82f);
        kq5.u(bj5VarW, 16.0f, 7.0f, 10.0f);
        bj5VarW.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarW.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarW.n(7.0f);
        bj5VarW.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarW.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
