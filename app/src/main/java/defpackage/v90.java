package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v90 {
    public static final rp1[] a = new rp1[0];
    public static kt3 b;

    public static k21 a() {
        return (k21) k21.h1.getValue();
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Timer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(10.0f, 3.0f));
        arrayList.add(new rj5(4.0f));
        arrayList.add(new qj5(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f));
        arrayList.add(new qj5(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f));
        arrayList.add(new rj5(-4.0f));
        arrayList.add(new ij5(9.45f, 1.0f, 9.0f, 1.45f, 9.0f, 2.0f));
        arrayList.add(new ij5(9.0f, 2.55f, 9.45f, 3.0f, 10.0f, 3.0f));
        arrayList.add(hj5.c);
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarW = j33.w(19.03f, 7.39f, 0.75f, -0.75f);
        bj5VarW.e(0.38f, -0.38f, 0.39f, -1.01f, 0.0f, -1.4f);
        bj5VarW.e(0.0f, 0.0f, -0.01f, -0.01f, -0.01f, -0.01f);
        bj5VarW.e(-0.39f, -0.39f, -1.01f, -0.38f, -1.4f, 0.0f);
        bj5VarW.i(-0.75f, 0.75f);
        bj5VarW.d(16.07f, 4.74f, 14.12f, 4.0f, 12.0f, 4.0f);
        bj5VarW.e(-4.8f, 0.0f, -8.88f, 3.96f, -9.0f, 8.76f);
        bj5VarW.d(2.87f, 17.84f, 6.94f, 22.0f, 12.0f, 22.0f);
        bj5VarW.e(4.98f, 0.0f, 9.0f, -4.03f, 9.0f, -9.0f);
        bj5VarW.d(21.0f, 10.88f, 20.26f, 8.93f, 19.03f, 7.39f);
        bj5VarW.c();
        bj5VarW.j(13.0f, 13.0f);
        bj5VarW.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarW.m(-1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarW.n(9.0f);
        bj5VarW.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarW.m(1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarW.n(13.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final long c(long j) {
        if (j < 0) {
            wd1 wd1Var = rk2.V;
            return rk2.X;
        }
        wd1 wd1Var2 = rk2.V;
        return rk2.W;
    }

    public static final long d(long j, long j2) {
        long j3 = j - j2;
        long j4 = (j3 ^ j) & (~(j3 ^ j2));
        wk2 wk2Var = wk2.NANOSECONDS;
        if (j4 >= 0) {
            return ag9.k(j3, wk2Var);
        }
        wk2 wk2Var2 = wk2.MILLISECONDS;
        if (wk2Var.compareTo(wk2Var2) >= 0) {
            return rk2.h(c(j3));
        }
        long j5 = (j / 1000000) - (j2 / 1000000);
        long j6 = (j % 1000000) - (j2 % 1000000);
        wd1 wd1Var = rk2.V;
        return rk2.f(ag9.k(j5, wk2Var2), ag9.k(j6, wk2Var));
    }
}
