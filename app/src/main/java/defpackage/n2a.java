package defpackage;

import android.view.View;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n2a {
    public static kt3 a;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final void a(sh3 sh3Var, q05 q05Var, ra3 ra3Var, int i) {
        sh3 sh3Var2;
        int i2;
        int i3;
        q05Var.getClass();
        ra3Var.c0(1382080533);
        int i4 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i4 & 1, (i4 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i4 & (-15);
                    sh3Var2 = (sh3) fz8.c(m26.a(sh3.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i4 & (-15);
                sh3Var2 = sh3Var;
            }
            ra3Var.q();
            ((Boolean) ra3Var.j(xq7.g)).getClass();
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                int iOrdinal = sh3Var2.d.ordinal();
                int i5 = R.string.notifications_category;
                switch (iOrdinal) {
                    case 0:
                        i5 = R.string.main_screen_mini_capsule_events;
                        objO = Integer.valueOf(i5);
                        ra3Var.k0(objO);
                        break;
                    case 1:
                        i5 = R.string.main_screen_dynamic_card_title;
                        objO = Integer.valueOf(i5);
                        ra3Var.k0(objO);
                        break;
                    case 2:
                        i5 = R.string.main_screen_cards_title;
                        objO = Integer.valueOf(i5);
                        ra3Var.k0(objO);
                        break;
                    case 3:
                        i5 = R.string.add_slider_calibrate_dialog_title;
                        objO = Integer.valueOf(i5);
                        ra3Var.k0(objO);
                        break;
                    case 4:
                        i5 = R.string.main_screen_gestures;
                        objO = Integer.valueOf(i5);
                        ra3Var.k0(objO);
                        break;
                    case 5:
                        i5 = R.string.app_settings_whats_new;
                        objO = Integer.valueOf(i5);
                        ra3Var.k0(objO);
                        break;
                    case 6:
                        i5 = R.string.broadcast_intent_guide_title;
                        objO = Integer.valueOf(i5);
                        ra3Var.k0(objO);
                        break;
                    case 7:
                        i5 = R.string.profile_settings_title;
                        objO = Integer.valueOf(i5);
                        ra3Var.k0(objO);
                        break;
                    case 8:
                        i5 = R.string.widget_picker_title;
                        objO = Integer.valueOf(i5);
                        ra3Var.k0(objO);
                        break;
                    case 9:
                    case 10:
                        objO = Integer.valueOf(i5);
                        ra3Var.k0(objO);
                        break;
                    case 11:
                        i5 = R.string.status_bar_hiding_title;
                        objO = Integer.valueOf(i5);
                        ra3Var.k0(objO);
                        break;
                    case 12:
                        i5 = R.string.gesture_action_capsule_notes;
                        objO = Integer.valueOf(i5);
                        ra3Var.k0(objO);
                        break;
                    default:
                        ev2.m();
                        break;
                }
                return;
            }
            int iIntValue = ((Number) objO).intValue();
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                switch (sh3Var2.d.ordinal()) {
                    case 0:
                        i3 = R.string.dialog_guide_mini_capsule_events_description;
                        break;
                    case 1:
                        i3 = R.string.dialog_guide_dynamic_cards_description;
                        break;
                    case 2:
                        i3 = R.string.dialog_guide_cards_description;
                        break;
                    case 3:
                        i3 = R.string.add_slider_calibrate_dialog_description;
                        break;
                    case 4:
                        i3 = R.string.gestures_guide;
                        break;
                    case 5:
                        i3 = R.string.app_settings_whats_new_text;
                        break;
                    case 6:
                        i3 = R.string.broadcast_intent_guide_description;
                        break;
                    case 7:
                        i3 = R.string.profiles_screen_quide;
                        break;
                    case 8:
                        i3 = R.string.widget_compat_warning;
                        break;
                    case 9:
                        i3 = R.string.set_up_notifications_guide;
                        break;
                    case 10:
                        i3 = R.string.notifications_description_2;
                        break;
                    case 11:
                        i3 = R.string.status_bar_hiding_guide;
                        break;
                    case 12:
                        i3 = R.string.capsule_notes_guide;
                        break;
                    default:
                        ev2.m();
                        return;
                }
                objO2 = Integer.valueOf(i3);
                ra3Var.k0(objO2);
            }
            int iIntValue2 = ((Number) objO2).intValue();
            xl4.b(sh3Var2.c, q05Var, ra3Var, i2 & 112);
            boolean zH = ra3Var.h(sh3Var2);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == lo8Var) {
                objO3 = new lh3(sh3Var2, 0);
                ra3Var.k0(objO3);
            }
            gb9.a((x83) objO3, 0.0f, false, i29.c(706441760, new d60(sh3Var2, iIntValue, iIntValue2), ra3Var), ra3Var, 3072, 6);
        } else {
            ra3Var.U();
            sh3Var2 = sh3Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, sh3Var2, q05Var, 15);
        }
    }

    public static final void b(lu4 lu4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(2064964257);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            c(lu4Var, ij1Var, ra3Var, ((i2 << 3) & 896) | (i2 & 14) | 48);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new qh(lu4Var, ij1Var, i, 0);
        }
    }

    public static final void c(lu4 lu4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(771959668);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(null) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                ji5 ji5Var = new ji5(null, lo8.Z);
                ra3Var.k0(ji5Var);
                objO = ji5Var;
            }
            oy4 oy4Var = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new rh(oy4Var, 0);
                ra3Var.k0(objO2);
            }
            e39.a(aa7.b.a(e((x83) objO2, ra3Var, 0)), i29.c(-291176396, new e8(1, oy4Var, (Object) lu4Var, (Object) ij1Var), ra3Var), ra3Var, 56);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new qh(lu4Var, ij1Var, i, 1);
        }
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Settings", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(19.5f, 12.0f);
        bj5VarI.e(0.0f, -0.23f, -0.01f, -0.45f, -0.03f, -0.68f);
        bj5VarI.i(1.86f, -1.41f);
        bj5VarI.e(0.4f, -0.3f, 0.51f, -0.86f, 0.26f, -1.3f);
        bj5VarI.i(-1.87f, -3.23f);
        bj5VarI.e(-0.25f, -0.44f, -0.79f, -0.62f, -1.25f, -0.42f);
        bj5VarI.i(-2.15f, 0.91f);
        bj5VarI.e(-0.37f, -0.26f, -0.76f, -0.49f, -1.17f, -0.68f);
        bj5VarI.i(-0.29f, -2.31f);
        bj5VarI.d(14.8f, 2.38f, 14.37f, 2.0f, 13.87f, 2.0f);
        bj5VarI.g(-3.73f);
        bj5VarI.d(9.63f, 2.0f, 9.2f, 2.38f, 9.14f, 2.88f);
        bj5VarI.h(8.85f, 5.19f);
        bj5VarI.e(-0.41f, 0.19f, -0.8f, 0.42f, -1.17f, 0.68f);
        bj5VarI.h(5.53f, 4.96f);
        bj5VarI.e(-0.46f, -0.2f, -1.0f, -0.02f, -1.25f, 0.42f);
        bj5VarI.h(2.41f, 8.62f);
        bj5VarI.e(-0.25f, 0.44f, -0.14f, 0.99f, 0.26f, 1.3f);
        bj5VarI.i(1.86f, 1.41f);
        bj5VarI.d(4.51f, 11.55f, 4.5f, 11.77f, 4.5f, 12.0f);
        bj5VarI.m(0.01f, 0.45f, 0.03f, 0.68f);
        bj5VarI.i(-1.86f, 1.41f);
        bj5VarI.e(-0.4f, 0.3f, -0.51f, 0.86f, -0.26f, 1.3f);
        bj5VarI.i(1.87f, 3.23f);
        bj5VarI.e(0.25f, 0.44f, 0.79f, 0.62f, 1.25f, 0.42f);
        bj5VarI.i(2.15f, -0.91f);
        bj5VarI.e(0.37f, 0.26f, 0.76f, 0.49f, 1.17f, 0.68f);
        bj5VarI.i(0.29f, 2.31f);
        bj5VarI.d(9.2f, 21.62f, 9.63f, 22.0f, 10.13f, 22.0f);
        bj5VarI.g(3.73f);
        bj5VarI.e(0.5f, 0.0f, 0.93f, -0.38f, 0.99f, -0.88f);
        bj5VarI.i(0.29f, -2.31f);
        bj5VarI.e(0.41f, -0.19f, 0.8f, -0.42f, 1.17f, -0.68f);
        bj5VarI.i(2.15f, 0.91f);
        bj5VarI.e(0.46f, 0.2f, 1.0f, 0.02f, 1.25f, -0.42f);
        bj5VarI.i(1.87f, -3.23f);
        bj5VarI.e(0.25f, -0.44f, 0.14f, -0.99f, -0.26f, -1.3f);
        bj5VarI.i(-1.86f, -1.41f);
        bj5VarI.d(19.49f, 12.45f, 19.5f, 12.23f, 19.5f, 12.0f);
        bj5VarI.c();
        bj5VarI.j(12.04f, 15.5f);
        bj5VarI.e(-1.93f, 0.0f, -3.5f, -1.57f, -3.5f, -3.5f);
        bj5VarI.m(1.57f, -3.5f, 3.5f, -3.5f);
        bj5VarI.m(3.5f, 1.57f, 3.5f, 3.5f);
        bj5VarI.l(13.97f, 15.5f, 12.04f, 15.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final ph e(x83 x83Var, ra3 ra3Var, int i) {
        View view = (View) ra3Var.j(id.f);
        boolean zF = ra3Var.f(view);
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (zF || objO == obj) {
            objO = new ph(view, null, x83Var);
            ra3Var.k0(objO);
        }
        ph phVar = (ph) objO;
        boolean zH = ra3Var.h(phVar);
        Object objO2 = ra3Var.O();
        if (zH || objO2 == obj) {
            objO2 = new kh(phVar, 3);
            ra3Var.k0(objO2);
        }
        f79.a(phVar, (z83) objO2, ra3Var);
        return phVar;
    }
}
