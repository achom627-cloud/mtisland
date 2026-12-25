package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lb9 {
    public static kt3 a;

    public static final void a(w7 w7Var, ra3 ra3Var, int i) {
        w7Var.getClass();
        ra3Var.c0(-225402522);
        int i2 = (ra3Var.h(w7Var) ? 4 : 2) | i;
        int i3 = 14;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(w7Var.l, ra3Var);
            oy4 oy4VarC2 = a5a.c(w7Var.p, ra3Var);
            oy4 oy4VarC3 = a5a.c(w7Var.o, ra3Var);
            xz2 xz2Var = nt6.c;
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, xz2Var);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            float f = gn1.a;
            ij1 ij1VarC = i29.c(-1800829993, new yn2(28, w7Var, oy4VarC3), ra3Var);
            ij1 ij1VarC2 = i29.c(-1142447114, new p7(w7Var, 12), ra3Var);
            int i4 = i2 & 14;
            boolean z = i4 == 4 || ra3Var.h(w7Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = new r7(w7Var, 21);
                ra3Var.k0(objO);
            }
            z83 z83Var = (z83) objO;
            boolean z2 = ((y31) oy4VarC2.getValue()).a.w0;
            boolean z3 = i4 == 4 || ra3Var.h(w7Var);
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new k7(w7Var, 16);
                ra3Var.k0(objO2);
            }
            gf5.c(xz2Var, ij1VarC, ij1VarC2, z83Var, z2, (x83) objO2, i29.c(1491084402, new p7(w7Var, 13), ra3Var), i29.c(-2145500015, new u7(w7Var, oy4VarC2, oy4VarC), ra3Var), ra3Var, 113249670, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new p7(w7Var, i, i3);
        }
    }

    public static n04 b(x83 x83Var, x83 x83Var2, x83 x83Var3) {
        x83Var.getClass();
        x83Var2.getClass();
        x83Var3.getClass();
        return new n04(R.string.dialog_card_type_title, qz8.l(new k04(Integer.valueOf(R.drawable.ic_card_type_shortcut), null, R.string.card_type_shortcuts, null, null, null, false, false, null, null, x83Var, 4085), new k04(Integer.valueOf(R.drawable.ic_slider_type_16), null, R.string.card_type_slider, null, null, null, false, false, null, null, x83Var2, 4085), new k04(Integer.valueOf(R.drawable.ic_barcode), null, R.string.card_type_barcode, null, null, null, false, false, null, null, x83Var3, 4085)), kr2.U);
    }

    public static n04 c(x83 x83Var, x83 x83Var2) {
        x83Var.getClass();
        x83Var2.getClass();
        return new n04(R.string.palette_control, qz8.l(new k04(Integer.valueOf(R.drawable.ic_pen), null, R.string.palette_control_edit, null, null, null, false, false, null, null, x83Var2, 4085), new k04(Integer.valueOf(R.drawable.ic_delete), null, R.string.palette_control_delete, null, null, null, false, false, null, null, x83Var, 4085)), kr2.U);
    }

    public static n04 d(Boolean bool, z83 z83Var) {
        z83Var.getClass();
        pd4 pd4VarG = qz8.g();
        pd4VarG.add(new k04(Integer.valueOf(R.drawable.ic_tap_gesture), null, R.string.gesture_tap_if_active, null, null, null, false, false, null, null, new pr0(21, z83Var), 4085));
        pd4VarG.add(new k04(Integer.valueOf(R.drawable.ic_gesture_test_2), null, R.string.gesture_double_tap_if_active, null, null, null, false, false, null, null, new pr0(22, z83Var), 4085));
        pd4VarG.add(new k04(Integer.valueOf(R.drawable.ic_gesture_test_4), null, R.string.gesture_long_press_if_active, null, null, null, false, false, null, null, new pr0(23, z83Var), 4085));
        Boolean bool2 = Boolean.TRUE;
        if (oz3.d(bool, bool2)) {
            pd4VarG.add(new k04(Integer.valueOf(R.drawable.ic_swipe_left_2), null, R.string.gesture_swipe_left_if_active, null, null, null, false, false, null, null, new pr0(24, z83Var), 4085));
        }
        if (oz3.d(bool, bool2)) {
            pd4VarG.add(new k04(Integer.valueOf(R.drawable.ic_swipe_right_2), null, R.string.gesture_swipe_right_if_active, null, null, null, false, false, null, null, new pr0(25, z83Var), 4085));
        }
        return new n04(R.string.gesture_dynamic_card_gesture_title, qz8.f(pd4VarG));
    }

    public static final kt3 e() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Phone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(6.54f, 5.0f);
        bj5VarI.e(0.06f, 0.89f, 0.21f, 1.76f, 0.45f, 2.59f);
        bj5VarI.i(-1.2f, 1.2f);
        bj5VarI.e(-0.41f, -1.2f, -0.67f, -2.47f, -0.76f, -3.79f);
        bj5VarI.g(1.51f);
        bj5VarI.k(9.86f, 12.02f);
        bj5VarI.e(0.85f, 0.24f, 1.72f, 0.39f, 2.6f, 0.45f);
        bj5VarI.o(1.49f);
        bj5VarI.e(-1.32f, -0.09f, -2.59f, -0.35f, -3.8f, -0.75f);
        bj5VarI.i(1.2f, -1.19f);
        bj5VarI.j(7.5f, 3.0f);
        bj5VarI.f(4.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.e(0.0f, 9.39f, 7.61f, 17.0f, 17.0f, 17.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-3.49f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.e(-1.24f, 0.0f, -2.45f, -0.2f, -3.57f, -0.57f);
        bj5VarI.e(-0.1f, -0.04f, -0.21f, -0.05f, -0.31f, -0.05f);
        bj5VarI.e(-0.26f, 0.0f, -0.51f, 0.1f, -0.71f, 0.29f);
        bj5VarI.i(-2.2f, 2.2f);
        bj5VarI.e(-2.83f, -1.45f, -5.15f, -3.76f, -6.59f, -6.59f);
        bj5VarI.i(2.2f, -2.2f);
        bj5VarI.e(0.28f, -0.28f, 0.36f, -0.67f, 0.25f, -1.02f);
        bj5VarI.d(8.7f, 6.45f, 8.5f, 5.25f, 8.5f, 4.0f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static n04 f(z83 z83Var, boolean z) {
        z83Var.getClass();
        pd4 pd4VarG = qz8.g();
        pd4VarG.add(new k04(Integer.valueOf(R.drawable.ic_day_theme), null, R.string.dialog_app_theme_day, null, null, null, false, false, null, null, new wd2(3, z83Var), 4085));
        Integer numValueOf = Integer.valueOf(R.drawable.ic_night_theme);
        pd4VarG.add(new k04(numValueOf, null, R.string.dialog_app_theme_night, null, null, null, false, false, null, null, new wd2(5, z83Var), 4085));
        if (z) {
            pd4VarG.add(new k04(numValueOf, null, R.string.dialog_app_theme_oled, null, null, null, false, false, null, null, new wd2(6, z83Var), 4085));
        }
        pd4VarG.add(new k04(Integer.valueOf(R.drawable.ic_auto_theme), null, R.string.dialog_app_theme_follow_the_system, null, null, null, false, false, null, null, new wd2(7, z83Var), 4085));
        return new n04(R.string.dialog_app_theme, qz8.f(pd4VarG));
    }
}
