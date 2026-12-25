package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i0a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final View a(ku4 ku4Var) {
        zt7 zt7Var = x99.h(ku4Var.U).i0;
        View interopView = zt7Var != null ? zt7Var.getInteropView() : null;
        if (interopView != null) {
            return interopView;
        }
        ev2.r("Could not fetch interop view");
        return null;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Schedule", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(11.99f, 2.0f);
        bj5VarI.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.47f, 10.0f, 9.99f, 10.0f);
        bj5VarI.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        bj5VarI.l(17.52f, 2.0f, 11.99f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 20.0f);
        bj5VarI.e(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        bj5VarI.m(3.58f, -8.0f, 8.0f, -8.0f);
        bj5VarI.m(8.0f, 3.58f, 8.0f, 8.0f);
        bj5VarI.m(-3.58f, 8.0f, -8.0f, 8.0f);
        hi0.y(bj5VarI, 12.5f, 7.0f, 11.0f, 7.0f);
        bj5VarI.o(6.0f);
        bj5VarI.i(5.25f, 3.15f);
        j33.t(bj5VarI, 0.75f, -1.23f, -4.5f, -2.67f);
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
