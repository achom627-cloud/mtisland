package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ia9 {
    public static kt3 a;

    public static final void a(boolean z, final int i, final int i2, final x83 x83Var, ra3 ra3Var, int i3) {
        int i4;
        x83Var.getClass();
        ra3Var.c0(446052214);
        if ((i3 & 6) == 0) {
            i4 = (ra3Var.g(z) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= ra3Var.d(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= ra3Var.d(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= ra3Var.h(x83Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i4 & 1, (i4 & 1171) != 1170)) {
            do4.d(z, x79.e(iu4.b, 22.0f, 0.0f, 0.0f, ra3Var, 14), ts2.e(null, 3).a(ts2.d()), ts2.g(null, 3).a(ts2.l()), null, i29.c(-43988066, new o93() { // from class: ok5
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((nl) obj).getClass();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        fg1 fg1Var = ((hn4) ra3Var2.j(jn4.a)).a;
                        l59.b(new u65(fg1Var.y, fg1Var.z, fg1Var.x, fg1Var.w), i, p6a.c(R.string.required_permission_title, ra3Var2), p6a.c(i2, ra3Var2), null, null, x83Var, null, ra3Var2, 0, 176);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, (i4 & 14) | 200064, 16);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new lh4(i, i2, i3, x83Var, z);
        }
    }

    public static final void b(mk5 mk5Var, ra3 ra3Var, int i) {
        int i2;
        int i3;
        ra3Var.c0(1208517108);
        int i4 = 1;
        int i5 = 6;
        if (ra3Var.R(i & 1, (i & 3) != 2)) {
            dx5 dx5Var = id.b;
            Object obj = (Context) ra3Var.j(dx5Var);
            Context context = (Context) ra3Var.j(dx5Var);
            Object objO = ra3Var.O();
            Object obj2 = wk1.a;
            if (objO == obj2) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            int i6 = 4;
            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                ra3Var.a0(792817043);
                Object objO2 = ra3Var.O();
                if (objO2 == obj2) {
                    objO2 = new l84(oy4Var, 15);
                    ra3Var.k0(objO2);
                }
                x83 x83Var = (x83) objO2;
                boolean zH = ra3Var.h(context);
                Object objO3 = ra3Var.O();
                if (zH || objO3 == obj2) {
                    objO3 = new td0(context, oy4Var, i6);
                    ra3Var.k0(objO3);
                }
                o59.a(x83Var, (x83) objO3, ra3Var, 6);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1192282280);
                ra3Var.p(false);
            }
            boolean zF = ra3Var.f(context);
            Object objO4 = ra3Var.O();
            int i7 = 5;
            if (zF || objO4 == obj2) {
                objO4 = new td0(context, oy4Var, i7);
                ra3Var.k0(objO4);
            }
            Object obj3 = (x83) objO4;
            Object objO5 = ra3Var.O();
            if (objO5 == obj2) {
                objO5 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO5);
            }
            oy4 oy4Var2 = (oy4) objO5;
            rb4 rb4Var = rb4.ON_RESUME;
            boolean zH2 = ra3Var.h(obj);
            Object objO6 = ra3Var.O();
            if (zH2 || objO6 == obj2) {
                objO6 = new e5(28, oy4Var2, (Object) mk5Var, obj);
                ra3Var.k0(objO6);
            }
            aaa.a(rb4Var, null, (x83) objO6, ra3Var, 6);
            int iOrdinal = mk5Var.ordinal();
            if (iOrdinal == 0) {
                i2 = R.string.required_permission_description_player;
            } else if (iOrdinal == 1) {
                i2 = R.string.required_permission_description_change_brightness;
            } else if (iOrdinal == 2) {
                i2 = R.string.call_permission_no_permission;
            } else if (iOrdinal == 3) {
                i2 = R.string.required_permission_bluetooth;
            } else if (iOrdinal == 4) {
                i2 = R.string.required_permission_description_progress;
            } else {
                if (iOrdinal != 5) {
                    ev2.m();
                    return;
                }
                i2 = R.string.required_permission_volume_mode;
            }
            int iOrdinal2 = mk5Var.ordinal();
            if (iOrdinal2 == 0) {
                i3 = R.drawable.ic_warning_1;
            } else if (iOrdinal2 == 1) {
                i3 = R.drawable.ic_more_settings;
            } else if (iOrdinal2 == 2) {
                i3 = R.drawable.ic_phone;
            } else if (iOrdinal2 == 3) {
                i3 = R.drawable.ic_bluetooth;
            } else {
                if (iOrdinal2 != 4 && iOrdinal2 != 5) {
                    ev2.m();
                    return;
                }
                i3 = R.drawable.ic_notification;
            }
            boolean zH3 = ra3Var.h(obj);
            Object objO7 = ra3Var.O();
            if (zH3 || objO7 == obj2) {
                objO7 = new ga5(i4, mk5Var, obj);
                ra3Var.k0(objO7);
            }
            xq7.c((x83) objO7, ra3Var, 0);
            boolean zBooleanValue = ((Boolean) oy4Var2.getValue()).booleanValue();
            boolean zF2 = ra3Var.f(obj3) | ra3Var.h(obj);
            Object objO8 = ra3Var.O();
            if (zF2 || objO8 == obj2) {
                objO8 = new e5(29, mk5Var, obj3, obj);
                ra3Var.k0(objO8);
            }
            a(zBooleanValue, i3, i2, (x83) objO8, ra3Var, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new aw4(mk5Var, i, i5);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Delete", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(6.0f, 19.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(8.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.n(9.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.f(8.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.o(10.0f);
        bj5VarI.c();
        bj5VarI.j(18.0f, 4.0f);
        bj5VarI.g(-2.5f);
        bj5VarI.i(-0.71f, -0.71f);
        bj5VarI.e(-0.18f, -0.18f, -0.44f, -0.29f, -0.7f, -0.29f);
        bj5VarI.f(9.91f);
        bj5VarI.e(-0.26f, 0.0f, -0.52f, 0.11f, -0.7f, 0.29f);
        bj5VarI.h(8.5f, 4.0f);
        bj5VarI.f(6.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.g(12.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final lu4 d(lu4 lu4Var, o93 o93Var) {
        return lu4Var.c(new e64(o93Var));
    }
}
