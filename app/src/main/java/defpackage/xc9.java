package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xc9 {
    public static final v2 a = new v2("NULL", 2);
    public static final v2 b = new v2("UNINITIALIZED", 2);
    public static final v2 c = new v2("DONE", 2);
    public static kt3 d;
    public static kt3 e;

    public static final kt3 a() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Dns", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarJ = j33.j(19.0f, 13.0f, 5.0f);
        bj5VarJ.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarJ.o(4.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(14.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.o(-4.0f);
        bj5VarJ.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarJ.c();
        bj5VarJ.j(7.0f, 19.0f);
        bj5VarJ.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarJ.m(0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarJ.m(2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarJ.m(-0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarJ.c();
        bj5VarJ.j(19.0f, 3.0f);
        bj5VarJ.f(5.0f);
        bj5VarJ.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarJ.o(4.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(14.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(5.0f);
        bj5VarJ.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarJ.c();
        bj5VarJ.j(7.0f, 9.0f);
        bj5VarJ.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarJ.m(0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarJ.m(2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarJ.m(-0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = e;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.PlayCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(9.5f, 14.67f);
        bj5VarI.n(9.33f);
        bj5VarI.e(0.0f, -0.79f, 0.88f, -1.27f, 1.54f, -0.84f);
        bj5VarI.i(4.15f, 2.67f);
        bj5VarI.e(0.61f, 0.39f, 0.61f, 1.29f, 0.0f, 1.68f);
        bj5VarI.i(-4.15f, 2.67f);
        bj5VarI.d(10.38f, 15.94f, 9.5f, 15.46f, 9.5f, 14.67f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        e = kt3VarB;
        return kt3VarB;
    }
}
