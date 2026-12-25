package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m1a {
    public static kt3 a;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Air", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(14.35f, 17.95f);
        bj5VarI.e(-0.28f, 0.89f, -1.01f, 1.62f, -1.9f, 1.9f);
        bj5VarI.e(-1.51f, 0.48f, -2.94f, -0.23f, -3.59f, -1.42f);
        bj5VarI.d(8.51f, 17.78f, 9.03f, 17.0f, 9.77f, 17.0f);
        bj5VarI.g(0.01f);
        bj5VarI.e(0.34f, 0.0f, 0.68f, 0.16f, 0.84f, 0.46f);
        bj5VarI.e(0.17f, 0.32f, 0.5f, 0.54f, 0.89f, 0.54f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.f(3.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.o(0.0f);
        bj5VarI.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarI.g(8.5f);
        bj5VarI.d(13.46f, 14.0f, 15.0f, 15.9f, 14.35f, 17.95f);
        bj5VarI.c();
        bj5VarI.j(18.91f, 5.67f);
        bj5VarI.e(-0.29f, -1.26f, -1.32f, -2.29f, -2.58f, -2.58f);
        bj5VarI.e(-1.76f, -0.4f, -3.37f, 0.53f, -4.02f, 1.98f);
        bj5VarI.d(12.0f, 5.74f, 12.48f, 6.5f, 13.21f, 6.5f);
        bj5VarI.g(0.0f);
        bj5VarI.e(0.39f, 0.0f, 0.75f, -0.22f, 0.9f, -0.57f);
        bj5VarI.d(14.34f, 5.38f, 14.87f, 5.0f, 15.5f, 5.0f);
        bj5VarI.d(16.33f, 5.0f, 17.0f, 5.67f, 17.0f, 6.5f);
        bj5VarI.l(16.33f, 8.0f, 15.5f, 8.0f);
        bj5VarI.f(3.0f);
        bj5VarI.d(2.45f, 8.0f, 2.0f, 8.45f, 2.0f, 9.0f);
        bj5VarI.o(0.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(12.5f);
        bj5VarI.d(17.7f, 10.0f, 19.43f, 7.96f, 18.91f, 5.67f);
        hi0.y(bj5VarI, 18.4f, 11.0f, 3.0f, 11.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(0.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(15.5f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI.e(0.0f, 0.63f, -0.38f, 1.16f, -0.93f, 1.39f);
        bj5VarI.e(-0.36f, 0.15f, -0.57f, 0.51f, -0.57f, 0.9f);
        bj5VarI.o(0.0f);
        bj5VarI.e(0.0f, 0.73f, 0.76f, 1.21f, 1.43f, 0.91f);
        bj5VarI.e(1.43f, -0.64f, 2.35f, -2.21f, 2.0f, -3.93f);
        bj5VarI.d(21.59f, 12.13f, 20.07f, 11.0f, 18.4f, 11.0f);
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
        jt3 jt3Var = new jt3("Rounded.Garage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(15.0f, 13.0f));
        arrayList.add(new tj5(-1.0f, 0.0f));
        arrayList.add(new pj5(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
        arrayList.add(new pj5(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new lj5(9.0f, 13.0f));
        arrayList2.add(new tj5(-1.0f, 0.0f));
        arrayList2.add(new pj5(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
        arrayList2.add(new pj5(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
        jt3.a(jt3Var, arrayList2, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new lj5(8.33f, 7.5f));
        arrayList3.add(new sj5(-0.66f, 2.0f));
        arrayList3.add(new sj5(8.66f, 0.0f));
        arrayList3.add(new sj5(-0.66f, -2.0f));
        arrayList3.add(hj5.c);
        jt3.a(jt3Var, arrayList3, 0, ex6Var3);
        ex6 ex6Var4 = new ex6(j);
        bj5 bj5VarJ = j33.j(20.0f, 2.0f, 4.0f);
        bj5VarJ.d(2.9f, 2.0f, 2.0f, 2.9f, 2.0f, 4.0f);
        bj5VarJ.o(16.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(16.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(4.0f);
        bj5VarJ.d(22.0f, 2.9f, 21.1f, 2.0f, 20.0f, 2.0f);
        bj5VarJ.c();
        bj5VarJ.j(19.0f, 17.69f);
        bj5VarJ.e(0.0f, 0.45f, -0.35f, 0.81f, -0.78f, 0.81f);
        bj5VarJ.g(-0.44f);
        bj5VarJ.e(-0.44f, 0.0f, -0.78f, -0.36f, -0.78f, -0.81f);
        bj5VarJ.n(16.5f);
        bj5VarJ.f(7.0f);
        bj5VarJ.o(1.19f);
        bj5VarJ.e(0.0f, 0.45f, -0.35f, 0.81f, -0.78f, 0.81f);
        bj5VarJ.f(5.78f);
        bj5VarJ.d(5.35f, 18.5f, 5.0f, 18.14f, 5.0f, 17.69f);
        bj5VarJ.o(-6.5f);
        bj5VarJ.d(5.82f, 8.72f, 6.34f, 7.16f, 6.56f, 6.5f);
        bj5VarJ.e(0.05f, -0.16f, 0.12f, -0.29f, 0.19f, -0.4f);
        bj5VarJ.d(6.77f, 6.08f, 6.78f, 6.06f, 6.8f, 6.04f);
        bj5VarJ.d(7.18f, 5.51f, 7.72f, 5.5f, 7.72f, 5.5f);
        bj5VarJ.g(8.56f);
        bj5VarJ.e(0.0f, 0.0f, 0.54f, 0.01f, 0.92f, 0.53f);
        bj5VarJ.e(0.02f, 0.03f, 0.03f, 0.05f, 0.05f, 0.07f);
        bj5VarJ.e(0.07f, 0.11f, 0.14f, 0.24f, 0.19f, 0.4f);
        bj5VarJ.e(0.22f, 0.66f, 0.74f, 2.23f, 1.56f, 4.69f);
        bj5VarJ.n(17.69f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var4);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final x16 c(c64 c64Var) {
        x16 x16VarB = g8a.b(c64Var, true);
        long jI = c64Var.i(x16VarB.e());
        float f = x16VarB.c;
        float f2 = x16VarB.d;
        return nv9.a(jI, c64Var.i((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L)));
    }
}
