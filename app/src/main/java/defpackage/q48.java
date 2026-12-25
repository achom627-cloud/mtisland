package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q48 {
    public static kt3 a;

    public static final void a(c71 c71Var, q05 q05Var, ra3 ra3Var, int i) {
        ra3Var.c0(216135999);
        int i2 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                c71Var = (c71) fz8.c(m26.a(c71.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
            } else {
                ra3Var.U();
            }
            int i4 = i2 & (-15);
            ra3Var.q();
            Context context = (Context) ra3Var.j(id.b);
            oy4 oy4VarC = a5a.c(c71Var.i, ra3Var);
            oy4 oy4VarC2 = a5a.c(c71Var.j, ra3Var);
            oy4 oy4VarC3 = a5a.c(c71Var.k, ra3Var);
            b4 b4Var = new b4(i3);
            boolean zH = ra3Var.h(c71Var) | ra3Var.h(context);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new n(29, c71Var, context);
                ra3Var.k0(objO);
            }
            cl4 cl4VarQ = pz9.q(b4Var, (z83) objO, ra3Var, 0);
            b4 b4Var2 = new b4(3);
            boolean zH2 = ra3Var.h(cl4VarQ) | ra3Var.h(context);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == lo8Var) {
                objO2 = new s61(0, cl4VarQ, context);
                ra3Var.k0(objO2);
            }
            cl4 cl4VarQ2 = pz9.q(b4Var2, (z83) objO2, ra3Var, 0);
            xl4.b(c71Var.e, q05Var, ra3Var, i4 & 112);
            c71 c71Var2 = c71Var;
            y6a.a(i29.c(723338741, new g7(cl4VarQ2, oy4VarC3, c71Var2, oy4VarC2, oy4VarC, q05Var, 5), ra3Var), ra3Var, 6);
            c71Var = c71Var2;
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new t61(c71Var, q05Var, i);
        }
    }

    public static final void b(ji4 ji4Var, x83 x83Var, lu4 lu4Var, ui4 ui4Var, ra3 ra3Var, int i) {
        x83Var.getClass();
        ra3Var.c0(382909894);
        ra3Var.b0(185152185);
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = new ti4();
            ra3Var.k0(objO);
        }
        ti4 ti4Var = (ti4) objO;
        ra3Var.p(false);
        ra3Var.b0(185152232);
        Object objO2 = ra3Var.O();
        if (objO2 == lo8Var) {
            objO2 = new Matrix();
            ra3Var.k0(objO2);
        }
        Matrix matrix = (Matrix) objO2;
        ra3Var.p(false);
        ra3Var.b0(185152312);
        boolean zF = ra3Var.f(ji4Var);
        Object objO3 = ra3Var.O();
        if (zF || objO3 == lo8Var) {
            objO3 = a5a.k(null);
            ra3Var.k0(objO3);
        }
        oy4 oy4Var = (oy4) objO3;
        ra3Var.p(false);
        ra3Var.b0(185152364);
        if (ji4Var == null || ji4Var.b() == 0.0f) {
            o70.a(lu4Var, ra3Var, (i >> 6) & 14);
            ra3Var.p(false);
            m16 m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new ai4(ji4Var, x83Var, lu4Var, ui4Var, i, 0);
                return;
            }
            return;
        }
        ra3Var.p(false);
        Rect rect = ji4Var.k;
        Context context = (Context) ra3Var.j(id.b);
        int iWidth = rect.width();
        int iHeight = rect.height();
        lu4Var.getClass();
        naa.a(lu4Var.c(new ci4(iWidth, iHeight)), new bi4(rect, matrix, ti4Var, ji4Var, ui4Var, context, x83Var, oy4Var), ra3Var, 0);
        m16 m16VarT2 = ra3Var.t();
        if (m16VarT2 != null) {
            m16VarT2.d = new ai4(ji4Var, x83Var, lu4Var, ui4Var, i, 1);
        }
    }

    public static final lu4 c(lu4 lu4Var, x83 x83Var) {
        lu4Var.getClass();
        x83Var.getClass();
        return lu4Var.c(new oc1(x83Var));
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.TrendingDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(16.0f, 18.0f, 2.29f, -2.29f);
        bj5VarW.i(-4.88f, -4.88f);
        bj5VarW.i(-4.0f, 4.0f);
        bj5VarW.h(2.0f, 7.41f);
        bj5VarW.h(3.41f, 6.0f);
        bj5VarW.i(6.0f, 6.0f);
        bj5VarW.i(4.0f, -4.0f);
        bj5VarW.i(6.3f, 6.29f);
        bj5VarW.h(22.0f, 12.0f);
        bj5VarW.o(6.0f);
        bj5VarW.g(-6.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
