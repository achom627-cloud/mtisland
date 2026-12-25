package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w2a {
    public static final void a(fo6 fo6Var, q05 q05Var, ra3 ra3Var, int i) {
        ra3Var.c0(-1722797033);
        int i2 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                fo6Var = (fo6) fz8.c(m26.a(fo6.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
            }
            ra3Var.q();
            oy4 oy4VarC = a5a.c(fo6Var.d, ra3Var);
            oy4 oy4VarC2 = a5a.c(fo6Var.e, ra3Var);
            boolean zH = ra3Var.h(fo6Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new co6(fo6Var, i3);
                ra3Var.k0(objO);
            }
            xq7.c((x83) objO, ra3Var, 0);
            g69.b(i29.c(867670735, new e01(fo6Var, q05Var, oy4VarC2, oy4VarC), ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ow4(i, fo6Var, q05Var, 28);
        }
    }

    public static final hm b(hm hmVar) {
        hm hmVarC = hmVar.c();
        int iB = hmVarC.b();
        for (int i = 0; i < iB; i++) {
            hmVarC.e(i, hmVar.a(i));
        }
        return hmVarC;
    }

    public static final lu4 c(lu4 lu4Var, x83 x83Var, ra3 ra3Var) {
        lu4Var.getClass();
        x83Var.getClass();
        dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = hi0.e(ra3Var);
        }
        nx4 nx4Var = (nx4) objO;
        boolean zH = ra3Var.h(dt7Var);
        Object objO2 = ra3Var.O();
        if (zH || objO2 == lo8Var) {
            objO2 = new jn2(nx4Var, dt7Var, (rp1) null, 26);
            ra3Var.k0(objO2);
        }
        f79.c((n93) objO2, ra3Var, nx4Var);
        return u58.a(lu4Var, nx4Var, (ru3) ra3Var.j(nu3.a), false, null, x83Var, 28);
    }
}
