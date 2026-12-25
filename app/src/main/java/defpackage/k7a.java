package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k7a {
    public static e68 a;
    public static kt3 b;
    public static final /* synthetic */ int c = 0;

    public static final long a(int i) {
        long j = ((long) i) << 32;
        int i2 = v34.O;
        return j;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.BrightnessMedium", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 8.69f);
        bj5Var.h(20.0f, 4.0f);
        bj5Var.g(-4.69f);
        bj5Var.h(12.0f, 0.69f);
        bj5Var.h(8.69f, 4.0f);
        bj5Var.h(4.0f, 4.0f);
        bj5Var.o(4.69f);
        bj5Var.h(0.69f, 12.0f);
        bj5Var.h(4.0f, 15.31f);
        bj5Var.h(4.0f, 20.0f);
        bj5Var.g(4.69f);
        bj5Var.h(12.0f, 23.31f);
        bj5Var.h(15.31f, 20.0f);
        bj5Var.h(20.0f, 20.0f);
        bj5Var.o(-4.69f);
        hi0.A(bj5Var, 23.31f, 12.0f, 20.0f, 8.69f);
        bj5Var.j(18.0f, 14.48f);
        bj5Var.h(18.0f, 18.0f);
        bj5Var.g(-3.52f);
        bj5Var.h(12.0f, 20.48f);
        bj5Var.h(9.52f, 18.0f);
        bj5Var.h(6.0f, 18.0f);
        bj5Var.o(-3.52f);
        bj5Var.h(3.52f, 12.0f);
        bj5Var.h(6.0f, 9.52f);
        bj5Var.h(6.0f, 6.0f);
        bj5Var.g(3.52f);
        bj5Var.h(12.0f, 3.52f);
        bj5Var.h(14.48f, 6.0f);
        bj5Var.h(18.0f, 6.0f);
        bj5Var.o(3.52f);
        hi0.A(bj5Var, 20.48f, 12.0f, 18.0f, 14.48f);
        bj5Var.j(12.0f, 6.0f);
        bj5Var.o(12.0f);
        bj5Var.e(3.31f, 0.0f, 6.0f, -2.69f, 6.0f, -6.0f);
        bj5Var.m(-2.69f, -6.0f, -6.0f, -6.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static synchronized v6a c(String str) {
        v6a v6aVar;
        byte b2 = (byte) (((byte) (0 | 1)) | 2);
        int i = 3;
        if (b2 != 3) {
            StringBuilder sb = new StringBuilder();
            if ((b2 & 1) == 0) {
                sb.append(" enableFirelog");
            }
            if ((b2 & 2) == 0) {
                sb.append(" firelogEventType");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        c6a c6aVar = new c6a(str, 1);
        synchronized (k7a.class) {
            try {
                if (a == null) {
                    a = new e68(i);
                }
                v6aVar = (v6a) a.r(c6aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return v6aVar;
        return v6aVar;
    }
}
