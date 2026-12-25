package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xf9 {
    public static final StackTraceElement[] a = new StackTraceElement[0];
    public static kt3 b;

    public static final long a(float f, long j) {
        return f13.a(e(j) / f, f(j) / f);
    }

    public static final float b(long j, long j2) {
        return (f(j2) * f(j)) + (e(j2) * e(j));
    }

    public static final float c(long j) {
        return (float) Math.sqrt((f(j) * f(j)) + (e(j) * e(j)));
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.DriveFileRenameOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(15.0f, 16.0f));
        arrayList.add(new sj5(-4.0f, 4.0f));
        arrayList.add(new sj5(10.0f, 0.0f));
        arrayList.add(new sj5(0.0f, -4.0f));
        arrayList.add(hj5.c);
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(12.06f, 7.19f);
        bj5Var.h(3.0f, 16.25f);
        bj5Var.n(20.0f);
        bj5Var.g(3.75f);
        j33.x(bj5Var, 9.06f, -9.06f, 12.06f, 7.19f);
        bj5Var.j(5.92f, 18.0f);
        bj5Var.f(5.0f);
        bj5Var.o(-0.92f);
        bj5Var.i(7.06f, -7.06f);
        j33.x(bj5Var, 0.92f, 0.92f, 5.92f, 18.0f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        bj5 bj5VarI = j33.i(18.71f, 8.04f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.i(-2.34f, -2.34f);
        bj5VarI.d(16.17f, 4.09f, 15.92f, 4.0f, 15.66f, 4.0f);
        bj5VarI.e(-0.25f, 0.0f, -0.51f, 0.1f, -0.7f, 0.29f);
        bj5VarI.i(-1.83f, 1.83f);
        j33.x(bj5VarI, 3.75f, 3.75f, 18.71f, 8.04f);
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var3);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final float e(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float f(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static final long g(long j, long j2) {
        return f13.a(e(j) - e(j2), f(j) - f(j2));
    }

    public static final long h(long j, long j2) {
        return f13.a(e(j2) + e(j), f(j2) + f(j));
    }

    public static final long i(float f, long j) {
        return f13.a(e(j) * f, f(j) * f);
    }
}
