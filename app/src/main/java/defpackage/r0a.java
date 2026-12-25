package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0a {
    public static kt3 a;
    public static final /* synthetic */ int b = 0;

    public static final void a(q6 q6Var, q05 q05Var, ra3 ra3Var, int i) {
        q6 q6Var2;
        int i2;
        ra3Var.c0(-720829660);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    q6Var2 = (q6) fz8.c(m26.a(q6.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i3 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                q6Var2 = q6Var;
            }
            ra3Var.q();
            r67 r67Var = r67.V;
            cs9.d(qz8.l(new tl2(new p67(null, null, null, r67Var, null, null, 72, 439), i29.c(-1838631576, new o6(q6Var2, 0), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 73, 439), i29.c(-1669379991, new o6(q6Var2, 1), ra3Var)), new tl2(new p67(null, null, null, r67Var, null, null, 74, 311), i29.c(-1500128406, new o6(q6Var2, 2), ra3Var))), q6Var2, q05Var, ra3Var, 72 | ((i2 << 3) & 896));
        } else {
            ra3Var.U();
            q6Var2 = q6Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ud0(i, q6Var2, q05Var, 10);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.FolderShared", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 6.0f);
        bj5Var.g(-8.0f);
        bj5Var.i(-2.0f, -2.0f);
        bj5Var.h(4.0f, 4.0f);
        bj5Var.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5Var.h(2.0f, 18.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(16.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(22.0f, 8.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5Var, 20.0f, 18.0f, 4.0f, 18.0f);
        bj5Var.h(4.0f, 6.0f);
        bj5Var.g(5.17f);
        bj5Var.i(2.0f, 2.0f);
        j33.s(bj5Var, 20.0f, 8.0f, 10.0f);
        bj5Var.j(15.0f, 13.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.m(-0.9f, -2.0f, -2.0f, -2.0f);
        bj5Var.m(-2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.m(0.9f, 2.0f, 2.0f, 2.0f);
        uq1.t(bj5Var, 11.0f, 17.0f, 8.0f, -1.0f);
        bj5Var.e(0.0f, -1.33f, -2.67f, -2.0f, -4.0f, -2.0f);
        bj5Var.m(-4.0f, 0.67f, -4.0f, 2.0f);
        bj5Var.o(1.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
