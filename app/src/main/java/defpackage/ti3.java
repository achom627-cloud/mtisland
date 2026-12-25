package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ti3 {
    public static final List a = qz8.l(pi3.OFF, pi3.LIGHT, pi3.MEDIUM, pi3.STRONG);

    public static final void a(vi3 vi3Var, q05 q05Var, ra3 ra3Var, int i) {
        vi3 vi3Var2;
        ra3Var.c0(2073868262);
        int i2 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                vi3Var2 = (vi3) fz8.c(m26.a(vi3.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
                vi3Var2 = vi3Var;
            }
            ra3Var.q();
            oy4 oy4VarC = a5a.c(vi3Var2.c, ra3Var);
            oy4 oy4VarC2 = a5a.c(vi3Var2.d, ra3Var);
            oy4 oy4VarC3 = a5a.c(vi3Var2.e, ra3Var);
            oy4 oy4VarC4 = a5a.c(vi3Var2.f, ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                objO = new dt7(applicationContext, false);
                ra3Var.k0(objO);
            }
            dt7 dt7Var = (dt7) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(0);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var = (oy4) objO2;
            Integer numValueOf = Integer.valueOf(((Number) oy4Var.getValue()).intValue());
            boolean zH = ra3Var.h(dt7Var);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == lo8Var) {
                objO3 = new jn2(dt7Var, oy4Var, (rp1) null, 27);
                ra3Var.k0(objO3);
            }
            f79.c((n93) objO3, ra3Var, numValueOf);
            g69.b(i29.c(-1804736866, new jn6(q05Var, oy4VarC, vi3Var2, oy4VarC2, oy4VarC3, oy4VarC4, oy4Var), ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            vi3Var2 = vi3Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, vi3Var2, q05Var, 17);
        }
    }
}
