package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class saa {
    public static kt3 a;

    public static void a() {
        bj9.f("Not in application's main thread", c());
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Outlined.List", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(3.0f, 13.0f);
        bj5Var.g(2.0f);
        bj5Var.o(-2.0f);
        j33.s(bj5Var, 3.0f, 11.0f, 2.0f);
        hi0.B(bj5Var, 3.0f, 17.0f, 2.0f, -2.0f);
        j33.s(bj5Var, 3.0f, 15.0f, 2.0f);
        bj5Var.j(3.0f, 9.0f);
        bj5Var.g(2.0f);
        bj5Var.h(5.0f, 7.0f);
        j33.s(bj5Var, 3.0f, 7.0f, 2.0f);
        hi0.B(bj5Var, 7.0f, 13.0f, 14.0f, -2.0f);
        j33.s(bj5Var, 7.0f, 11.0f, 2.0f);
        hi0.B(bj5Var, 7.0f, 17.0f, 14.0f, -2.0f);
        j33.s(bj5Var, 7.0f, 15.0f, 2.0f);
        bj5Var.j(7.0f, 7.0f);
        bj5Var.o(2.0f);
        bj5Var.g(14.0f);
        hi0.A(bj5Var, 21.0f, 7.0f, 7.0f, 7.0f);
        hi0.B(bj5Var, 3.0f, 13.0f, 2.0f, -2.0f);
        j33.s(bj5Var, 3.0f, 11.0f, 2.0f);
        hi0.B(bj5Var, 3.0f, 17.0f, 2.0f, -2.0f);
        j33.s(bj5Var, 3.0f, 15.0f, 2.0f);
        bj5Var.j(3.0f, 9.0f);
        bj5Var.g(2.0f);
        bj5Var.h(5.0f, 7.0f);
        j33.s(bj5Var, 3.0f, 7.0f, 2.0f);
        hi0.B(bj5Var, 7.0f, 13.0f, 14.0f, -2.0f);
        j33.s(bj5Var, 7.0f, 11.0f, 2.0f);
        hi0.B(bj5Var, 7.0f, 17.0f, 14.0f, -2.0f);
        j33.s(bj5Var, 7.0f, 15.0f, 2.0f);
        bj5Var.j(7.0f, 7.0f);
        bj5Var.o(2.0f);
        bj5Var.g(14.0f);
        hi0.A(bj5Var, 21.0f, 7.0f, 7.0f, 7.0f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static final hp0 d(dp0 dp0Var, ra3 ra3Var) {
        dp0Var.getClass();
        boolean zD = j89.d(ra3Var);
        pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
        long j = ((hn4) ra3Var.j(jn4.a)).a.A;
        boolean zF = ra3Var.f(dp0Var) | ra3Var.g(zD) | ra3Var.f(pg1Var) | ra3Var.e(j);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = f(zD ? dp0Var.b : dp0Var.a, pg1Var, j, zD);
            ra3Var.k0(objO);
        }
        return (hp0) objO;
    }

    public static void e(Runnable runnable) {
        if (c()) {
            runnable.run();
        } else {
            bj9.f("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(runnable));
        }
    }

    public static final hp0 f(gp0 gp0Var, pg1 pg1Var, long j, boolean z) {
        gp0Var.getClass();
        pg1Var.getClass();
        long jG = pg1Var.g(gp0Var.c, gp0Var.a, gp0Var.b);
        boolean z2 = gp0Var.g;
        long j2 = gp0Var.f;
        float f = gp0Var.h;
        long jG2 = pg1Var.g(f, j2, z2);
        long jG3 = pg1Var.g(gp0Var.l, gp0Var.j, gp0Var.k);
        long jB = ef1.b(1.0f, pg1Var.g(f, j2, z2));
        return new hp0(jG, jG2, ef1.b(z ? 0.27f : 0.45f, hw4.i(jB) > 0.2f ? hw4.h(ef1.e, jB, 0.22f) : ef1.e), jG3, ef1.b(0.8f, j), gp0Var.m, gp0Var.e, gp0Var.d, gp0Var.n, gp0Var.i, gp0Var.o, gp0Var.q, gp0Var.p, false);
    }
}
