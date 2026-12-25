package defpackage;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o3a {
    public static kt3 a;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(19.0f, 11.0f);
        bj5Var.f(7.83f);
        bj5Var.i(4.88f, -4.88f);
        bj5Var.e(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.42f);
        bj5Var.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5Var.i(-6.59f, 6.59f);
        bj5Var.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5Var.i(6.59f, 6.59f);
        bj5Var.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5Var.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5Var.h(7.83f, 13.0f);
        bj5Var.f(19.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Shield", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(12.0f, 2.0f);
        bj5Var.h(4.0f, 5.0f);
        bj5Var.o(6.09f);
        bj5Var.e(0.0f, 5.05f, 3.41f, 9.76f, 8.0f, 10.91f);
        bj5Var.e(4.59f, -1.15f, 8.0f, -5.86f, 8.0f, -10.91f);
        bj5Var.n(5.0f);
        bj5Var.h(12.0f, 2.0f);
        bj5Var.c();
        bj5Var.j(18.0f, 11.09f);
        bj5Var.e(0.0f, 4.0f, -2.55f, 7.7f, -6.0f, 8.83f);
        bj5Var.e(-3.45f, -1.13f, -6.0f, -4.82f, -6.0f, -8.83f);
        bj5Var.o(-4.7f);
        bj5Var.i(6.0f, -2.25f);
        bj5Var.i(6.0f, 2.25f);
        bj5Var.n(11.09f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final gu7 c(gu7 gu7Var, ra3 ra3Var) {
        Context baseContext = (Context) ra3Var.j(id.b);
        boolean zF = ra3Var.f(baseContext) | ra3Var.f(gu7Var);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            baseContext.getClass();
            gu7Var.getClass();
            while (baseContext instanceof ContextWrapper) {
                if (baseContext instanceof ui1) {
                    su1 su1Var = (su1) ((bk3) at9.c((ui1) baseContext, bk3.class));
                    objO = new dk3(su1Var.a(), gu7Var, new ic1(su1Var.a, su1Var.b));
                    ra3Var.k0(objO);
                } else {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    baseContext.getClass();
                }
            }
            e83.z(baseContext, "Expected an activity context for creating a HiltViewModelFactory but instead found: ");
            return null;
        }
        return (gu7) objO;
    }
}
