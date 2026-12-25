package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k8a {
    public static kt3 a;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.TableRows", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarJ = j33.j(19.0f, 3.0f, 5.0f);
        bj5VarJ.d(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        bj5VarJ.o(14.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(14.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(5.0f);
        bj5VarJ.d(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        bj5VarJ.c();
        bj5VarJ.j(19.0f, 5.0f);
        bj5VarJ.o(3.0f);
        bj5VarJ.f(5.0f);
        bj5VarJ.n(5.0f);
        bj5VarJ.f(19.0f);
        bj5VarJ.c();
        bj5VarJ.j(19.0f, 10.0f);
        bj5VarJ.o(4.0f);
        bj5VarJ.f(5.0f);
        bj5VarJ.o(-4.0f);
        bj5VarJ.f(19.0f);
        bj5VarJ.c();
        bj5VarJ.j(5.0f, 19.0f);
        bj5VarJ.o(-3.0f);
        bj5VarJ.g(14.0f);
        bj5VarJ.o(3.0f);
        bj5VarJ.f(5.0f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final void b(m64 m64Var) {
        x99.h(m64Var).F();
    }

    public static boolean c(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(m64 m64Var, z83 z83Var) {
        z35 z35Var;
        if (((ku4) m64Var).U.h0 && (z35Var = x99.f(m64Var, 2).p0) != null) {
            z35Var.F1(z83Var, true);
        }
    }
}
