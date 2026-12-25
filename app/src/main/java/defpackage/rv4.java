package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rv4 {
    public static kt3 a;

    public static lu4 a(lu4 lu4Var, xy6 xy6Var, int i) {
        if ((i & 1) != 0) {
            Map map = dv7.a;
            xy6Var = u2a.e(0.0f, 400.0f, new tx3(4294967297L), 1);
        }
        return ln8.f(lu4Var).c(new it6(xy6Var, ro3.V));
    }

    public static final Object c(dr5 dr5Var, String str, sp1 sp1Var) {
        Object objB = dr5Var.b(str, new wa7(6), sp1Var);
        return objB == hr1.U ? objB : mm7.a;
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.LooksOne", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(19.0f, 3.0f, 5.0f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(14.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(14.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(21.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5VarK, 19.0f, 19.0f, 5.0f, 19.0f);
        uq1.A(bj5VarK, 5.0f, 5.0f, 14.0f, 14.0f);
        bj5VarK.j(12.0f, 17.0f);
        uq1.C(bj5VarK, 2.0f, 14.0f, 7.0f, -4.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(2.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public abstract List b(String str, List list);
}
