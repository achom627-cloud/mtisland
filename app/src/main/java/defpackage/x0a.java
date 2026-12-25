package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x0a {
    public static kt3 a;
    public static kt3 b;

    public static final void a(z6 z6Var, q05 q05Var, ra3 ra3Var, int i) {
        z6 z6Var2;
        int i2;
        ra3Var.c0(-1653593427);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    z6Var2 = (z6) fz8.c(m26.a(z6.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i3 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                z6Var2 = z6Var;
            }
            ra3Var.q();
            r67 r67Var = r67.V;
            cs9.d(qz8.l(new tl2(new p67(null, null, null, r67Var, null, null, 72, 439), i29.c(-2094311183, new y6(z6Var2, 0), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 73, 439), i29.c(-146580750, new y6(z6Var2, 1), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 74, 311), i29.c(1801149683, new y6(z6Var2, 2), ra3Var))), z6Var2, q05Var, ra3Var, 72 | ((i2 << 3) & 896));
        } else {
            ra3Var.U();
            z6Var2 = z6Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ud0(i, z6Var2, q05Var, 12);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.FormatBold", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(15.6f, 10.79f);
        bj5VarI.e(0.97f, -0.67f, 1.65f, -1.77f, 1.65f, -2.79f);
        bj5VarI.e(0.0f, -2.26f, -1.75f, -4.0f, -4.0f, -4.0f);
        bj5VarI.h(8.0f, 4.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(12.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(5.78f);
        bj5VarI.e(2.07f, 0.0f, 3.96f, -1.69f, 3.97f, -3.77f);
        bj5VarI.e(0.01f, -1.53f, -0.85f, -2.84f, -2.15f, -3.44f);
        hi0.t(bj5VarI, 10.0f, 6.5f, 3.0f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI.m(-0.67f, 1.5f, -1.5f, 1.5f);
        uq1.y(bj5VarI, -3.0f, -3.0f, 13.5f, 15.5f);
        kq5.B(bj5VarI, 10.0f, 15.5f, -3.0f, 3.5f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI.m(-0.67f, 1.5f, -1.5f, 1.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Security", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(12.0f, 1.0f);
        bj5Var.h(3.0f, 5.0f);
        bj5Var.o(6.0f);
        bj5Var.e(0.0f, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        bj5Var.e(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f);
        bj5Var.h(21.0f, 5.0f);
        bj5Var.i(-9.0f, -4.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 11.99f);
        bj5Var.g(7.0f);
        bj5Var.e(-0.53f, 4.12f, -3.28f, 7.79f, -7.0f, 8.94f);
        bj5Var.h(12.0f, 12.0f);
        bj5Var.h(5.0f, 12.0f);
        bj5Var.h(5.0f, 6.3f);
        bj5Var.i(7.0f, -3.11f);
        bj5Var.o(8.8f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
