package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fz9 {
    public static kt3 a;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.AccountCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 6.0f);
        bj5VarI.e(1.93f, 0.0f, 3.5f, 1.57f, 3.5f, 3.5f);
        bj5VarI.l(13.93f, 13.0f, 12.0f, 13.0f);
        bj5VarI.m(-3.5f, -1.57f, -3.5f, -3.5f);
        bj5VarI.l(10.07f, 6.0f, 12.0f, 6.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 20.0f);
        bj5VarI.e(-2.03f, 0.0f, -4.43f, -0.82f, -6.14f, -2.88f);
        bj5VarI.d(7.55f, 15.8f, 9.68f, 15.0f, 12.0f, 15.0f);
        bj5VarI.m(4.45f, 0.8f, 6.14f, 2.12f);
        bj5VarI.d(16.43f, 19.18f, 14.03f, 20.0f, 12.0f, 20.0f);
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
        jt3 jt3Var = new jt3("Outlined.FlashlightOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(18.0f, 2.0f);
        bj5Var.f(6.0f);
        bj5Var.o(6.0f);
        bj5Var.i(2.0f, 3.0f);
        bj5Var.o(11.0f);
        bj5Var.g(8.0f);
        bj5Var.n(11.0f);
        bj5Var.i(2.0f, -3.0f);
        bj5Var.n(2.0f);
        bj5Var.c();
        bj5Var.j(16.0f, 4.0f);
        bj5Var.o(1.0f);
        bj5Var.f(8.0f);
        bj5Var.n(4.0f);
        bj5Var.f(16.0f);
        bj5Var.c();
        bj5Var.j(14.0f, 10.4f);
        bj5Var.n(20.0f);
        bj5Var.g(-4.0f);
        bj5Var.o(-9.61f);
        bj5Var.i(-2.0f, -3.0f);
        bj5Var.n(7.0f);
        bj5Var.g(8.0f);
        bj5Var.o(0.39f);
        bj5Var.h(14.0f, 10.4f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(12.0f, 14.0f));
        arrayList.add(new tj5(-1.5f, 0.0f));
        arrayList.add(new pj5(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList.add(new pj5(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final int c(l96 l96Var) {
        l96Var.getClass();
        s96 s96VarR0 = l96Var.r0("SELECT changes()");
        try {
            s96VarR0.m0();
            int i = (int) s96VarR0.getLong(0);
            q4a.c(s96VarR0, null);
            return i;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                q4a.c(s96VarR0, th);
                throw th2;
            }
        }
    }
}
