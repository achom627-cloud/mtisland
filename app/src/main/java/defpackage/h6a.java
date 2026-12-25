package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h6a {
    public static kt3 a;
    public static kt3 b;

    public static final long a(int i, int i2) {
        return (((long) i2) & 4294967295L) | (((long) i) << 32);
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Blender", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(16.13f, 15.13f);
        bj5Var.h(18.0f, 3.0f);
        bj5Var.g(-4.0f);
        bj5Var.n(2.0f);
        bj5Var.g(-4.0f);
        bj5Var.o(1.0f);
        bj5Var.f(5.0f);
        bj5Var.d(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        bj5Var.o(4.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(2.23f);
        bj5Var.i(0.64f, 4.13f);
        bj5Var.d(6.74f, 16.05f, 6.0f, 17.43f, 6.0f, 19.0f);
        bj5Var.o(1.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(8.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.o(-1.0f);
        bj5Var.d(18.0f, 17.43f, 17.26f, 16.05f, 16.13f, 15.13f);
        bj5Var.c();
        bj5Var.j(5.0f, 9.0f);
        bj5Var.n(5.0f);
        bj5Var.g(1.31f);
        bj5Var.i(0.62f, 4.0f);
        bj5Var.f(5.0f);
        bj5Var.c();
        bj5Var.j(15.67f, 5.0f);
        bj5Var.i(-1.38f, 9.0f);
        bj5Var.f(9.72f);
        bj5Var.h(8.33f, 5.0f);
        bj5Var.f(15.67f);
        bj5Var.c();
        bj5Var.j(16.0f, 20.0f);
        bj5Var.f(8.0f);
        bj5Var.o(-1.0f);
        bj5Var.e(0.0f, -1.65f, 1.35f, -3.0f, 3.0f, -3.0f);
        bj5Var.g(2.0f);
        bj5Var.e(1.65f, 0.0f, 3.0f, 1.35f, 3.0f, 3.0f);
        bj5Var.n(20.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(12.0f, 18.0f));
        arrayList.add(new tj5(-1.0f, 0.0f));
        arrayList.add(new pj5(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
        arrayList.add(new pj5(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Storage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(2.0f, 20.0f);
        bj5Var.g(20.0f);
        bj5Var.o(-4.0f);
        j33.s(bj5Var, 2.0f, 16.0f, 4.0f);
        hi0.B(bj5Var, 4.0f, 17.0f, 2.0f, 2.0f);
        j33.s(bj5Var, 4.0f, 19.0f, -2.0f);
        bj5Var.j(2.0f, 4.0f);
        bj5Var.o(4.0f);
        bj5Var.g(20.0f);
        hi0.A(bj5Var, 22.0f, 4.0f, 2.0f, 4.0f);
        bj5Var.j(6.0f, 7.0f);
        bj5Var.h(4.0f, 7.0f);
        uq1.A(bj5Var, 4.0f, 5.0f, 2.0f, 2.0f);
        hi0.B(bj5Var, 2.0f, 14.0f, 20.0f, -4.0f);
        j33.s(bj5Var, 2.0f, 10.0f, 4.0f);
        hi0.B(bj5Var, 4.0f, 11.0f, 2.0f, 2.0f);
        j33.s(bj5Var, 4.0f, 13.0f, -2.0f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final long d(long j, long j2) {
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    public static final long e(long j) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j >> 32)));
        return (((long) Math.round(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32);
    }
}
