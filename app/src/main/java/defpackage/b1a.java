package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b1a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final void a(wg6 wg6Var, q05 q05Var, ra3 ra3Var, int i) {
        wg6 wg6Var2;
        ra3Var.c0(-1826343296);
        int i2 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                wg6Var2 = (wg6) fz8.c(m26.a(wg6.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
                wg6Var2 = wg6Var;
            }
            ra3Var.q();
            oy4 oy4VarB = a5a.b(wg6Var2.g, kr2.U, null, ra3Var, 112, 2);
            oy4 oy4VarC = a5a.c(wg6Var2.f, ra3Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new r43();
                ra3Var.k0(objO);
            }
            r43 r43Var = (r43) objO;
            bx6 bx6Var = (bx6) ra3Var.j(ol1.q);
            boolean z = ((vg6) oy4VarC.getValue()).a;
            boolean zH = ra3Var.h(wg6Var2);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new tg6(wg6Var2, 0);
                ra3Var.k0(objO2);
            }
            j79.a(z, null, (x83) objO2, ra3Var, 0, 2);
            g69.b(i29.c(1233748280, new g7(oy4VarC, wg6Var2, q05Var, bx6Var, r43Var, oy4VarB), ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            wg6Var2 = wg6Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, wg6Var2, q05Var, 24);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.FormatUnderlined", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.79f, 16.95f);
        bj5VarI.e(3.03f, -0.39f, 5.21f, -3.11f, 5.21f, -6.16f);
        bj5VarI.n(4.25f);
        bj5VarI.d(18.0f, 3.56f, 17.44f, 3.0f, 16.75f, 3.0f);
        bj5VarI.m(-1.25f, 0.56f, -1.25f, 1.25f);
        bj5VarI.o(6.65f);
        bj5VarI.e(0.0f, 1.67f, -1.13f, 3.19f, -2.77f, 3.52f);
        bj5VarI.e(-2.25f, 0.47f, -4.23f, -1.25f, -4.23f, -3.42f);
        bj5VarI.n(4.25f);
        bj5VarI.d(8.5f, 3.56f, 7.94f, 3.0f, 7.25f, 3.0f);
        bj5VarI.l(6.0f, 3.56f, 6.0f, 4.25f);
        bj5VarI.n(11.0f);
        bj5VarI.e(0.0f, 3.57f, 3.13f, 6.42f, 6.79f, 5.95f);
        bj5VarI.c();
        bj5VarI.j(5.0f, 20.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(12.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.f(6.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
