package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bu9 {
    public static final v2 a = new v2("NO_THREAD_ELEMENTS", 2);
    public static final db7 b;
    public static final db7 c;
    public static final db7 d;
    public static kt3 e;
    public static kt3 f;

    static {
        byte b2 = 0;
        b = new db7(4, b2);
        c = new db7(5, b2);
        d = new db7(6, b2);
    }

    public static final kt3 a() {
        kt3 kt3Var = e;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Event", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(19.0f, 4.0f);
        bj5Var.g(-1.0f);
        bj5Var.h(18.0f, 2.0f);
        hi0.u(bj5Var, -2.0f, 2.0f, 8.0f, 4.0f);
        bj5Var.h(8.0f, 2.0f);
        bj5Var.h(6.0f, 2.0f);
        bj5Var.o(2.0f);
        bj5Var.h(5.0f, 4.0f);
        bj5Var.e(-1.11f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5Var.h(3.0f, 20.0f);
        bj5Var.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(14.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(21.0f, 6.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5Var, 19.0f, 20.0f, 5.0f, 20.0f);
        uq1.A(bj5Var, 5.0f, 10.0f, 14.0f, 10.0f);
        bj5Var.j(19.0f, 8.0f);
        bj5Var.h(5.0f, 8.0f);
        uq1.A(bj5Var, 5.0f, 6.0f, 14.0f, 2.0f);
        hi0.B(bj5Var, 12.0f, 13.0f, 5.0f, 5.0f);
        bj5Var.g(-5.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        e = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = f;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.QueueMusic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(22.0f, 6.0f);
        bj5Var.g(-5.0f);
        bj5Var.o(8.18f);
        bj5Var.d(16.69f, 14.07f, 16.35f, 14.0f, 16.0f, 14.0f);
        bj5Var.e(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        bj5Var.m(1.34f, 3.0f, 3.0f, 3.0f);
        bj5Var.m(3.0f, -1.34f, 3.0f, -3.0f);
        bj5Var.n(8.0f);
        bj5Var.g(3.0f);
        bj5Var.n(6.0f);
        bj5Var.c();
        bj5Var.j(15.0f, 6.0f);
        bj5Var.f(3.0f);
        bj5Var.o(2.0f);
        kq5.v(bj5Var, 12.0f, 6.0f, 15.0f, 10.0f);
        bj5Var.f(3.0f);
        bj5Var.o(2.0f);
        bj5Var.g(12.0f);
        bj5Var.n(10.0f);
        bj5Var.c();
        bj5Var.j(11.0f, 14.0f);
        bj5Var.f(3.0f);
        bj5Var.o(2.0f);
        bj5Var.g(8.0f);
        bj5Var.n(14.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        f = kt3VarB;
        return kt3VarB;
    }

    public static final void c(xq1 xq1Var, Object obj) {
        if (obj == a) {
            return;
        }
        if (!(obj instanceof ee7)) {
            Object objV = xq1Var.V(c, null);
            objV.getClass();
            ((zd7) objV).a(obj);
            return;
        }
        ee7 ee7Var = (ee7) obj;
        zd7[] zd7VarArr = ee7Var.c;
        int length = zd7VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            zd7 zd7Var = zd7VarArr[length];
            zd7Var.getClass();
            zd7Var.a(ee7Var.b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }

    public static final Object d(xq1 xq1Var) {
        Object objV = xq1Var.V(b, 0);
        objV.getClass();
        return objV;
    }

    public static final Object e(xq1 xq1Var, Object obj) {
        if (obj == null) {
            obj = d(xq1Var);
        }
        if (obj == 0) {
            return a;
        }
        if (!(obj instanceof Integer)) {
            return ((zd7) obj).b();
        }
        return xq1Var.V(d, new ee7(((Number) obj).intValue(), xq1Var));
    }
}
