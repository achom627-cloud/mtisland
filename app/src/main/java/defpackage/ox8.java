package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ox8 {
    public static final ij1 a = new ij1(-1518938815, false, new mj1(6));
    public static final ij1 b = new ij1(-777266369, false, new mj1(7));
    public static kt3 c;
    public static kt3 d;

    public static final d03 a(gv4 gv4Var, int i) {
        if (i == 0) {
            return gv4Var.f();
        }
        if (i == 1) {
            return gv4Var.a();
        }
        if (i == 2) {
            return gv4Var.d();
        }
        if (i == 3) {
            return gv4Var.c();
        }
        if (i == 4) {
            return gv4Var.e();
        }
        return i == 5 ? gv4Var.b() : gv4Var.f();
    }

    public static final kt3 b() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.CoffeeMaker", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(18.0f, 6.0f);
        bj5Var.n(4.0f);
        bj5Var.g(1.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.o(0.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.f(6.0f);
        bj5Var.d(4.9f, 2.0f, 4.0f, 2.9f, 4.0f, 4.0f);
        bj5Var.o(16.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(13.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.o(0.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.g(-3.03f);
        bj5Var.d(17.2f, 19.09f, 18.0f, 17.64f, 18.0f, 16.0f);
        bj5Var.o(-3.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.g(-6.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(3.0f);
        bj5Var.e(0.0f, 1.64f, 0.81f, 3.09f, 2.03f, 4.0f);
        bj5Var.f(6.0f);
        bj5Var.n(4.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.g(8.0f);
        bj5Var.d(17.55f, 7.0f, 18.0f, 6.55f, 18.0f, 6.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(13.0f, 9.0f));
        arrayList.add(new tj5(-1.0f, 0.0f));
        arrayList.add(new pj5(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
        arrayList.add(new pj5(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Outlined.ViewList", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(3.0f, 5.0f);
        bj5Var.o(14.0f);
        bj5Var.g(18.0f);
        bj5Var.n(5.0f);
        bj5Var.f(3.0f);
        bj5Var.c();
        bj5Var.j(7.0f, 7.0f);
        bj5Var.o(2.0f);
        bj5Var.f(5.0f);
        bj5Var.n(7.0f);
        bj5Var.f(7.0f);
        bj5Var.c();
        bj5Var.j(5.0f, 13.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.f(5.0f);
        bj5Var.c();
        bj5Var.j(5.0f, 15.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.f(5.0f);
        bj5Var.n(15.0f);
        bj5Var.c();
        bj5Var.j(19.0f, 17.0f);
        bj5Var.f(9.0f);
        bj5Var.o(-2.0f);
        kq5.v(bj5Var, 10.0f, 17.0f, 19.0f, 13.0f);
        bj5Var.f(9.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(10.0f);
        bj5Var.n(13.0f);
        bj5Var.c();
        bj5Var.j(19.0f, 9.0f);
        bj5Var.f(9.0f);
        bj5Var.n(7.0f);
        bj5Var.g(10.0f);
        bj5Var.n(9.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }

    public static final d03 d(int i, ra3 ra3Var) {
        return a(((hn4) ra3Var.j(jn4.a)).d, i);
    }
}
