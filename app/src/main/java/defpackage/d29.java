package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d29 {
    public static final ij1 a = new ij1(-91331245, false, new lj1(23));
    public static kt3 b;

    public static void a(n05 n05Var, String str, List list, ij1 ij1Var, int i) {
        if ((i & 2) != 0) {
            list = kr2.U;
        }
        t15 t15Var = n05Var.f;
        t15Var.getClass();
        e70 e70Var = new e70((ek1) t15Var.b(k39.a(ek1.class)), str, ij1Var, 1);
        for (qz4 qz4Var : list) {
            e70Var.c.put(qz4Var.a, qz4Var.b);
        }
        n05Var.h.add(e70Var.a());
    }

    public static void b(n05 n05Var, String str, List list, ij1 ij1Var, int i) {
        if ((i & 2) != 0) {
            list = kr2.U;
        }
        qd2 qd2Var = new qd2(7, false);
        t15 t15Var = n05Var.f;
        t15Var.getClass();
        pd2 pd2Var = new pd2((od2) t15Var.b(k39.a(od2.class)), str, qd2Var, ij1Var);
        for (qz4 qz4Var : list) {
            pd2Var.c.put(qz4Var.a, qz4Var.b);
        }
        n05Var.h.add(pd2Var.a());
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Outlined.VolumeMute", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(14.0f, 8.83f);
        bj5Var.o(6.34f);
        bj5Var.h(11.83f, 13.0f);
        bj5Var.f(9.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(2.83f);
        bj5Var.h(14.0f, 8.83f);
        bj5Var.j(16.0f, 4.0f);
        bj5Var.i(-5.0f, 5.0f);
        bj5Var.f(7.0f);
        bj5Var.o(6.0f);
        bj5Var.g(4.0f);
        bj5Var.i(5.0f, 5.0f);
        bj5Var.n(4.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final Object d(Object obj) {
        return obj instanceof hi1 ? fy9.c(((hi1) obj).a) : obj;
    }
}
