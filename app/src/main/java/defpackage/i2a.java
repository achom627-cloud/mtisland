package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i2a {
    public static kt3 a;
    public static kt3 b;

    public static final void a(vv4 vv4Var, am0 am0Var, x80 x80Var, float f, io6 io6Var, ga7 ga7Var, mj2 mj2Var) {
        ArrayList arrayList = vv4Var.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            uh5 uh5Var = (uh5) arrayList.get(i);
            uh5Var.a.f(am0Var, x80Var, f, io6Var, ga7Var, mj2Var);
            am0Var.g(0.0f, uh5Var.a.f);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.GridView", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(3.0f, 3.0f);
        bj5Var.o(8.0f);
        bj5Var.g(8.0f);
        bj5Var.n(3.0f);
        bj5Var.f(3.0f);
        bj5Var.c();
        bj5Var.j(9.0f, 9.0f);
        bj5Var.f(5.0f);
        bj5Var.n(5.0f);
        bj5Var.g(4.0f);
        bj5Var.n(9.0f);
        bj5Var.c();
        bj5Var.j(3.0f, 13.0f);
        bj5Var.o(8.0f);
        bj5Var.g(8.0f);
        bj5Var.o(-8.0f);
        bj5Var.f(3.0f);
        bj5Var.c();
        bj5Var.j(9.0f, 19.0f);
        bj5Var.f(5.0f);
        bj5Var.o(-4.0f);
        bj5Var.g(4.0f);
        bj5Var.n(19.0f);
        bj5Var.c();
        bj5Var.j(13.0f, 3.0f);
        bj5Var.o(8.0f);
        bj5Var.g(8.0f);
        bj5Var.n(3.0f);
        bj5Var.f(13.0f);
        bj5Var.c();
        bj5Var.j(19.0f, 9.0f);
        bj5Var.g(-4.0f);
        bj5Var.n(5.0f);
        bj5Var.g(4.0f);
        bj5Var.n(9.0f);
        bj5Var.c();
        bj5Var.j(13.0f, 13.0f);
        bj5Var.o(8.0f);
        bj5Var.g(8.0f);
        bj5Var.o(-8.0f);
        bj5Var.f(13.0f);
        bj5Var.c();
        bj5Var.j(19.0f, 19.0f);
        bj5Var.g(-4.0f);
        bj5Var.o(-4.0f);
        bj5Var.g(4.0f);
        bj5Var.n(19.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.SettingsEthernet", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(7.71f, 6.71f, 7.71f, 6.71f);
        bj5VarK.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarK.i(-4.59f, 4.59f);
        bj5VarK.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarK.i(4.59f, 4.59f);
        bj5VarK.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarK.i(0.0f, 0.0f);
        bj5VarK.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarK.h(3.83f, 12.0f);
        bj5VarK.i(3.88f, -3.88f);
        bj5VarK.d(8.09f, 7.73f, 8.09f, 7.09f, 7.71f, 6.71f);
        hi0.y(bj5VarK, 16.29f, 6.71f, 16.29f, 6.71f);
        bj5VarK.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarK.h(20.17f, 12.0f);
        bj5VarK.i(-3.88f, 3.88f);
        bj5VarK.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarK.i(0.0f, 0.0f);
        bj5VarK.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarK.i(4.59f, -4.59f);
        bj5VarK.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarK.i(-4.59f, -4.59f);
        bj5VarK.d(17.32f, 6.32f, 16.68f, 6.32f, 16.29f, 6.71f);
        hi0.y(bj5VarK, 8.0f, 13.0f, 8.0f, 13.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.o(0.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.g(0.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(0.0f);
        bj5VarK.d(7.0f, 12.55f, 7.45f, 13.0f, 8.0f, 13.0f);
        hi0.y(bj5VarK, 12.0f, 13.0f, 12.0f, 13.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.o(0.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.g(0.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(0.0f);
        bj5VarK.d(11.0f, 12.55f, 11.45f, 13.0f, 12.0f, 13.0f);
        hi0.y(bj5VarK, 16.0f, 11.0f, 16.0f, 11.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(0.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(0.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.o(0.0f);
        bj5VarK.d(17.0f, 11.45f, 16.55f, 11.0f, 16.0f, 11.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
