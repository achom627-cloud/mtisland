package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q6a {
    public static kt3 a;

    public static final void a(p27 p27Var, p27 p27Var2) {
        p27Var.getClass();
        p27Var2.getClass();
        for (Map.Entry entry : p27Var2.a()) {
            p27Var.d((String) entry.getKey(), (List) entry.getValue());
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Bluetooth", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(17.71f, 7.71f);
        bj5Var.h(12.0f, 2.0f);
        bj5Var.g(-1.0f);
        bj5Var.o(7.59f);
        bj5Var.h(6.41f, 5.0f);
        bj5Var.h(5.0f, 6.41f);
        bj5Var.h(10.59f, 12.0f);
        bj5Var.h(5.0f, 17.59f);
        bj5Var.h(6.41f, 19.0f);
        bj5Var.h(11.0f, 14.41f);
        bj5Var.h(11.0f, 22.0f);
        bj5Var.g(1.0f);
        bj5Var.i(5.71f, -5.71f);
        j33.t(bj5Var, -4.3f, -4.29f, 4.3f, -4.29f);
        bj5Var.j(13.0f, 5.83f);
        bj5Var.i(1.88f, 1.88f);
        hi0.A(bj5Var, 13.0f, 9.59f, 13.0f, 5.83f);
        bj5Var.j(14.88f, 16.29f);
        bj5Var.h(13.0f, 18.17f);
        bj5Var.o(-3.76f);
        bj5Var.i(1.88f, 1.88f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final void c(j94 j94Var, boolean z, lu4 lu4Var, ij1 ij1Var) {
        j94Var.getClass();
        lu4Var.getClass();
        j94.g(j94Var, null, new ij1(-1007164198, true, new kr0(z, lu4Var, ij1Var, 4)), 3);
    }
}
