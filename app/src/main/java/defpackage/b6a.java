package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b6a {
    public static kt3 a;
    public static kt3 b;

    public static m40 a(ye yeVar, int i) {
        m40 m40Var = new m40(yeVar, (((long) yeVar.a.getHeight()) & 4294967295L) | (((long) yeVar.a.getWidth()) << 32));
        m40Var.b0 = i;
        return m40Var;
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Outlined.InsertDriveFile", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarJ = j33.j(14.0f, 2.0f, 6.0f);
        bj5VarJ.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5VarJ.h(4.0f, 20.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
        bj5VarJ.f(18.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(8.0f);
        bj5VarJ.i(-6.0f, -6.0f);
        bj5VarJ.c();
        bj5VarJ.j(6.0f, 20.0f);
        bj5VarJ.n(4.0f);
        bj5VarJ.g(7.0f);
        bj5VarJ.o(5.0f);
        bj5VarJ.g(5.0f);
        bj5VarJ.o(11.0f);
        bj5VarJ.f(6.0f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.StopCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.e(0.0f, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 20.0f);
        bj5VarI.e(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        bj5VarI.m(3.58f, -8.0f, 8.0f, -8.0f);
        bj5VarI.m(8.0f, 3.58f, 8.0f, 8.0f);
        bj5VarI.l(16.42f, 20.0f, 12.0f, 20.0f);
        bj5VarI.c();
        bj5VarI.j(16.0f, 16.0f);
        bj5VarI.f(8.0f);
        bj5VarI.n(8.0f);
        bj5VarI.g(8.0f);
        bj5VarI.n(16.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
