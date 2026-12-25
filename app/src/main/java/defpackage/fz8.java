package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fz8 {
    public static final ij1 a = new ij1(-2100526449, false, new mj1(8));
    public static kt3 b;
    public static kt3 c;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.CoffeeMaker", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(18.0f, 6.0f);
        bj5Var.n(4.0f);
        bj5Var.g(2.0f);
        bj5Var.n(2.0f);
        bj5Var.f(6.0f);
        bj5Var.d(4.9f, 2.0f, 4.0f, 2.9f, 4.0f, 4.0f);
        bj5Var.o(16.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(14.0f);
        bj5Var.o(-2.0f);
        bj5Var.g(-4.03f);
        bj5Var.d(17.2f, 19.09f, 18.0f, 17.64f, 18.0f, 16.0f);
        bj5Var.o(-5.0f);
        bj5Var.f(8.0f);
        bj5Var.o(5.0f);
        bj5Var.e(0.0f, 1.64f, 0.81f, 3.09f, 2.03f, 4.0f);
        bj5Var.f(6.0f);
        bj5Var.n(4.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.g(8.0f);
        bj5Var.d(17.55f, 7.0f, 18.0f, 6.55f, 18.0f, 6.0f);
        bj5Var.c();
        bj5Var.j(10.0f, 16.0f);
        bj5Var.o(-3.0f);
        bj5Var.g(6.0f);
        bj5Var.o(3.0f);
        bj5Var.e(0.0f, 1.65f, -1.35f, 3.0f, -3.0f, 3.0f);
        bj5Var.l(10.0f, 17.65f, 10.0f, 16.0f);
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
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Mouse", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(13.0f, 1.07f);
        bj5Var.h(13.0f, 9.0f);
        bj5Var.g(7.0f);
        bj5Var.e(0.0f, -4.08f, -3.05f, -7.44f, -7.0f, -7.93f);
        bj5Var.c();
        bj5Var.j(4.0f, 15.0f);
        bj5Var.e(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
        bj5Var.m(8.0f, -3.58f, 8.0f, -8.0f);
        bj5Var.o(-4.0f);
        bj5Var.h(4.0f, 11.0f);
        bj5Var.o(4.0f);
        bj5Var.c();
        bj5Var.j(11.0f, 1.07f);
        bj5Var.d(7.05f, 1.56f, 4.0f, 4.92f, 4.0f, 9.0f);
        bj5Var.g(7.0f);
        bj5Var.h(11.0f, 1.07f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final cu7 c(pb1 pb1Var, ju7 ju7Var, gu7 gu7Var, cs1 cs1Var, ra3 ra3Var) {
        if (gu7Var == null) {
            gu7Var = iz8.d(ju7Var);
        }
        gu7Var.getClass();
        cs1Var.getClass();
        iu7 iu7VarH = ju7Var.h();
        iu7VarH.getClass();
        gh5 gh5Var = new gh5(iu7VarH, gu7Var, cs1Var);
        String strC = pb1Var.c();
        if (strC != null) {
            return gh5Var.B(pb1Var, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC));
        }
        ev2.o("Local and anonymous classes can not be ViewModels");
        return null;
    }
}
