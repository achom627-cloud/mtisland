package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class op8 {
    public static final ij1 a = new ij1(534186789, false, new lj1(17));
    public static final ij1 b = new ij1(-1825913305, false, new mj1(0));
    public static final ij1 c = new ij1(829718633, false, new mj1(1));
    public static kt3 d;
    public static kt3 e;

    public static final kt3 a() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Cloud", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 6.0f);
        bj5VarI.e(2.62f, 0.0f, 4.88f, 1.86f, 5.39f, 4.43f);
        bj5VarI.i(0.3f, 1.5f);
        bj5VarI.i(1.53f, 0.11f);
        bj5VarI.e(1.56f, 0.1f, 2.78f, 1.41f, 2.78f, 2.96f);
        bj5VarI.e(0.0f, 1.65f, -1.35f, 3.0f, -3.0f, 3.0f);
        bj5VarI.f(6.0f);
        bj5VarI.e(-2.21f, 0.0f, -4.0f, -1.79f, -4.0f, -4.0f);
        bj5VarI.e(0.0f, -2.05f, 1.53f, -3.76f, 3.56f, -3.97f);
        bj5VarI.i(1.07f, -0.11f);
        bj5VarI.i(0.5f, -0.95f);
        bj5VarI.d(8.08f, 7.14f, 9.94f, 6.0f, 12.0f, 6.0f);
        bj5VarI.k(0.0f, -2.0f);
        bj5VarI.d(9.11f, 4.0f, 6.6f, 5.64f, 5.35f, 8.04f);
        bj5VarI.d(2.34f, 8.36f, 0.0f, 10.91f, 0.0f, 14.0f);
        bj5VarI.e(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        bj5VarI.g(13.0f);
        bj5VarI.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        bj5VarI.e(0.0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
        bj5VarI.d(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }

    public static final fi b(xq1 xq1Var) {
        fi fiVar = (fi) xq1Var.Q(sv4.Y);
        if (fiVar != null) {
            return fiVar;
        }
        ev2.r("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        return null;
    }

    public static final kt3 c() {
        kt3 kt3Var = e;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ViewColumn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(14.67f, 6.0f, 12.0f);
        bj5VarI.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarI.g(-3.33f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.n(6.0f);
        bj5VarI.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarI.g(3.33f);
        bj5VarI.d(14.22f, 5.0f, 14.67f, 5.45f, 14.67f, 6.0f);
        bj5VarI.c();
        bj5VarI.j(16.67f, 19.0f);
        bj5VarI.f(20.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.n(6.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.g(-3.33f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(12.0f);
        bj5VarI.d(15.67f, 18.55f, 16.11f, 19.0f, 16.67f, 19.0f);
        bj5VarI.c();
        bj5VarI.j(8.33f, 18.0f);
        bj5VarI.n(6.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.f(4.0f);
        bj5VarI.d(3.45f, 5.0f, 3.0f, 5.45f, 3.0f, 6.0f);
        bj5VarI.o(12.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(3.33f);
        bj5VarI.d(7.89f, 19.0f, 8.33f, 18.55f, 8.33f, 18.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        e = kt3VarB;
        return kt3VarB;
    }

    public static final Object d(z83 z83Var, e67 e67Var) {
        xq1 xq1Var = e67Var.V;
        xq1Var.getClass();
        return b(xq1Var).a(new ne3(1, z83Var), e67Var);
    }
}
