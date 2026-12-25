package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bba {
    public static kt3 a;
    public static kt3 b;

    public static final void a(h01 h01Var, q05 q05Var, ra3 ra3Var, int i) {
        q05 q05Var2;
        ra3Var.c0(-1488557000);
        int i2 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                h01Var = (h01) fz8.c(m26.a(h01.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
            }
            h01 h01Var2 = h01Var;
            ra3Var.q();
            q05Var2 = q05Var;
            g69.b(i29.c(1538844800, new e01(q05Var2, a5a.c(h01Var2.d, ra3Var), a5a.c(h01Var2.c, ra3Var), h01Var2, 0), ra3Var), ra3Var, 6);
            h01Var = h01Var2;
        } else {
            q05Var2 = q05Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, h01Var, q05Var2, 4);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.LockOpen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(18.0f, 8.0f);
        bj5Var.g(-1.0f);
        bj5Var.h(17.0f, 6.0f);
        bj5Var.e(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        bj5Var.l(7.0f, 3.24f, 7.0f, 6.0f);
        bj5Var.g(2.0f);
        bj5Var.e(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
        bj5Var.m(3.0f, 1.34f, 3.0f, 3.0f);
        bj5Var.o(2.0f);
        bj5Var.h(6.0f, 8.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(10.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(12.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(20.0f, 10.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5Var, 18.0f, 20.0f, 6.0f, 20.0f);
        uq1.A(bj5Var, 6.0f, 10.0f, 12.0f, 10.0f);
        bj5Var.j(12.0f, 17.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.m(-0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.m(-2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.m(0.9f, 2.0f, 2.0f, 2.0f);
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
        jt3 jt3Var = new jt3("Outlined.ThumbUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(9.0f, 21.0f, 9.0f);
        bj5VarV.e(0.83f, 0.0f, 1.54f, -0.5f, 1.84f, -1.22f);
        bj5VarV.i(3.02f, -7.05f);
        bj5VarV.e(0.09f, -0.23f, 0.14f, -0.47f, 0.14f, -0.73f);
        bj5VarV.o(-2.0f);
        bj5VarV.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarV.g(-6.31f);
        bj5VarV.i(0.95f, -4.57f);
        bj5VarV.i(0.03f, -0.32f);
        bj5VarV.e(0.0f, -0.41f, -0.17f, -0.79f, -0.44f, -1.06f);
        bj5VarV.h(14.17f, 1.0f);
        bj5VarV.h(7.58f, 7.59f);
        bj5VarV.d(7.22f, 7.95f, 7.0f, 8.45f, 7.0f, 9.0f);
        bj5VarV.o(10.0f);
        bj5VarV.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        kq5.C(bj5VarV, 9.0f, 9.0f, 4.34f, -4.34f);
        uq1.B(bj5VarV, 12.0f, 10.0f, 9.0f, 2.0f);
        bj5VarV.i(-3.0f, 7.0f);
        bj5VarV.f(9.0f);
        bj5VarV.n(9.0f);
        bj5VarV.c();
        hi0.B(bj5VarV, 1.0f, 9.0f, 4.0f, 12.0f);
        bj5VarV.f(1.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
