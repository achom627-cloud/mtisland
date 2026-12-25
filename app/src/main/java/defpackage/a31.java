package defpackage;

import android.os.Build;
import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a31 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ x6 V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ a31(oy4 oy4Var, x6 x6Var) {
        this.U = 5;
        this.W = oy4Var;
        this.V = x6Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        int i2 = 8;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        oy4 oy4Var = this.W;
        x6 x6Var = this.V;
        int i3 = 16;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    er3 er3Var = ((y31) oy4Var.getValue()).a.M;
                    er3 er3Var2 = o58.o().M;
                    boolean zH = ra3Var.h(x6Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == lo8Var) {
                        objO = new b31(x6Var, i2);
                        ra3Var.k0(objO);
                    }
                    z83 z83Var = (z83) objO;
                    boolean zH2 = ra3Var.h(x6Var);
                    Object objO2 = ra3Var.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new b31(x6Var, 9);
                        ra3Var.k0(objO2);
                    }
                    a3a.a(R.string.capsule_shape, er3Var, er3Var2, z83Var, (z83) objO2, false, ra3Var, 1572870, 0);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    Object objO3 = ra3Var2.O();
                    if (objO3 == lo8Var) {
                        objO3 = new eh6(R.string.add_player_album_cover_effect, 0, R.string.add_player_album_cover_effect, qz8.l(new dh6(0, R.drawable.ic_effect2_default, Integer.valueOf(R.string.effect_default), 8), new dh6(1, R.drawable.ic_effect2_glass, Integer.valueOf(R.string.effect_glass), 8), new dh6(2, R.drawable.ic_effect2_light_glass, Integer.valueOf(R.string.effect_light_glass), 8), new dh6(3, R.drawable.ic_effect2_color_shift, Integer.valueOf(R.string.effect_color_shift), 8), new dh6(4, R.drawable.ic_effect2_hologram, Integer.valueOf(R.string.effect_hologram), 8), new dh6(5, R.drawable.ic_effect2_sprinkles, Integer.valueOf(R.string.effect_sprinkles), 8), new dh6(6, R.drawable.ic_effect2_dither, Integer.valueOf(R.string.effect_dither), 8), new dh6(7, R.drawable.ic_effect2_pixelate, Integer.valueOf(R.string.effect_pixelate), 8), new dh6(8, R.drawable.ic_effect2_glow, Integer.valueOf(R.string.effect_glow), 8), new dh6(9, R.drawable.ic_effect2_vice, Integer.valueOf(R.string.effect_vice), 8)));
                        ra3Var2.k0(objO3);
                    }
                    eh6 eh6Var = (eh6) objO3;
                    int iOrdinal = ((y31) oy4Var.getValue()).a.h0.ordinal();
                    boolean zH3 = ra3Var2.h(x6Var);
                    Object objO4 = ra3Var2.O();
                    if (zH3 || objO4 == lo8Var) {
                        objO4 = new b31(x6Var, 22);
                        ra3Var2.k0(objO4);
                    }
                    g58.b(eh6Var, iOrdinal, (z83) objO4, ra3Var2, 8);
                }
                break;
            case 2:
                ra3 ra3Var3 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var3.R(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ra3Var3.U();
                } else {
                    boolean zG = ra3Var3.g(((y31) oy4Var.getValue()).a.p0) | ra3Var3.g(((y31) oy4Var.getValue()).a.t0) | ra3Var3.g(((y31) oy4Var.getValue()).a.u0);
                    Object objO5 = ra3Var3.O();
                    if (zG || objO5 == lo8Var) {
                        pd4 pd4VarG = qz8.g();
                        pd4VarG.add(new tm7(R.string.player_rotate_cover, -1, ((y31) oy4Var.getValue()).a.u0, o58.o().u0, true, new b31(x6Var, i3)));
                        pd4VarG.add(new tm7(R.string.player_flip_cover, -1, ((y31) oy4Var.getValue()).a.t0, o58.o().t0, true, new b31(x6Var, 17)));
                        pd4VarG.add(new tm7(R.string.player_show_application_icon, -1, ((y31) oy4Var.getValue()).a.p0, o58.o().p0, true, new b31(x6Var, 18)));
                        objO5 = qz8.f(pd4VarG);
                        ra3Var3.k0(objO5);
                    }
                    List list = (List) objO5;
                    boolean zH4 = ra3Var3.h(x6Var);
                    Object objO6 = ra3Var3.O();
                    if (zH4 || objO6 == lo8Var) {
                        objO6 = new w21(x6Var, 9);
                        ra3Var3.k0(objO6);
                    }
                    k58.e(R.string.title_other, (x83) objO6, list, ra3Var3, 0);
                }
                break;
            case 3:
                ra3 ra3Var4 = (ra3) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    ra3Var4.U();
                } else {
                    Object objO7 = ra3Var4.O();
                    if (objO7 == lo8Var) {
                        objO7 = new eh6(R.string.player_buttons_effect, 0, R.string.player_buttons_effect, qz8.l(new dh6(0, R.drawable.ic_effect2_default, Integer.valueOf(R.string.effect_default), 8), new dh6(1, R.drawable.ic_effect2_glass, Integer.valueOf(R.string.effect_glass), 8), new dh6(2, R.drawable.ic_effect2_light_glass, Integer.valueOf(R.string.effect_light_glass), 8), new dh6(3, R.drawable.ic_effect2_color_shift, Integer.valueOf(R.string.effect_color_shift), 8), new dh6(4, R.drawable.ic_effect2_hologram, Integer.valueOf(R.string.effect_hologram), 8), new dh6(5, R.drawable.ic_effect2_sprinkles, Integer.valueOf(R.string.effect_sprinkles), 8), new dh6(6, R.drawable.ic_effect2_dither, Integer.valueOf(R.string.effect_dither), 8), new dh6(7, R.drawable.ic_effect2_pixelate, Integer.valueOf(R.string.effect_pixelate), 8), new dh6(8, R.drawable.ic_effect2_glow, Integer.valueOf(R.string.effect_glow), 8), new dh6(9, R.drawable.ic_effect2_vice, Integer.valueOf(R.string.effect_vice), 8)));
                        ra3Var4.k0(objO7);
                    }
                    eh6 eh6Var2 = (eh6) objO7;
                    int iOrdinal2 = ((y31) oy4Var.getValue()).a.m0.ordinal();
                    boolean zH5 = ra3Var4.h(x6Var);
                    Object objO8 = ra3Var4.O();
                    if (zH5 || objO8 == lo8Var) {
                        objO8 = new b31(x6Var, 23);
                        ra3Var4.k0(objO8);
                    }
                    g58.b(eh6Var2, iOrdinal2, (z83) objO8, ra3Var4, 8);
                }
                break;
            case 4:
                ra3 ra3Var5 = (ra3) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var5.R(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    ra3Var5.U();
                } else {
                    fp5 fp5Var = ((y31) oy4Var.getValue()).a.c1;
                    boolean zH6 = ra3Var5.h(x6Var);
                    Object objO9 = ra3Var5.O();
                    if (zH6 || objO9 == lo8Var) {
                        objO9 = new b31(x6Var, 10);
                        ra3Var5.k0(objO9);
                    }
                    we9.a(fp5Var, (z83) objO9, ra3Var5, 0);
                }
                break;
            case 5:
                ra3 ra3Var6 = (ra3) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var6.R(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    ra3Var6.U();
                } else {
                    boolean zG2 = ra3Var6.g(((y31) oy4Var.getValue()).a.O0);
                    Object objO10 = ra3Var6.O();
                    if (zG2 || objO10 == lo8Var) {
                        pd4 pd4VarG2 = qz8.g();
                        pd4VarG2.add(new tm7(R.string.player_capsule_show_slider, R.string.player_capsule_show_slider_description, ((y31) oy4Var.getValue()).a.O0, o58.o().O0, true, new b31(x6Var, 15)));
                        objO10 = qz8.f(pd4VarG2);
                        ra3Var6.k0(objO10);
                    }
                    List list2 = (List) objO10;
                    boolean zF = ra3Var6.f(oy4Var) | ra3Var6.h(x6Var);
                    Object objO11 = ra3Var6.O();
                    if (zF || objO11 == lo8Var) {
                        objO11 = new e31(x6Var, oy4Var, 1);
                        ra3Var6.k0(objO11);
                    }
                    k58.e(R.string.add_slider_vibration_behaviour, (x83) objO11, list2, ra3Var6, 0);
                }
                break;
            case 6:
                ra3 ra3Var7 = (ra3) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var7.R(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    ra3Var7.U();
                } else {
                    lu4 lu4VarP = nt6.p(nt6.c(iu4.b, 1.0f), 3);
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var7, 0);
                    int iHashCode = Long.hashCode(ra3Var7.T);
                    qk5 qk5VarL = ra3Var7.l();
                    lu4 lu4VarD = x29.d(ra3Var7, lu4VarP);
                    qk1.h.getClass();
                    ra3Var7.e0();
                    if (ra3Var7.S) {
                        ra3Var7.k(u64.M0);
                    } else {
                        ra3Var7.n0();
                    }
                    t58.e(m7a.a0, ra3Var7, hh1VarA);
                    t58.e(m7a.Z, ra3Var7, qk5VarL);
                    t58.e(m7a.b0, ra3Var7, Integer.valueOf(iHashCode));
                    t58.d(ra3Var7);
                    t58.e(m7a.Y, ra3Var7, lu4VarD);
                    float f = ((y31) oy4Var.getValue()).a.n0;
                    float f2 = o58.o().n0;
                    boolean zH7 = ra3Var7.h(x6Var);
                    Object objO12 = ra3Var7.O();
                    if (zH7 || objO12 == lo8Var) {
                        objO12 = new b31(x6Var, 19);
                        ra3Var7.k0(objO12);
                    }
                    e0a.d(null, R.string.card_background_cover_alpha, f, f2, 0.0f, 1.0f, 0.1f, null, (z83) objO12, ra3Var7, 1794048, 129);
                    float f3 = ((y31) oy4Var.getValue()).a.o0;
                    float f4 = o58.o().o0;
                    boolean zH8 = ra3Var7.h(x6Var);
                    Object objO13 = ra3Var7.O();
                    if (zH8 || objO13 == lo8Var) {
                        objO13 = new b31(x6Var, 20);
                        ra3Var7.k0(objO13);
                    }
                    e0a.d(null, R.string.card_background_cover_blur, f3, f4, 0.0f, 1.0f, 0.1f, null, (z83) objO13, ra3Var7, 1794048, 129);
                    if (Build.VERSION.SDK_INT >= 33) {
                        ra3Var7.a0(1171533424);
                        Object objO14 = ra3Var7.O();
                        if (objO14 == lo8Var) {
                            g77 g77Var = k21.h1;
                            objO14 = new eh6(R.string.player_background_effect, v90.a().l0.ordinal(), R.string.player_background_effect, qz8.l(new dh6(0, R.drawable.ic_effect2_default, Integer.valueOf(R.string.effect_default), 8), new dh6(4, R.drawable.ic_effect2_hologram, Integer.valueOf(R.string.effect_hologram), 8), new dh6(5, R.drawable.ic_effect2_sprinkles, Integer.valueOf(R.string.effect_sprinkles), 8), new dh6(6, R.drawable.ic_effect2_dither, Integer.valueOf(R.string.effect_dither), 8), new dh6(7, R.drawable.ic_effect2_pixelate, Integer.valueOf(R.string.effect_pixelate), 8), new dh6(8, R.drawable.ic_effect2_glow, Integer.valueOf(R.string.effect_glow), 8), new dh6(9, R.drawable.ic_effect2_vice, Integer.valueOf(R.string.effect_vice), 8)));
                            ra3Var7.k0(objO14);
                        }
                        eh6 eh6Var3 = (eh6) objO14;
                        int iOrdinal3 = ((y31) oy4Var.getValue()).a.l0.ordinal();
                        boolean zH9 = ra3Var7.h(x6Var);
                        Object objO15 = ra3Var7.O();
                        if (zH9 || objO15 == lo8Var) {
                            objO15 = new b31(x6Var, 21);
                            ra3Var7.k0(objO15);
                        }
                        g58.b(eh6Var3, iOrdinal3, (z83) objO15, ra3Var7, 8);
                        ra3Var7.p(false);
                    } else {
                        ra3Var7.a0(1171889955);
                        ra3Var7.p(false);
                    }
                    ra3Var7.p(true);
                }
                break;
            default:
                ra3 ra3Var8 = (ra3) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((nl) obj).getClass();
                if (!ra3Var8.R(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    ra3Var8.U();
                } else {
                    boolean zD = ra3Var8.d(((y31) oy4Var.getValue()).a.S0.ordinal()) | ra3Var8.g(m69.c(((y31) oy4Var.getValue()).a)) | ra3Var8.g(((y31) oy4Var.getValue()).a.r0) | ra3Var8.g(((y31) oy4Var.getValue()).a.q0);
                    Object objO16 = ra3Var8.O();
                    if (zD || objO16 == lo8Var) {
                        objO16 = qz8.l(new tm7(R.string.player_show_app_name, -1, ((y31) oy4Var.getValue()).a.q0, o58.o().q0, ((y31) oy4Var.getValue()).a.S0 == xo5.U, new b31(x6Var, 11)), new tm7(R.string.player_show_equalizer_animation, -1, ((y31) oy4Var.getValue()).a.r0, o58.o().r0, ((y31) oy4Var.getValue()).a.S0 == xo5.V && m69.c(((y31) oy4Var.getValue()).a), new b31(x6Var, 12)));
                        ra3Var8.k0(objO16);
                    }
                    List list3 = (List) objO16;
                    boolean zH10 = ra3Var8.h(x6Var);
                    Object objO17 = ra3Var8.O();
                    if (zH10 || objO17 == lo8Var) {
                        objO17 = new w21(x6Var, i2);
                        ra3Var8.k0(objO17);
                    }
                    k58.e(R.string.title_other, (x83) objO17, list3, ra3Var8, 0);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ a31(x6 x6Var, oy4 oy4Var, int i) {
        this.U = i;
        this.V = x6Var;
        this.W = oy4Var;
    }
}
