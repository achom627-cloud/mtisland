package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o7a {
    public static kt3 a;
    public static kt3 b;
    public static kt3 c;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Brush", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(7.0f, 16.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.e(-0.17f, 0.0f, -0.33f, -0.02f, -0.5f, -0.05f);
        bj5VarI.e(0.31f, -0.55f, 0.5f, -1.21f, 0.5f, -1.95f);
        bj5VarI.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarI.j(18.67f, 3.0f);
        bj5VarI.e(-0.26f, 0.0f, -0.51f, 0.1f, -0.71f, 0.29f);
        bj5VarI.h(9.0f, 12.25f);
        bj5VarI.h(11.75f, 15.0f);
        bj5VarI.i(8.96f, -8.96f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.i(-1.34f, -1.34f);
        bj5VarI.e(-0.2f, -0.2f, -0.45f, -0.29f, -0.7f, -0.29f);
        bj5VarI.c();
        bj5VarI.j(7.0f, 14.0f);
        bj5VarI.e(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        bj5VarI.e(0.0f, 1.31f, -1.16f, 2.0f, -2.0f, 2.0f);
        bj5VarI.e(0.92f, 1.22f, 2.49f, 2.0f, 4.0f, 2.0f);
        bj5VarI.e(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        bj5VarI.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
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
        jt3 jt3Var = new jt3("Rounded.Keyboard", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(20.0f, 5.0f, 4.0f, 5.0f);
        bj5VarK.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5VarK.h(2.0f, 17.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(16.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(22.0f, 7.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        uq1.t(bj5VarK, 11.0f, 8.0f, 2.0f, 2.0f);
        bj5VarK.g(-2.0f);
        bj5VarK.h(11.0f, 8.0f);
        bj5VarK.c();
        hi0.B(bj5VarK, 11.0f, 11.0f, 2.0f, 2.0f);
        uq1.y(bj5VarK, -2.0f, -2.0f, 8.0f, 8.0f);
        hi0.u(bj5VarK, 2.0f, 2.0f, 8.0f, 10.0f);
        hi0.z(bj5VarK, 8.0f, 8.0f, 8.0f, 11.0f);
        hi0.u(bj5VarK, 2.0f, 2.0f, 8.0f, 13.0f);
        bj5VarK.o(-2.0f);
        bj5VarK.c();
        bj5VarK.j(7.0f, 13.0f);
        kq5.B(bj5VarK, 5.0f, 13.0f, -2.0f, 2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.c();
        bj5VarK.j(7.0f, 10.0f);
        bj5VarK.h(5.0f, 10.0f);
        uq1.A(bj5VarK, 5.0f, 8.0f, 2.0f, 2.0f);
        bj5VarK.j(15.0f, 17.0f);
        bj5VarK.h(9.0f, 17.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(6.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.m(-0.45f, 1.0f, -1.0f, 1.0f);
        uq1.t(bj5VarK, 16.0f, 13.0f, -2.0f, -2.0f);
        uq1.y(bj5VarK, 2.0f, 2.0f, 16.0f, 10.0f);
        uq1.C(bj5VarK, -2.0f, 14.0f, 8.0f, 2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.c();
        bj5VarK.j(19.0f, 13.0f);
        bj5VarK.g(-2.0f);
        bj5VarK.o(-2.0f);
        bj5VarK.g(2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.c();
        bj5VarK.j(19.0f, 10.0f);
        uq1.C(bj5VarK, -2.0f, 17.0f, 8.0f, 2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SurroundSound", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarJ = j33.j(20.0f, 4.0f, 4.0f);
        bj5VarJ.d(2.9f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
        bj5VarJ.o(12.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(16.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(6.0f);
        bj5VarJ.d(22.0f, 4.9f, 21.1f, 4.0f, 20.0f, 4.0f);
        bj5VarJ.c();
        bj5VarJ.j(20.0f, 18.0f);
        bj5VarJ.f(4.0f);
        bj5VarJ.n(6.0f);
        bj5VarJ.g(16.0f);
        bj5VarJ.n(18.0f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(8.29f, 15.71f));
        arrayList.add(new ij5(7.27f, 14.69f, 6.75f, 13.35f, 6.75f, 12.0f));
        arrayList.add(new qj5(0.0f, -1.35f, 0.52f, -2.69f, 1.53f, -3.72f));
        arrayList.add(new kj5(7.05f, 7.05f));
        arrayList.add(new ij5(5.68f, 8.41f, 5.0f, 10.21f, 5.0f, 12.0f));
        arrayList.add(new vj5(0.68f, 3.59f, 2.06f, 4.94f));
        arrayList.add(new kj5(8.29f, 15.71f));
        hj5 hj5Var = hj5.c;
        arrayList.add(hj5Var);
        jt3.a(jt3Var, arrayList, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        bj5 bj5VarI = j33.i(12.0f, 15.5f);
        bj5VarI.e(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        bj5VarI.e(0.0f, -1.93f, -1.57f, -3.5f, -3.5f, -3.5f);
        bj5VarI.e(-1.93f, 0.0f, -3.5f, 1.57f, -3.5f, 3.5f);
        bj5VarI.d(8.5f, 13.93f, 10.07f, 15.5f, 12.0f, 15.5f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 10.5f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI.m(-0.67f, 1.5f, -1.5f, 1.5f);
        bj5VarI.m(-1.5f, -0.67f, -1.5f, -1.5f);
        bj5VarI.l(11.17f, 10.5f, 12.0f, 10.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var3);
        ex6 ex6Var4 = new ex6(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new lj5(15.72f, 15.72f));
        arrayList2.add(new sj5(1.23f, 1.23f));
        arrayList2.add(new ij5(18.32f, 15.59f, 19.0f, 13.79f, 19.0f, 12.0f));
        arrayList2.add(new vj5(-0.68f, -3.59f, -2.06f, -4.94f));
        arrayList2.add(new sj5(-1.23f, 1.23f));
        arrayList2.add(new qj5(1.02f, 1.02f, 1.54f, 2.36f, 1.54f, 3.71f));
        arrayList2.add(new ij5(17.25f, 13.35f, 16.73f, 14.69f, 15.72f, 15.72f));
        arrayList2.add(hj5Var);
        jt3.a(jt3Var, arrayList2, 0, ex6Var4);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
