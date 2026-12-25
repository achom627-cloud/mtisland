package defpackage;

import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d1a {
    public static final /* synthetic */ int U = 0;

    public static final void d(w7 w7Var, q05 q05Var, ra3 ra3Var, int i) {
        ra3Var.c0(-1591228206);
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
                w7Var = (w7) fz8.c(m26.a(w7.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
            }
            int i4 = i2 & (-15);
            w7 w7Var2 = w7Var;
            ra3Var.q();
            Context context = (Context) ra3Var.j(id.b);
            oy4 oy4VarC = a5a.c(w7Var2.l, ra3Var);
            oy4 oy4VarC2 = a5a.c(w7Var2.o, ra3Var);
            oy4 oy4VarC3 = a5a.c(w7Var2.p, ra3Var);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            sd6 sd6Var = (sd6) ra3Var.j(xq7.d);
            boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            boolean zH = ra3Var.h(w7Var2) | ra3Var.g(zBooleanValue);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zH || objO == obj) {
                objO = new v7(w7Var2, zBooleanValue, null, i3);
                ra3Var.k0(objO);
            }
            f79.c((n93) objO, ra3Var, mm7.a);
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = Boolean.valueOf(aa9.d(context));
                ra3Var.k0(objO2);
            }
            boolean zBooleanValue2 = ((Boolean) objO2).booleanValue();
            xl4.b(w7Var2.r, q05Var, ra3Var, i4 & 112);
            if (((n31) oy4VarC2.getValue()).e) {
                ra3Var.a0(-161923132);
                boolean zH2 = ra3Var.h(w7Var2);
                Object objO3 = ra3Var.O();
                if (zH2 || objO3 == obj) {
                    objO3 = new k7(w7Var2, i3);
                    ra3Var.k0(objO3);
                }
                x83 x83Var = (x83) objO3;
                boolean zH3 = ra3Var.h(w7Var2);
                Object objO4 = ra3Var.O();
                if (zH3 || objO4 == obj) {
                    objO4 = new k7(w7Var2, 5);
                    ra3Var.k0(objO4);
                }
                n04 n04VarC = lb9.c(x83Var, (x83) objO4);
                boolean zH4 = ra3Var.h(w7Var2);
                Object objO5 = ra3Var.O();
                if (zH4 || objO5 == obj) {
                    objO5 = new k7(w7Var2, 8);
                    ra3Var.k0(objO5);
                }
                s6a.b(n04VarC, (x83) objO5, ra3Var, 0);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-724447984);
                ra3Var.p(false);
            }
            boolean zF = ra3Var.f(oy4VarC3) | ra3Var.h(context) | ra3Var.h(w7Var2);
            Object objO6 = ra3Var.O();
            if (zF || objO6 == obj) {
                objO6 = new s7(oy4VarC3, context, zBooleanValue2, w7Var2);
                ra3Var.k0(objO6);
            }
            xq7.c((x83) objO6, ra3Var, 0);
            g69.a(i29.c(960089588, new g7(oy4VarC2, oy4VarC3, w7Var2, sd6Var, oy4VarC, pg1Var), ra3Var), ra3Var, 6);
            w7Var = w7Var2;
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new t7(w7Var, q05Var, i, i3);
        }
    }

    public abstract View e(int i);

    public abstract boolean f();
}
