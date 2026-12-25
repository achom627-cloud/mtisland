package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a1a {
    public static kt3 a;

    public static final void a(j7 j7Var, q05 q05Var, ra3 ra3Var, int i) {
        j7 j7Var2;
        int i2;
        ra3Var.c0(-338639574);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i4 = 1;
        int i5 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-15);
                    j7Var2 = (j7) fz8.c(m26.a(j7.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                j7Var2 = j7Var;
            }
            ra3Var.q();
            oy4 oy4VarC = a5a.c(j7Var2.l, ra3Var);
            oy4 oy4VarC2 = a5a.c(j7Var2.o, ra3Var);
            oy4 oy4VarC3 = a5a.c(j7Var2.p, ra3Var);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            boolean zH = ra3Var.h(j7Var2) | ra3Var.g(zBooleanValue);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zH || objO == lo8Var) {
                objO = new h7(j7Var2, zBooleanValue, null, i5);
                ra3Var.k0(objO);
            }
            f79.c((n93) objO, ra3Var, mm7.a);
            xl4.b(j7Var2.r, q05Var, ra3Var, i2 & 112);
            boolean z = ((n31) oy4VarC2.getValue()).c;
            kr2 kr2Var = kr2.U;
            if (z) {
                ra3Var.a0(984904668);
                boolean zH2 = ra3Var.h(j7Var2) | ra3Var.h(q05Var);
                Object objO2 = ra3Var.O();
                if (zH2 || objO2 == lo8Var) {
                    objO2 = new n(i4, j7Var2, q05Var);
                    ra3Var.k0(objO2);
                }
                z83 z83Var = (z83) objO2;
                z83Var.getClass();
                n04 n04Var = new n04(R.string.dialog_shortcut_type, qz8.l(new k04(Integer.valueOf(R.drawable.ic_android_medium), null, R.string.dialog_shortcut_type_application, null, null, null, false, false, null, null, new wd2(18, z83Var), 4085), new k04(Integer.valueOf(R.drawable.ic_app_intent), null, R.string.dialog_application_intent, null, null, null, false, false, null, null, new wd2(19, z83Var), 4085), new k04(Integer.valueOf(R.drawable.ic_contact), null, R.string.dialog_shortcut_type_contact, null, null, null, false, false, null, null, new pr0(10, z83Var), 4085)), kr2Var);
                boolean zH3 = ra3Var.h(j7Var2);
                Object objO3 = ra3Var.O();
                if (zH3 || objO3 == lo8Var) {
                    objO3 = new b7(j7Var2, 4);
                    ra3Var.k0(objO3);
                }
                s6a.b(n04Var, (x83) objO3, ra3Var, 0);
                ra3Var.p(false);
            } else {
                ra3Var.a0(467444696);
                ra3Var.p(false);
            }
            if (((n31) oy4VarC2.getValue()).d) {
                ra3Var.a0(984912499);
                boolean zH4 = ra3Var.h(j7Var2) | ra3Var.h(q05Var);
                Object objO4 = ra3Var.O();
                if (zH4 || objO4 == lo8Var) {
                    objO4 = new p3(2, j7Var2, q05Var);
                    ra3Var.k0(objO4);
                }
                x83 x83Var = (x83) objO4;
                boolean zH5 = ra3Var.h(j7Var2);
                Object objO5 = ra3Var.O();
                if (zH5 || objO5 == lo8Var) {
                    objO5 = new b7(j7Var2, 11);
                    ra3Var.k0(objO5);
                }
                x83 x83Var2 = (x83) objO5;
                x83Var.getClass();
                x83Var2.getClass();
                n04 n04Var2 = new n04(R.string.dialog_shortcut_control_title, qz8.l(new k04(Integer.valueOf(R.drawable.ic_pen), null, R.string.dialog_shortcut_control_edit_shortcut, null, null, null, false, false, null, null, x83Var, 4085), new k04(Integer.valueOf(R.drawable.ic_delete), null, R.string.dialog_shortcut_control_delete_shortcut, null, null, null, false, false, null, null, x83Var2, 4085)), kr2Var);
                boolean zH6 = ra3Var.h(j7Var2);
                Object objO6 = ra3Var.O();
                if (zH6 || objO6 == lo8Var) {
                    objO6 = new b7(j7Var2, 13);
                    ra3Var.k0(objO6);
                }
                s6a.b(n04Var2, (x83) objO6, ra3Var, 0);
                ra3Var.p(false);
            } else {
                ra3Var.a0(467740312);
                ra3Var.p(false);
            }
            if (((n31) oy4VarC2.getValue()).e) {
                ra3Var.a0(984921940);
                boolean zH7 = ra3Var.h(j7Var2);
                Object objO7 = ra3Var.O();
                if (zH7 || objO7 == lo8Var) {
                    objO7 = new b7(j7Var2, 14);
                    ra3Var.k0(objO7);
                }
                x83 x83Var3 = (x83) objO7;
                boolean zH8 = ra3Var.h(j7Var2);
                Object objO8 = ra3Var.O();
                if (zH8 || objO8 == lo8Var) {
                    objO8 = new b7(j7Var2, 15);
                    ra3Var.k0(objO8);
                }
                n04 n04VarC = lb9.c(x83Var3, (x83) objO8);
                boolean zH9 = ra3Var.h(j7Var2);
                Object objO9 = ra3Var.O();
                if (zH9 || objO9 == lo8Var) {
                    objO9 = new b7(j7Var2, 16);
                    ra3Var.k0(objO9);
                }
                s6a.b(n04VarC, (x83) objO9, ra3Var, 0);
                ra3Var.p(false);
            } else {
                ra3Var.a0(468033944);
                ra3Var.p(false);
            }
            g69.a(i29.c(896149324, new g7(oy4VarC2, j7Var2, oy4VarC3, dt7Var, oy4VarC, pg1Var, 0), ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            j7Var2 = j7Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ud0(i, j7Var2, q05Var, 14);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.FormatItalic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(10.0f, 4.0f);
        bj5Var.o(3.0f);
        bj5Var.g(2.21f);
        bj5Var.i(-3.42f, 8.0f);
        bj5Var.f(6.0f);
        bj5Var.o(3.0f);
        bj5Var.g(8.0f);
        bj5Var.o(-3.0f);
        bj5Var.g(-2.21f);
        bj5Var.i(3.42f, -8.0f);
        bj5Var.f(18.0f);
        bj5Var.n(4.0f);
        bj5Var.g(-8.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final og6 c(Object obj) {
        if (obj != a69.a) {
            return (og6) obj;
        }
        ev2.r("Does not contain segment");
        return null;
    }

    public static final boolean d(Object obj) {
        return obj == a69.a;
    }
}
