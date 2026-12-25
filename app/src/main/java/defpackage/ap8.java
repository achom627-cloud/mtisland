package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ap8 {
    public static final ij1 a = new ij1(-1089561856, false, new sj1(27));
    public static final ij1 b = new ij1(1276709826, false, new sj1(28));
    public static kt3 c;
    public static kt3 d;

    public static final void a(int i, k21 k21Var, x83 x83Var, ra3 ra3Var, boolean z) {
        x83Var.getClass();
        k21Var.getClass();
        ra3Var.c0(-1760191873);
        int i2 = (ra3Var.g(z) ? 32 : 16) | i | (ra3Var.h(x83Var) ? 256 : 128) | (ra3Var.h(k21Var) ? 2048 : 1024);
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            String strC = p6a.c(R.string.test_timer_button_1, ra3Var);
            String strC2 = p6a.c(R.string.test_timer_button_2, ra3Var);
            lu4 lu4VarP = nt6.p(iu4.b, 3);
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new ta1(3);
                ra3Var.k0(objO);
            }
            e49.b(pk6.a(lu4VarP, (z83) objO), z, x83Var, false, false, false, i29.c(110538905, new g71(strC, strC2, z, k21Var), ra3Var), ra3Var, (i2 & 112) | 1572864 | (i2 & 896), 56);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new h6(z, x83Var, k21Var, i, 3);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.MobileOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(17.0f, 5.0f);
        bj5Var.o(8.61f);
        bj5Var.i(2.0f, 2.0f);
        bj5Var.n(3.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.f(7.0f);
        bj5Var.e(-0.71f, 0.0f, -1.33f, 0.37f, -1.68f, 0.93f);
        bj5Var.h(8.39f, 5.0f);
        bj5Var.f(17.0f);
        bj5Var.c();
        bj5Var.j(1.49f, 3.76f);
        bj5Var.h(5.0f, 7.27f);
        bj5Var.n(21.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(10.0f);
        bj5Var.e(1.02f, 0.0f, 1.85f, -0.77f, 1.98f, -1.75f);
        bj5Var.i(1.72f, 1.72f);
        bj5Var.i(1.41f, -1.41f);
        hi0.A(bj5Var, 2.9f, 2.35f, 1.49f, 3.76f);
        bj5Var.j(7.0f, 9.27f);
        bj5Var.h(16.73f, 19.0f);
        bj5Var.f(7.0f);
        bj5Var.n(9.27f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.VideoLibrary", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(3.0f, 6.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(13.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(13.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.h(5.0f, 20.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.h(4.0f, 7.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        hi0.y(bj5VarI, 20.0f, 2.0f, 8.0f, 2.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.o(12.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(12.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.h(22.0f, 4.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        kq5.u(bj5VarI, 12.0f, 14.5f, -9.0f);
        bj5VarI.i(5.47f, 4.1f);
        bj5VarI.e(0.27f, 0.2f, 0.27f, 0.6f, 0.0f, 0.8f);
        bj5VarI.h(12.0f, 14.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }
}
