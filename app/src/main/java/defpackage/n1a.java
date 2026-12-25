package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n1a {
    public static kt3 a;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Air", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(14.5f, 17.0f);
        bj5VarI.e(0.0f, 1.65f, -1.35f, 3.0f, -3.0f, 3.0f);
        bj5VarI.m(-3.0f, -1.35f, -3.0f, -3.0f);
        bj5VarI.g(2.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.f(2.0f);
        bj5VarI.o(-2.0f);
        bj5VarI.g(9.5f);
        bj5VarI.d(13.15f, 14.0f, 14.5f, 15.35f, 14.5f, 17.0f);
        bj5VarI.c();
        bj5VarI.j(19.0f, 6.5f);
        bj5VarI.d(19.0f, 4.57f, 17.43f, 3.0f, 15.5f, 3.0f);
        bj5VarI.l(12.0f, 4.57f, 12.0f, 6.5f);
        bj5VarI.g(2.0f);
        bj5VarI.d(14.0f, 5.67f, 14.67f, 5.0f, 15.5f, 5.0f);
        bj5VarI.l(17.0f, 5.67f, 17.0f, 6.5f);
        bj5VarI.l(16.33f, 8.0f, 15.5f, 8.0f);
        bj5VarI.f(2.0f);
        bj5VarI.o(2.0f);
        bj5VarI.g(13.5f);
        bj5VarI.d(17.43f, 10.0f, 19.0f, 8.43f, 19.0f, 6.5f);
        bj5VarI.c();
        bj5VarI.j(18.5f, 11.0f);
        bj5VarI.f(2.0f);
        bj5VarI.o(2.0f);
        bj5VarI.g(16.5f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI.l(19.33f, 16.0f, 18.5f, 16.0f);
        bj5VarI.o(2.0f);
        bj5VarI.e(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        bj5VarI.l(20.43f, 11.0f, 18.5f, 11.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Garage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarJ = j33.j(20.0f, 2.0f, 4.0f);
        bj5VarJ.d(2.9f, 2.0f, 2.0f, 2.9f, 2.0f, 4.0f);
        bj5VarJ.o(16.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(16.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(4.0f);
        bj5VarJ.d(22.0f, 2.9f, 21.1f, 2.0f, 20.0f, 2.0f);
        bj5VarJ.c();
        bj5VarJ.j(20.0f, 20.0f);
        bj5VarJ.f(4.0f);
        bj5VarJ.n(4.0f);
        bj5VarJ.g(16.0f);
        bj5VarJ.n(20.0f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(9.0f, 13.0f));
        arrayList.add(new tj5(-1.0f, 0.0f));
        arrayList.add(new pj5(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
        arrayList.add(new pj5(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new lj5(15.0f, 13.0f));
        arrayList2.add(new tj5(-1.0f, 0.0f));
        arrayList2.add(new pj5(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
        arrayList2.add(new pj5(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
        jt3.a(jt3Var, arrayList2, 0, ex6Var3);
        ex6 ex6Var4 = new ex6(j);
        bj5 bj5VarV = j33.v(5.78f, 18.5f, 0.44f);
        bj5VarV.d(6.65f, 18.5f, 7.0f, 18.14f, 7.0f, 17.69f);
        bj5VarV.n(16.5f);
        bj5VarV.g(10.0f);
        bj5VarV.o(1.19f);
        bj5VarV.e(0.0f, 0.45f, 0.34f, 0.81f, 0.78f, 0.81f);
        bj5VarV.g(0.44f);
        bj5VarV.e(0.43f, 0.0f, 0.78f, -0.36f, 0.78f, -0.81f);
        bj5VarV.o(-6.5f);
        bj5VarV.e(-0.82f, -2.46f, -1.34f, -4.03f, -1.56f, -4.69f);
        bj5VarV.e(-0.05f, -0.16f, -0.12f, -0.29f, -0.19f, -0.4f);
        bj5VarV.e(-0.02f, -0.02f, -0.03f, -0.04f, -0.05f, -0.07f);
        bj5VarV.e(-0.38f, -0.52f, -0.92f, -0.53f, -0.92f, -0.53f);
        bj5VarV.f(7.72f);
        bj5VarV.e(0.0f, 0.0f, -0.54f, 0.01f, -0.92f, 0.54f);
        bj5VarV.d(6.78f, 6.06f, 6.77f, 6.08f, 6.75f, 6.1f);
        bj5VarV.d(6.68f, 6.21f, 6.61f, 6.34f, 6.56f, 6.5f);
        bj5VarV.d(6.34f, 7.16f, 5.82f, 8.72f, 5.0f, 11.19f);
        bj5VarV.o(6.5f);
        bj5VarV.d(5.0f, 18.14f, 5.35f, 18.5f, 5.78f, 18.5f);
        hi0.t(bj5VarV, 8.33f, 7.5f, 7.34f);
        bj5VarV.i(0.23f, 0.69f);
        bj5VarV.i(0.43f, 1.31f);
        bj5VarV.f(7.67f);
        bj5VarV.h(8.33f, 7.5f);
        bj5VarV.c();
        bj5VarV.j(7.0f, 11.51f);
        bj5VarV.n(11.5f);
        bj5VarV.g(10.0f);
        bj5VarV.o(0.01f);
        bj5VarV.o(2.99f);
        bj5VarV.f(7.0f);
        bj5VarV.n(11.51f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var4);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final Object c(nk6 nk6Var, yk6 yk6Var) {
        Object objG = nk6Var.U.g(yk6Var);
        if (objG == null) {
            return null;
        }
        return objG;
    }
}
