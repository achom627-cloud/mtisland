package defpackage;

import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xaa {
    public static kt3 a;

    public static final void a(xx0 xx0Var, q05 q05Var, ra3 ra3Var, int i) {
        xx0 xx0Var2;
        final xx0 xx0Var3;
        int i2;
        final int i3;
        q05 q05Var2 = q05Var;
        ra3Var.c0(1671188305);
        int i4 = i | 2 | (ra3Var.h(q05Var2) ? 32 : 16);
        if (ra3Var.R(i4 & 1, (i4 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    xx0Var3 = (xx0) fz8.c(m26.a(xx0.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i4 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i4 & (-15);
                xx0Var3 = xx0Var;
            }
            ra3Var.q();
            sd6 sd6Var = (sd6) ra3Var.j(xq7.d);
            oy4 oy4VarC = a5a.c(xx0Var3.j, ra3Var);
            oy4 oy4VarC2 = a5a.c(xx0Var3.k, ra3Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO3);
            }
            oy4 oy4Var3 = (oy4) objO3;
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO4);
            }
            oy4 oy4Var4 = (oy4) objO4;
            Object objO5 = ra3Var.O();
            if (objO5 == lo8Var) {
                objO5 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO5);
            }
            oy4 oy4Var5 = (oy4) objO5;
            Object objO6 = ra3Var.O();
            if (objO6 == lo8Var) {
                objO6 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO6);
            }
            oy4 oy4Var6 = (oy4) objO6;
            xl4.b(xx0Var3.i, q05Var2, ra3Var, i2 & 112);
            oy4 oy4VarC3 = a5a.c(xx0Var3.e, ra3Var);
            a5a.c(xx0Var3.f, ra3Var);
            oy4 oy4VarC4 = a5a.c(xx0Var3.g, ra3Var);
            boolean zBooleanValue = ((Boolean) oy4Var.getValue()).booleanValue();
            kr2 kr2Var = kr2.U;
            if (zBooleanValue) {
                ra3Var.a0(-305773550);
                boolean zH = ra3Var.h(xx0Var3);
                Object objO7 = ra3Var.O();
                if (zH || objO7 == lo8Var) {
                    final int i5 = 0;
                    objO7 = new z83() { // from class: rx0
                        @Override // defpackage.z83
                        public final Object n(Object obj) {
                            int i6 = i5;
                            mm7 mm7Var = mm7.a;
                            xx0 xx0Var4 = xx0Var3;
                            switch (i6) {
                                case 0:
                                    mt0 mt0Var = (mt0) obj;
                                    mt0Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, mt0Var, (rp1) null, 5));
                                    break;
                                case 1:
                                    am amVar = (am) obj;
                                    amVar.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, amVar, (rp1) null, 2));
                                    break;
                                case 2:
                                    g70 g70Var = (g70) obj;
                                    g70Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, g70Var, (rp1) null, 4));
                                    break;
                                case 3:
                                    xq7.I(xx0Var4, new fa(xx0Var4, ((Float) obj).floatValue(), null, 1));
                                    break;
                                case 4:
                                    vr4 vr4Var = (vr4) obj;
                                    vr4Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, vr4Var, (rp1) null, 6));
                                    break;
                                default:
                                    cm cmVar = (cm) obj;
                                    cmVar.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, cmVar, (rp1) null, 3));
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    ra3Var.k0(objO7);
                }
                z83 z83Var = (z83) objO7;
                z83Var.getClass();
                n04 n04Var = new n04(R.string.profile_settings_capsule_mode, qz8.l(new k04(Integer.valueOf(R.drawable.ic_island_mode_0), null, R.string.profile_settings_capsule_mode_0, Integer.valueOf(R.string.profile_settings_capsule_mode_0_description), null, null, false, false, null, null, new pr0(11, z83Var), 4069), new k04(Integer.valueOf(R.drawable.ic_island_mode_1), null, R.string.profile_settings_capsule_mode_1, Integer.valueOf(R.string.profile_settings_capsule_mode_1_description), null, null, false, false, null, null, new pr0(12, z83Var), 4069)), kr2Var);
                Object objO8 = ra3Var.O();
                if (objO8 == lo8Var) {
                    objO8 = new rh(oy4Var, 10);
                    ra3Var.k0(objO8);
                }
                s6a.b(n04Var, (x83) objO8, ra3Var, 48);
                ra3Var.p(false);
            } else {
                oy4VarC3 = oy4VarC3;
                ra3Var.a0(-888921487);
                ra3Var.p(false);
            }
            final int i6 = 4;
            if (((Boolean) oy4Var2.getValue()).booleanValue()) {
                ra3Var.a0(-305767994);
                boolean zH2 = ra3Var.h(xx0Var3);
                Object objO9 = ra3Var.O();
                if (zH2 || objO9 == lo8Var) {
                    objO9 = new z83() { // from class: rx0
                        @Override // defpackage.z83
                        public final Object n(Object obj) {
                            int i7 = i6;
                            mm7 mm7Var = mm7.a;
                            xx0 xx0Var4 = xx0Var3;
                            switch (i7) {
                                case 0:
                                    mt0 mt0Var = (mt0) obj;
                                    mt0Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, mt0Var, (rp1) null, 5));
                                    break;
                                case 1:
                                    am amVar = (am) obj;
                                    amVar.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, amVar, (rp1) null, 2));
                                    break;
                                case 2:
                                    g70 g70Var = (g70) obj;
                                    g70Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, g70Var, (rp1) null, 4));
                                    break;
                                case 3:
                                    xq7.I(xx0Var4, new fa(xx0Var4, ((Float) obj).floatValue(), null, 1));
                                    break;
                                case 4:
                                    vr4 vr4Var = (vr4) obj;
                                    vr4Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, vr4Var, (rp1) null, 6));
                                    break;
                                default:
                                    cm cmVar = (cm) obj;
                                    cmVar.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, cmVar, (rp1) null, 3));
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    ra3Var.k0(objO9);
                }
                z83 z83Var2 = (z83) objO9;
                z83Var2.getClass();
                n04 n04Var2 = new n04(R.string.mini_capsule_alignment, qz8.l(new k04(Integer.valueOf(R.drawable.ic_capsule_direction_left), null, R.string.mini_capsule_alignment_left, null, null, null, false, false, null, null, new pr0(17, z83Var2), 4085), new k04(Integer.valueOf(R.drawable.ic_capsule_direction_center), null, R.string.mini_capsule_alignment_center, null, null, null, false, false, null, null, new pr0(18, z83Var2), 4085), new k04(Integer.valueOf(R.drawable.ic_capsule_direction_right), null, R.string.mini_capsule_alignment_right, null, null, null, false, false, null, null, new pr0(19, z83Var2), 4085)), kr2Var);
                Object objO10 = ra3Var.O();
                if (objO10 == lo8Var) {
                    objO10 = new rh(oy4Var2, 11);
                    ra3Var.k0(objO10);
                }
                s6a.b(n04Var2, (x83) objO10, ra3Var, 48);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-888730031);
                ra3Var.p(false);
            }
            if (((Boolean) oy4Var5.getValue()).booleanValue()) {
                ra3Var.a0(-305761896);
                boolean zH3 = ra3Var.h(xx0Var3);
                Object objO11 = ra3Var.O();
                if (zH3 || objO11 == lo8Var) {
                    final int i7 = 5;
                    objO11 = new z83() { // from class: rx0
                        @Override // defpackage.z83
                        public final Object n(Object obj) {
                            int i8 = i7;
                            mm7 mm7Var = mm7.a;
                            xx0 xx0Var4 = xx0Var3;
                            switch (i8) {
                                case 0:
                                    mt0 mt0Var = (mt0) obj;
                                    mt0Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, mt0Var, (rp1) null, 5));
                                    break;
                                case 1:
                                    am amVar = (am) obj;
                                    amVar.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, amVar, (rp1) null, 2));
                                    break;
                                case 2:
                                    g70 g70Var = (g70) obj;
                                    g70Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, g70Var, (rp1) null, 4));
                                    break;
                                case 3:
                                    xq7.I(xx0Var4, new fa(xx0Var4, ((Float) obj).floatValue(), null, 1));
                                    break;
                                case 4:
                                    vr4 vr4Var = (vr4) obj;
                                    vr4Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, vr4Var, (rp1) null, 6));
                                    break;
                                default:
                                    cm cmVar = (cm) obj;
                                    cmVar.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, cmVar, (rp1) null, 3));
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    ra3Var.k0(objO11);
                }
                z83 z83Var3 = (z83) objO11;
                z83Var3.getClass();
                n04 n04Var3 = new n04(R.string.settings_capsule_expand_animation_style_title, qz8.l(new k04(Integer.valueOf(R.drawable.ic_anim_style_fruit), null, R.string.settings_capsule_expand_animation_style_fruid, null, null, null, false, false, null, null, new pr0(9, z83Var3), 4085), new k04(Integer.valueOf(R.drawable.ic_anim_style_robot), null, R.string.settings_capsule_expand_animation_style_robot, null, null, null, false, false, null, null, new pr0(20, z83Var3), 4085)), kr2Var);
                Object objO12 = ra3Var.O();
                if (objO12 == lo8Var) {
                    objO12 = new rh(oy4Var5, 12);
                    ra3Var.k0(objO12);
                }
                s6a.b(n04Var3, (x83) objO12, ra3Var, 48);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-888554447);
                ra3Var.p(false);
            }
            if (((Boolean) oy4Var3.getValue()).booleanValue()) {
                ra3Var.a0(-305756228);
                boolean zH4 = ra3Var.h(xx0Var3);
                Object objO13 = ra3Var.O();
                if (zH4 || objO13 == lo8Var) {
                    i3 = 1;
                    objO13 = new z83() { // from class: rx0
                        @Override // defpackage.z83
                        public final Object n(Object obj) {
                            int i8 = i3;
                            mm7 mm7Var = mm7.a;
                            xx0 xx0Var4 = xx0Var3;
                            switch (i8) {
                                case 0:
                                    mt0 mt0Var = (mt0) obj;
                                    mt0Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, mt0Var, (rp1) null, 5));
                                    break;
                                case 1:
                                    am amVar = (am) obj;
                                    amVar.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, amVar, (rp1) null, 2));
                                    break;
                                case 2:
                                    g70 g70Var = (g70) obj;
                                    g70Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, g70Var, (rp1) null, 4));
                                    break;
                                case 3:
                                    xq7.I(xx0Var4, new fa(xx0Var4, ((Float) obj).floatValue(), null, 1));
                                    break;
                                case 4:
                                    vr4 vr4Var = (vr4) obj;
                                    vr4Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, vr4Var, (rp1) null, 6));
                                    break;
                                default:
                                    cm cmVar = (cm) obj;
                                    cmVar.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, cmVar, (rp1) null, 3));
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    ra3Var.k0(objO13);
                } else {
                    i3 = 1;
                }
                z83 z83Var4 = (z83) objO13;
                z83Var4.getClass();
                n04 n04Var4 = new n04(R.string.settings_capsule_animations_speed_title, qz8.l(new k04(null, Integer.valueOf(R.string.settings_capsule_animations_speed_2_5x_value), R.string.settings_capsule_animations_speed_2_5x_title, null, null, null, false, false, null, null, new vd2(i3, z83Var4), 4083), new k04(null, Integer.valueOf(R.string.settings_capsule_animations_speed_2x_value), R.string.settings_capsule_animations_speed_2x_title, null, null, null, false, false, null, null, new vd2(12, z83Var4), 4083), new k04(null, Integer.valueOf(R.string.settings_capsule_animations_speed_1_5x_value), R.string.settings_capsule_animations_speed_1_5x_title, null, null, null, false, false, null, null, new vd2(23, z83Var4), 4083), new k04(null, Integer.valueOf(R.string.settings_capsule_animations_speed_1x_value), R.string.settings_capsule_animations_speed_1x_title, null, null, null, false, false, null, null, new wd2(4, z83Var4), 4083), new k04(null, Integer.valueOf(R.string.settings_capsule_animations_speed_0_5x_value), R.string.settings_capsule_animations_speed_0_5x_title, null, null, null, false, false, null, null, new wd2(15, z83Var4), 4083), new k04(null, Integer.valueOf(R.string.settings_capsule_animations_speed_0_25x_value), R.string.settings_capsule_animations_speed_0_25x_title, null, null, null, false, false, null, null, new wd2(17, z83Var4), 4083)), kr2Var);
                Object objO14 = ra3Var.O();
                if (objO14 == lo8Var) {
                    objO14 = new rh(oy4Var3, 7);
                    ra3Var.k0(objO14);
                }
                s6a.b(n04Var4, (x83) objO14, ra3Var, 48);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-888374895);
                ra3Var.p(false);
            }
            if (((Boolean) oy4Var4.getValue()).booleanValue()) {
                ra3Var.a0(-305750603);
                boolean zH5 = ra3Var.h(xx0Var3);
                Object objO15 = ra3Var.O();
                if (zH5 || objO15 == lo8Var) {
                    final int i8 = 2;
                    objO15 = new z83() { // from class: rx0
                        @Override // defpackage.z83
                        public final Object n(Object obj) {
                            int i9 = i8;
                            mm7 mm7Var = mm7.a;
                            xx0 xx0Var4 = xx0Var3;
                            switch (i9) {
                                case 0:
                                    mt0 mt0Var = (mt0) obj;
                                    mt0Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, mt0Var, (rp1) null, 5));
                                    break;
                                case 1:
                                    am amVar = (am) obj;
                                    amVar.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, amVar, (rp1) null, 2));
                                    break;
                                case 2:
                                    g70 g70Var = (g70) obj;
                                    g70Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, g70Var, (rp1) null, 4));
                                    break;
                                case 3:
                                    xq7.I(xx0Var4, new fa(xx0Var4, ((Float) obj).floatValue(), null, 1));
                                    break;
                                case 4:
                                    vr4 vr4Var = (vr4) obj;
                                    vr4Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, vr4Var, (rp1) null, 6));
                                    break;
                                default:
                                    cm cmVar = (cm) obj;
                                    cmVar.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, cmVar, (rp1) null, 3));
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    ra3Var.k0(objO15);
                }
                z83 z83Var5 = (z83) objO15;
                z83Var5.getClass();
                n04 n04Var5 = new n04(R.string.settings_capsule_bounce_intensity, qz8.l(new k04(Integer.valueOf(R.drawable.ic_bounce_highest), null, R.string.settings_capsule_hightest_bounce, null, null, null, false, false, null, null, new pr0(13, z83Var5), 4085), new k04(Integer.valueOf(R.drawable.ic_bounce_hight), null, R.string.settings_capsule_hight_bounce, null, null, null, false, false, null, null, new pr0(14, z83Var5), 4085), new k04(Integer.valueOf(R.drawable.ic_bounce_normal), null, R.string.settings_capsule_normal_bounce, null, null, null, false, false, null, null, new pr0(15, z83Var5), 4085), new k04(Integer.valueOf(R.drawable.ic_bounce_none), null, R.string.settings_capsule_no_bounce, null, null, null, false, false, null, null, new pr0(16, z83Var5), 4085)), kr2Var);
                Object objO16 = ra3Var.O();
                if (objO16 == lo8Var) {
                    objO16 = new rh(oy4Var4, 8);
                    ra3Var.k0(objO16);
                }
                s6a.b(n04Var5, (x83) objO16, ra3Var, 48);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-888207247);
                ra3Var.p(false);
            }
            if (((Boolean) oy4Var6.getValue()).booleanValue()) {
                ra3Var.a0(-305744876);
                float fFloatValue = ((Number) oy4VarC4.getValue()).floatValue();
                Object objO17 = ra3Var.O();
                if (objO17 == lo8Var) {
                    objO17 = new rh(oy4Var6, 9);
                    ra3Var.k0(objO17);
                }
                x83 x83Var = (x83) objO17;
                boolean zH6 = ra3Var.h(xx0Var3);
                Object objO18 = ra3Var.O();
                if (zH6 || objO18 == lo8Var) {
                    final int i9 = 3;
                    objO18 = new z83() { // from class: rx0
                        @Override // defpackage.z83
                        public final Object n(Object obj) {
                            int i10 = i9;
                            mm7 mm7Var = mm7.a;
                            xx0 xx0Var4 = xx0Var3;
                            switch (i10) {
                                case 0:
                                    mt0 mt0Var = (mt0) obj;
                                    mt0Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, mt0Var, (rp1) null, 5));
                                    break;
                                case 1:
                                    am amVar = (am) obj;
                                    amVar.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, amVar, (rp1) null, 2));
                                    break;
                                case 2:
                                    g70 g70Var = (g70) obj;
                                    g70Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, g70Var, (rp1) null, 4));
                                    break;
                                case 3:
                                    xq7.I(xx0Var4, new fa(xx0Var4, ((Float) obj).floatValue(), null, 1));
                                    break;
                                case 4:
                                    vr4 vr4Var = (vr4) obj;
                                    vr4Var.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, vr4Var, (rp1) null, 6));
                                    break;
                                default:
                                    cm cmVar = (cm) obj;
                                    cmVar.getClass();
                                    xq7.I(xx0Var4, new ou0(xx0Var4, cmVar, (rp1) null, 3));
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    ra3Var.k0(objO18);
                }
                l5a.a(fFloatValue, x83Var, (z83) objO18, ra3Var, 48);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-887999919);
                ra3Var.p(false);
            }
            q05Var2 = q05Var;
            xx0Var2 = xx0Var3;
            g69.b(i29.c(436312585, new g7(sd6Var, q05Var2, oy4VarC, oy4VarC2, xx0Var2, oy4VarC3), ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            xx0Var2 = xx0Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, xx0Var2, q05Var2, 3);
        }
    }

    public static final void b(boolean z, lu4 lu4Var, long j, boolean z2, float f, ra3 ra3Var, int i) {
        lu4 lu4Var2;
        ra3 ra3Var2;
        float f2;
        Object objU;
        ra3Var.c0(1367737621);
        int i2 = i | (ra3Var.g(z) ? 4 : 2) | (ra3Var.e(j) ? 256 : 128) | (ra3Var.g(z2) ? 2048 : 1024) | 24576;
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            float fB = xu9.b(0.4f, 0.0f, 1.0f);
            lv3 lv3VarD = q5a.d("gradient_visualizer", ra3Var, 0);
            int i3 = z2 ? 6000 : 3500;
            ns1 ns1Var = nm2.a;
            lj7 lj7VarF = u2a.f(i3, 0, ns1Var, 2);
            c46 c46Var = c46.V;
            jv3 jv3VarA = q5a.a(lv3VarD, -1.0f, 1.0f, u2a.b(lj7VarF, c46Var, 0L, 4), "shift1", ra3Var, 29064, 0);
            jv3 jv3VarA2 = q5a.a(lv3VarD, 1.0f, -1.0f, u2a.b(u2a.f(z2 ? 7000 : 4500, 0, ns1Var, 2), c46Var, 0L, 4), "shift2", ra3Var, 28728, 0);
            jv3 jv3VarA3 = q5a.a(lv3VarD, -0.5f, 0.5f, u2a.b(u2a.f(z2 ? 8000 : 5000, 0, nm2.d, 2), c46Var, 0L, 4), "shift3", ra3Var, 29064, 0);
            jv3 jv3VarA4 = q5a.a(lv3VarD, 0.92f, 1.08f, u2a.b(u2a.f(z2 ? 5000 : 3000, 0, ns1Var, 2), c46Var, 0L, 4), "shimmer", ra3Var, 29112, 0);
            fi7 fi7VarN = lu9.n(Boolean.valueOf(z), "playing", ra3Var, (i2 & 14) | 48, 0);
            p00 p00Var = fi7VarN.a;
            boolean zH = fi7VarN.h();
            lo8 lo8Var = wk1.a;
            if (zH) {
                ra3Var.a0(1666827533);
                ra3Var.p(false);
                objU = p00Var.u();
            } else {
                ra3Var.a0(1666573488);
                boolean zF = ra3Var.f(fi7VarN);
                objU = ra3Var.O();
                if (zF || objU == lo8Var) {
                    dw6 dw6VarD = x4a.d();
                    z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
                    dw6 dw6VarE = x4a.e(dw6VarD);
                    try {
                        Object objU2 = p00Var.u();
                        x4a.g(dw6VarD, dw6VarE, z83VarE);
                        ra3Var.k0(objU2);
                        objU = objU2;
                    } catch (Throwable th) {
                        x4a.g(dw6VarD, dw6VarE, z83VarE);
                        throw th;
                    }
                }
                ra3Var.p(false);
            }
            boolean zBooleanValue = ((Boolean) objU).booleanValue();
            ra3Var.a0(969352841);
            float f3 = zBooleanValue ? 1.0f : 0.0f;
            ra3Var.p(false);
            Float fValueOf = Float.valueOf(f3);
            boolean zF2 = ra3Var.f(fi7VarN);
            Object objO = ra3Var.O();
            if (zF2 || objO == lo8Var) {
                objO = a5a.e(new ma1(fi7VarN, 28));
                ra3Var.k0(objO);
            }
            boolean zBooleanValue2 = ((Boolean) ((qz6) objO).getValue()).booleanValue();
            ra3Var.a0(969352841);
            float f4 = zBooleanValue2 ? 1.0f : 0.0f;
            ra3Var.p(false);
            Float fValueOf2 = Float.valueOf(f4);
            boolean zF3 = ra3Var.f(fi7VarN);
            Object objO2 = ra3Var.O();
            if (zF3 || objO2 == lo8Var) {
                objO2 = a5a.e(new ma1(fi7VarN, 29));
                ra3Var.k0(objO2);
            }
            ((bi7) ((qz6) objO2).getValue()).getClass();
            ra3Var.a0(561566692);
            lj7 lj7VarF2 = u2a.f(500, 0, ns1Var, 2);
            ra3Var.p(false);
            di7 di7VarL = lu9.l(fi7VarN, fValueOf, fValueOf2, lj7VarF2, hv9.a, ra3Var, 196608);
            ra3Var2 = ra3Var;
            boolean zF4 = ra3Var2.f(di7VarL) | ra3Var2.c(fB) | ra3Var2.f(jv3VarA4) | ((i2 & 896) == 256) | ra3Var2.f(jv3VarA) | ra3Var2.f(jv3VarA2) | ra3Var2.f(jv3VarA3);
            Object objO3 = ra3Var2.O();
            if (zF4 || objO3 == lo8Var) {
                dn0 dn0Var = new dn0(fB, j, di7VarL, jv3VarA4, jv3VarA, jv3VarA2, jv3VarA3);
                ra3Var2.k0(dn0Var);
                objO3 = dn0Var;
            }
            lu4Var2 = lu4Var;
            naa.a(lu4Var2, (z83) objO3, ra3Var2, 6);
            f2 = 0.4f;
        } else {
            lu4Var2 = lu4Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
            f2 = f;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new oe7(z, lu4Var2, j, z2, f2, i, 1);
        }
    }

    public static final long c(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) - Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) - Float.intBitsToFloat((int) (j & 4294967295L));
        float fSqrt = (float) Math.sqrt((fIntBitsToFloat2 * fIntBitsToFloat2) + (fIntBitsToFloat * fIntBitsToFloat));
        if (fSqrt < 1.0f) {
            fSqrt = 1.0f;
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat / fSqrt)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 / fSqrt)) & 4294967295L);
    }

    public static final void d(lj2 lj2Var, long j, qz6 qz6Var, qz6 qz6Var2, long j2, float f, float f2) {
        float fFloatValue = ((Number) qz6Var.getValue()).floatValue();
        lj2.R(lj2Var, new lz5(qz8.l(new ef1(ef1.b(((Number) qz6Var2.getValue()).floatValue() * fFloatValue * f2 * 1.0f, j)), new ef1(ef1.b(((Number) qz6Var.getValue()).floatValue() * f2 * 0.42f * 1.0f, j)), new ef1(ef1.i)), null, j2, f), f, j2, 12, 56);
    }

    public static final float e(long j, long j2, float f) {
        return xu9.b(1.0f - (p95.d(p95.g(j, j2)) / f), 0.0f, 1.0f);
    }

    public static final kt3 f() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.LocationOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(8.13f, 2.0f, 5.0f, 5.13f, 5.0f, 9.0f);
        bj5VarI.e(0.0f, 5.25f, 7.0f, 13.0f, 7.0f, 13.0f);
        bj5VarI.m(7.0f, -7.75f, 7.0f, -13.0f);
        bj5VarI.e(0.0f, -3.87f, -3.13f, -7.0f, -7.0f, -7.0f);
        bj5VarI.c();
        bj5VarI.j(7.0f, 9.0f);
        bj5VarI.e(0.0f, -2.76f, 2.24f, -5.0f, 5.0f, -5.0f);
        bj5VarI.m(5.0f, 2.24f, 5.0f, 5.0f);
        bj5VarI.e(0.0f, 2.88f, -2.88f, 7.19f, -5.0f, 9.88f);
        bj5VarI.d(9.92f, 16.21f, 7.0f, 11.85f, 7.0f, 9.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(12.0f, 9.0f));
        arrayList.add(new tj5(-2.5f, 0.0f));
        arrayList.add(new pj5(2.5f, 2.5f, 0.0f, true, true, 5.0f, 0.0f));
        arrayList.add(new pj5(2.5f, 2.5f, 0.0f, true, true, -5.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
