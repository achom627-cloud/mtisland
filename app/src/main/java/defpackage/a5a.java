package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a5a {
    public static final void a(boolean z, n93 n93Var, ra3 ra3Var, int i) {
        ra3Var.c0(-1437916225);
        int i2 = (ra3Var.g(z) ? 4 : 2) | i | (ra3Var.h(n93Var) ? 32 : 16);
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ej9.a(z, n93Var, ra3Var, i2 & 126);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new oy(z, n93Var, i, i3);
        }
    }

    public static final oy4 b(t13 t13Var, Object obj, xq1 xq1Var, ra3 ra3Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            xq1Var = gr2.U;
        }
        Object obj2 = xq1Var;
        boolean zH = ra3Var.h(obj2) | ra3Var.h(t13Var);
        Object objO = ra3Var.O();
        if (zH || objO == wk1.a) {
            objO = new zx5(obj2, t13Var, null, 13);
            ra3Var.k0(objO);
        }
        return m(obj, t13Var, obj2, (n93) objO, ra3Var, ((i >> 3) & 14) | (i & 896));
    }

    public static final oy4 c(rz6 rz6Var, ra3 ra3Var) {
        return b(rz6Var, rz6Var.getValue(), gr2.U, ra3Var, 0, 0);
    }

    public static final ty4 d() {
        uu4 uu4Var = qw6.b;
        ty4 ty4Var = (ty4) uu4Var.A();
        if (ty4Var != null) {
            return ty4Var;
        }
        ty4 ty4Var2 = new ty4(new qa3[0]);
        uu4Var.U(ty4Var2);
        return ty4Var2;
    }

    public static final mc2 e(x83 x83Var) {
        uu4 uu4Var = qw6.a;
        return new mc2(x83Var, null);
    }

    public static final mc2 f(x83 x83Var, pw6 pw6Var) {
        uu4 uu4Var = qw6.a;
        return new mc2(x83Var, pw6Var);
    }

    public static boolean g() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Blu")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Blu")) {
                return false;
            }
        }
        return "studio x10".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean h() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Itel")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Itel")) {
                return false;
            }
        }
        return "itel w6004".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean i() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Positivo")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Positivo")) {
                return false;
            }
        }
        return "twist 2 pro".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean j() {
        String str = Build.MANUFACTURER;
        str.getClass();
        if (!str.equalsIgnoreCase("Vivo")) {
            String str2 = Build.BRAND;
            str2.getClass();
            if (!str2.equalsIgnoreCase("Vivo")) {
                return false;
            }
        }
        return "vivo 1805".equalsIgnoreCase(Build.MODEL);
    }

    public static ji5 k(Object obj) {
        return new ji5(obj, z09.b0);
    }

    public static final oy4 l(Object obj, Object obj2, n93 n93Var, ra3 ra3Var, int i) {
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = k(obj);
            ra3Var.k0(objO);
        }
        oy4 oy4Var = (oy4) objO;
        boolean zH = ra3Var.h(n93Var);
        Object objO2 = ra3Var.O();
        if (zH || objO2 == lo8Var) {
            objO2 = new rw6(n93Var, oy4Var, null, 1);
            ra3Var.k0(objO2);
        }
        f79.c((n93) objO2, ra3Var, obj2);
        return oy4Var;
    }

    public static final oy4 m(Object obj, Object obj2, Object obj3, n93 n93Var, ra3 ra3Var, int i) {
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = k(obj);
            ra3Var.k0(objO);
        }
        oy4 oy4Var = (oy4) objO;
        boolean zH = ra3Var.h(n93Var);
        Object objO2 = ra3Var.O();
        if (zH || objO2 == lo8Var) {
            objO2 = new rw6(n93Var, oy4Var, null, 2);
            ra3Var.k0(objO2);
        }
        f79.d(obj2, obj3, (n93) objO2, ra3Var);
        return oy4Var;
    }

    public static final oy4 n(Object obj, ra3 ra3Var) {
        Object objO = ra3Var.O();
        if (objO == wk1.a) {
            objO = k(obj);
            ra3Var.k0(objO);
        }
        oy4 oy4Var = (oy4) objO;
        oy4Var.setValue(obj);
        return oy4Var;
    }

    public static final tw0 o(x83 x83Var) {
        return new tw0(9, new gf(x83Var, null, 19));
    }
}
