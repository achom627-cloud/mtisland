package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j69 {
    public static final hs1 a = hs1.U;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.NotificationsOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 22.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.g(-4.0f);
        bj5VarI.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(18.0f, 11.0f);
        bj5VarI.e(0.0f, -3.07f, -1.64f, -5.64f, -4.5f, -6.32f);
        bj5VarI.h(13.5f, 4.0f);
        bj5VarI.e(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        bj5VarI.m(-1.5f, 0.67f, -1.5f, 1.5f);
        bj5VarI.o(0.68f);
        bj5VarI.e(-0.24f, 0.06f, -0.47f, 0.15f, -0.69f, 0.23f);
        hi0.A(bj5VarI, 18.0f, 13.1f, 18.0f, 11.0f);
        bj5VarI.j(5.41f, 3.35f);
        bj5VarI.h(4.0f, 4.76f);
        bj5VarI.i(2.81f, 2.81f);
        bj5VarI.d(6.29f, 8.57f, 6.0f, 9.73f, 6.0f, 11.0f);
        bj5VarI.o(5.0f);
        bj5VarI.i(-1.29f, 1.29f);
        bj5VarI.e(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f);
        bj5VarI.g(12.83f);
        bj5VarI.i(1.74f, 1.74f);
        j33.x(bj5VarI, 1.41f, -1.41f, 5.41f, 3.35f);
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final void b(xq1 xq1Var, Throwable th) {
        if (th instanceof te2) {
            th = ((te2) th).U;
        }
        try {
            ar1 ar1Var = (ar1) xq1Var.Q(g68.X);
            if (ar1Var != null) {
                ar1Var.R(xq1Var, th);
            } else {
                i69.c(xq1Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                fv9.a(runtimeException, th);
                th = runtimeException;
            }
            i69.c(xq1Var, th);
        }
    }

    public static void c(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                b66.d(kq5.l(i2, "at index ", new StringBuilder(String.valueOf(i2).length() + 9)));
                return;
            }
        }
    }
}
