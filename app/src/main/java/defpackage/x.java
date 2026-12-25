package defpackage;

import android.appwidget.AppWidgetHostView;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.CancellationSignal;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ x(t41 t41Var, x31 x31Var) {
        this.U = 23;
        this.V = x31Var;
    }

    private final Object a(Object obj) throws Exception {
        k21 k21Var;
        x31 x31Var = (x31) this.V;
        l96 l96Var = (l96) obj;
        l96Var.getClass();
        s96 s96VarR0 = l96Var.r0("SELECT * FROM carditem WHERE type=? AND card_is_dynamic = true");
        try {
            s96VarR0.s(t41.i(x31Var), 1);
            int iE = hz9.e(s96VarR0, "card_id");
            int iE2 = hz9.e(s96VarR0, "position");
            int iE3 = hz9.e(s96VarR0, "type");
            int iE4 = hz9.e(s96VarR0, "gesture");
            int iE5 = hz9.e(s96VarR0, "slider_type");
            int iE6 = hz9.e(s96VarR0, "slider_toggle_type");
            int iE7 = hz9.e(s96VarR0, "slider_dynamic_animation");
            int iE8 = hz9.e(s96VarR0, "slider_ui_type");
            int iE9 = hz9.e(s96VarR0, "slider_hide_card_duration");
            int iE10 = hz9.e(s96VarR0, "slider_track_color_combination");
            int iE11 = hz9.e(s96VarR0, "slider_color_combination_id");
            int iE12 = hz9.e(s96VarR0, "slider_color_is_default");
            int iE13 = hz9.e(s96VarR0, "toggle_color_combination_id");
            int iE14 = hz9.e(s96VarR0, "toggle_color_is_default");
            int iE15 = hz9.e(s96VarR0, "shortcuts_icon_type");
            int iE16 = hz9.e(s96VarR0, "shortcuts_scale");
            int iE17 = hz9.e(s96VarR0, "shortcuts_shape_type");
            int iE18 = hz9.e(s96VarR0, "shortcuts_color_combination_id");
            int iE19 = hz9.e(s96VarR0, "shortcuts_color_is_default");
            int iE20 = hz9.e(s96VarR0, "shortcuts_collapse_on_click");
            int iE21 = hz9.e(s96VarR0, "player_color_combination_id");
            int iE22 = hz9.e(s96VarR0, "player_color_is_default");
            int iE23 = hz9.e(s96VarR0, "player_disable_duration");
            int iE24 = hz9.e(s96VarR0, "player_card_disable_duration");
            int iE25 = hz9.e(s96VarR0, "player_hide_when_paused");
            int iE26 = hz9.e(s96VarR0, "player_dynamic_animation");
            int iE27 = hz9.e(s96VarR0, "player_use_cover_colors");
            int iE28 = hz9.e(s96VarR0, "player_thinner_cover_border");
            int iE29 = hz9.e(s96VarR0, "player_show_equalizer");
            int iE30 = hz9.e(s96VarR0, "player_app_indicator_type");
            int iE31 = hz9.e(s96VarR0, "barcode_type");
            int iE32 = hz9.e(s96VarR0, "barcode_flip_barcode");
            int iE33 = hz9.e(s96VarR0, "barcode_barcode");
            int iE34 = hz9.e(s96VarR0, "barcode_label");
            int iE35 = hz9.e(s96VarR0, "barcode_color_combination_id");
            int iE36 = hz9.e(s96VarR0, "barcode_color_is_default");
            int iE37 = hz9.e(s96VarR0, "card_is_enabled");
            int iE38 = hz9.e(s96VarR0, "card_is_dynamic");
            int iE39 = hz9.e(s96VarR0, "card_left_shape");
            int iE40 = hz9.e(s96VarR0, "card_right_shape");
            int iE41 = hz9.e(s96VarR0, "progress_icon_color_combination_id");
            int iE42 = hz9.e(s96VarR0, "progress_icon_color_is_default");
            int iE43 = hz9.e(s96VarR0, "progress_progress_color_combination_id");
            int iE44 = hz9.e(s96VarR0, "progress_track_color_combination_id");
            int iE45 = hz9.e(s96VarR0, "progress_icon_type");
            int iE46 = hz9.e(s96VarR0, "slider_hide_volume");
            int iE47 = hz9.e(s96VarR0, "charge_indicator_color_combination_one_id");
            int iE48 = hz9.e(s96VarR0, "charge_indicator_color_combination_two_id");
            int iE49 = hz9.e(s96VarR0, "charge_indicator_color_combination_button_id");
            int iE50 = hz9.e(s96VarR0, "charge_indicator_color_combination_button_is_default");
            int iE51 = hz9.e(s96VarR0, "timer_color_combination_time_id");
            int iE52 = hz9.e(s96VarR0, "timer_color_combination_one_id");
            int iE53 = hz9.e(s96VarR0, "timer_color_combination_one_is_default");
            int iE54 = hz9.e(s96VarR0, "timer_color_combination_two_id");
            int iE55 = hz9.e(s96VarR0, "timer_color_combination_two_is_default");
            int iE56 = hz9.e(s96VarR0, "card_vibration_enabled");
            int iE57 = hz9.e(s96VarR0, "player_card_background_type");
            int iE58 = hz9.e(s96VarR0, "player_card_button_icons");
            int iE59 = hz9.e(s96VarR0, "player_card_button_style");
            int iE60 = hz9.e(s96VarR0, "player_card_cover_effect");
            int iE61 = hz9.e(s96VarR0, "player_card_text_effect");
            int iE62 = hz9.e(s96VarR0, "text_size");
            int iE63 = hz9.e(s96VarR0, "player_card_slider_effect");
            int iE64 = hz9.e(s96VarR0, "player_card_background_effect");
            int iE65 = hz9.e(s96VarR0, "player_card_buttons_effect");
            int iE66 = hz9.e(s96VarR0, "player_card_background_alpha");
            int iE67 = hz9.e(s96VarR0, "player_card_background_blur");
            int iE68 = hz9.e(s96VarR0, "player_card_cover_app_icon");
            int iE69 = hz9.e(s96VarR0, "player_card_app_name");
            int iE70 = hz9.e(s96VarR0, "player_card_equalizer_animation");
            int iE71 = hz9.e(s96VarR0, "player_capsule_right_icon_type");
            int iE72 = hz9.e(s96VarR0, "player_flip_cover");
            int iE73 = hz9.e(s96VarR0, "player_rotate_cover");
            int iE74 = hz9.e(s96VarR0, "player_cover_style");
            int iE75 = hz9.e(s96VarR0, "minimized_use_own_settings");
            int iE76 = hz9.e(s96VarR0, "minimized_left_day_color_id");
            int iE77 = hz9.e(s96VarR0, "minimized_left_day_color_is_default");
            int iE78 = hz9.e(s96VarR0, "minimized_left_night_color_id");
            int iE79 = hz9.e(s96VarR0, "minimized_left_night_color_is_default");
            int iE80 = hz9.e(s96VarR0, "minimized_right_day_color_id");
            int iE81 = hz9.e(s96VarR0, "minimized_right_day_color_is_default");
            int iE82 = hz9.e(s96VarR0, "minimized_right_night_color_id");
            int iE83 = hz9.e(s96VarR0, "minimized_right_night_color_is_default");
            int iE84 = hz9.e(s96VarR0, "minimized_left_shape");
            int iE85 = hz9.e(s96VarR0, "minimized_right_shape");
            int iE86 = hz9.e(s96VarR0, "minimized_left_icon_style");
            int iE87 = hz9.e(s96VarR0, "minimized_right_icon_style");
            int iE88 = hz9.e(s96VarR0, "minimized_left_content_id");
            int iE89 = hz9.e(s96VarR0, "minimized_right_content_id");
            int iE90 = hz9.e(s96VarR0, "card_theme");
            int iE91 = hz9.e(s96VarR0, "player_capsule_use_cover_colors");
            int iE92 = hz9.e(s96VarR0, "player_capsule_right_use_cover_colors");
            int iE93 = hz9.e(s96VarR0, "player_is_seekbar_enabled");
            int iE94 = hz9.e(s96VarR0, "charge_show_f");
            int iE95 = hz9.e(s96VarR0, "progress_right_content_id");
            int iE96 = hz9.e(s96VarR0, "is_start_position");
            int iE97 = hz9.e(s96VarR0, "player_mode");
            int iE98 = hz9.e(s96VarR0, "player_slider_type");
            int iE99 = hz9.e(s96VarR0, "minimized_left_effect");
            int iE100 = hz9.e(s96VarR0, "minimized_right_effect");
            int iE101 = hz9.e(s96VarR0, "card_button_style");
            int iE102 = hz9.e(s96VarR0, "minimized_left_anim_speed");
            int iE103 = hz9.e(s96VarR0, "minimized_right_anim_speed");
            int iE104 = hz9.e(s96VarR0, "minimized_left_icon_animation");
            int iE105 = hz9.e(s96VarR0, "minimized_right_icon_animation");
            int iE106 = hz9.e(s96VarR0, "card_design");
            int iE107 = hz9.e(s96VarR0, "player_slider_layout");
            int iE108 = hz9.e(s96VarR0, "shortcuts_icon_effect");
            int iE109 = hz9.e(s96VarR0, "slider_orientation");
            int iE110 = hz9.e(s96VarR0, "net_speed_threshold");
            int iE111 = hz9.e(s96VarR0, "net_speed_unit");
            if (s96VarR0.m0()) {
                k21Var = new k21(s96VarR0.getLong(iE), (int) s96VarR0.getLong(iE2), t41.j(s96VarR0.t(iE3)), t41.h(s96VarR0.t(iE4)), t41.S(s96VarR0.t(iE5)), t41.Q(s96VarR0.t(iE6)), ((int) s96VarR0.getLong(iE7)) != 0, t41.U(s96VarR0.t(iE8)), s96VarR0.getLong(iE9), s96VarR0.getLong(iE10), s96VarR0.getLong(iE11), ((int) s96VarR0.getLong(iE12)) != 0, s96VarR0.getLong(iE13), ((int) s96VarR0.getLong(iE14)) != 0, t41.w(s96VarR0.t(iE15)), (float) s96VarR0.getDouble(iE16), t41.s(s96VarR0.t(iE17)), s96VarR0.getLong(iE18), ((int) s96VarR0.getLong(iE19)) != 0, ((int) s96VarR0.getLong(iE20)) != 0, s96VarR0.getLong(iE21), ((int) s96VarR0.getLong(iE22)) != 0, t41.m(s96VarR0.t(iE23)), s96VarR0.getLong(iE24), ((int) s96VarR0.getLong(iE25)) != 0, ((int) s96VarR0.getLong(iE26)) != 0, ((int) s96VarR0.getLong(iE27)) != 0, ((int) s96VarR0.getLong(iE28)) != 0, ((int) s96VarR0.getLong(iE29)) != 0, t41.z(s96VarR0.t(iE30)), t41.b(s96VarR0.t(iE31)), ((int) s96VarR0.getLong(iE32)) != 0, s96VarR0.t(iE33), s96VarR0.t(iE34), s96VarR0.getLong(iE35), ((int) s96VarR0.getLong(iE36)) != 0, ((int) s96VarR0.getLong(iE37)) != 0, ((int) s96VarR0.getLong(iE38)) != 0, t41.s(s96VarR0.t(iE39)), t41.s(s96VarR0.t(iE40)), s96VarR0.getLong(iE41), ((int) s96VarR0.getLong(iE42)) != 0, s96VarR0.getLong(iE43), s96VarR0.getLong(iE44), t41.w(s96VarR0.t(iE45)), ((int) s96VarR0.getLong(iE46)) != 0, s96VarR0.getLong(iE47), s96VarR0.getLong(iE48), s96VarR0.getLong(iE49), ((int) s96VarR0.getLong(iE50)) != 0, s96VarR0.getLong(iE51), s96VarR0.getLong(iE52), ((int) s96VarR0.getLong(iE53)) != 0, s96VarR0.getLong(iE54), ((int) s96VarR0.getLong(iE55)) != 0, ((int) s96VarR0.getLong(iE56)) != 0, t41.B(s96VarR0.t(iE57)), t41.D(s96VarR0.t(iE58)), t41.F(s96VarR0.t(iE59)), t41.q(s96VarR0.t(iE60)), t41.q(s96VarR0.t(iE61)), (int) s96VarR0.getLong(iE62), t41.q(s96VarR0.t(iE63)), t41.q(s96VarR0.t(iE64)), t41.q(s96VarR0.t(iE65)), (float) s96VarR0.getDouble(iE66), (float) s96VarR0.getDouble(iE67), ((int) s96VarR0.getLong(iE68)) != 0, ((int) s96VarR0.getLong(iE69)) != 0, ((int) s96VarR0.getLong(iE70)) != 0, t41.I(s96VarR0.t(iE71)), ((int) s96VarR0.getLong(iE72)) != 0, ((int) s96VarR0.getLong(iE73)) != 0, t41.l(s96VarR0.t(iE74)), ((int) s96VarR0.getLong(iE75)) != 0, s96VarR0.getLong(iE76), ((int) s96VarR0.getLong(iE77)) != 0, s96VarR0.getLong(iE78), ((int) s96VarR0.getLong(iE79)) != 0, s96VarR0.getLong(iE80), ((int) s96VarR0.getLong(iE81)) != 0, s96VarR0.getLong(iE82), ((int) s96VarR0.getLong(iE83)) != 0, t41.s(s96VarR0.t(iE84)), t41.s(s96VarR0.t(iE85)), t41.u(s96VarR0.t(iE86)), t41.u(s96VarR0.t(iE87)), s96VarR0.getLong(iE88), s96VarR0.getLong(iE89), s96VarR0.getLong(iE90), ((int) s96VarR0.getLong(iE91)) != 0, ((int) s96VarR0.getLong(iE92)) != 0, ((int) s96VarR0.getLong(iE93)) != 0, ((int) s96VarR0.getLong(iE94)) != 0, s96VarR0.getLong(iE95), ((int) s96VarR0.getLong(iE96)) != 0, t41.H(s96VarR0.t(iE97)), t41.M(s96VarR0.t(iE98)), t41.q(s96VarR0.t(iE99)), t41.q(s96VarR0.t(iE100)), t41.d(s96VarR0.t(iE101)), (float) s96VarR0.getDouble(iE102), (float) s96VarR0.getDouble(iE103), t41.o(s96VarR0.t(iE104)), t41.o(s96VarR0.t(iE105)), t41.f(s96VarR0.t(iE106)), t41.K(s96VarR0.t(iE107)), t41.q(s96VarR0.t(iE108)), t41.O(s96VarR0.t(iE109)), (int) s96VarR0.getLong(iE110), t41.y(s96VarR0.t(iE111)));
            } else {
                k21Var = null;
            }
            return k21Var;
        } finally {
            s96VarR0.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:91:0x026d  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i;
        o40 o40Var;
        boolean z;
        yb ybVarA;
        int i2 = this.U;
        int i3 = 5;
        int i4 = 0;
        rp1 rp1Var = null;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.V;
        switch (i2) {
            case 0:
                return obj == ((y) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                rk5 rk5Var = (rk5) obj2;
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                StringBuilder sb = new StringBuilder();
                Object key = entry.getKey();
                sb.append(key == rk5Var ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry.getValue();
                sb.append(value != rk5Var ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 2:
                r5 r5Var = (r5) obj2;
                String str = (String) obj;
                str.getClass();
                xq7.I(r5Var, new p5(r5Var, str, null, 1));
                return mm7Var;
            case 3:
                z7 z7Var = (z7) obj2;
                z7Var.k0.k((n97) obj, d39.b(z7Var, id.b));
                return mm7Var;
            case 4:
                v64 v64Var = (v64) obj2;
                t9 t9Var = (t9) obj;
                if (t9Var.Z() != Integer.MAX_VALUE) {
                    if (t9Var.a().b) {
                        t9Var.t();
                    }
                    for (Map.Entry entry2 : t9Var.a().i.entrySet()) {
                        v64Var.a((p9) entry2.getKey(), ((Number) entry2.getValue()).intValue(), t9Var.r());
                    }
                    z35 z35Var = t9Var.r().q0;
                    z35Var.getClass();
                    while (!z35Var.equals(v64Var.a.r())) {
                        for (p9 p9Var : v64Var.b(z35Var).keySet()) {
                            v64Var.a(p9Var, v64Var.c(z35Var, p9Var), z35Var);
                        }
                        z35Var = z35Var.q0;
                        z35Var.getClass();
                    }
                }
                return mm7Var;
            case 5:
                return Boolean.valueOf(((b53) obj).f1(((v33) obj2).a));
            case 6:
                yg4 yg4Var = (yg4) obj;
                uc ucVar = ((nc) obj2).j0;
                if (ucVar.getInsetsListener().Z.a() > 0) {
                    lx4 lx4Var = gz7.a;
                    yg4Var.U = true;
                    ah4 ah4Var = yg4Var.X;
                    c64 c64VarC0 = ah4Var.C0();
                    if (lx3.b(yg4Var.V, 9223372034707292159L)) {
                        yg4Var.V = h6a.e(c64VarC0.c(0L));
                        yg4Var.W = c64VarC0.S();
                    }
                    ah4Var.L0().A0.b();
                    long jS = c64VarC0.S();
                    hy4 hy4Var = ucVar.getInsetsListener().Y;
                    int i5 = (int) (jS >> 32);
                    int i6 = (int) (jS & 4294967295L);
                    for (ez7 ez7Var : gz7.b) {
                        Object objG = hy4Var.g(ez7Var);
                        objG.getClass();
                        tz7 tz7Var = (tz7) objG;
                        gz7.a(yg4Var, ((fz7) ez7Var).c, tz7Var.h, i5, i6);
                        if (((Boolean) tz7Var.b.getValue()).booleanValue()) {
                            gz7.a(yg4Var, tz7Var.f, tz7Var.j, i5, i6);
                            gz7.a(yg4Var, tz7Var.g, tz7Var.k, i5, i6);
                        }
                        gz7.a(yg4Var, ((fz7) ez7Var).d, tz7Var.i, i5, i6);
                    }
                    yx4 yx4Var = ucVar.getInsetsListener().a0;
                    if (yx4Var.j()) {
                        tw6 tw6Var = ucVar.getInsetsListener().b0;
                        Object[] objArr = yx4Var.a;
                        int i7 = yx4Var.b;
                        for (int i8 = 0; i8 < i7; i8++) {
                            oy4 oy4Var = (oy4) objArr[i8];
                            cw3 cw3Var = (cw3) tw6Var.get(i8);
                            Rect rect = (Rect) oy4Var.getValue();
                            yg4Var.a(cw3Var.b(), rect.left);
                            yg4Var.a(cw3Var.d(), rect.top);
                            yg4Var.a(cw3Var.c(), rect.right);
                            yg4Var.a(cw3Var.a(), rect.bottom);
                        }
                    }
                }
                return mm7Var;
            case 7:
                return Boolean.valueOf(((jx3) obj2).a(((sk6) obj).f));
            case 8:
                return Boolean.valueOf(c2a.f((sk6) obj, (Resources) obj2));
            case 9:
                ((zk6) obj).b(jk6.a, new ik6(ai3.U, ((u95) obj2).a(), hk6.V, true));
                return mm7Var;
            case 10:
                ((u64) obj2).a0((dc2) obj);
                return mm7Var;
            case 11:
                k00 k00Var = (k00) obj2;
                f00 f00Var = (f00) obj;
                f00Var.getClass();
                xq7.I(k00Var, new o(k00Var, f00Var, null, 13));
                return mm7Var;
            case 12:
                bu5 bu5Var = (bu5) obj2;
                ((Context) obj).getClass();
                return bu5Var;
            case 13:
                return new j4(6, (b20) obj2);
            case 14:
                return new j4(7, (xg7) obj2);
            case 15:
                u50 u50Var = (u50) obj2;
                oc0 oc0Var = (oc0) obj;
                int i9 = 16;
                if (oc0Var.b() * u50Var.l0 < 0.0f || ht6.d(oc0Var.U.d()) <= 0.0f) {
                    return oc0Var.a(new zl(i9));
                }
                final float fMin = Math.min(ch2.b(u50Var.l0, 0.0f) ? 1.0f : (float) Math.ceil(oc0Var.b() * u50Var.l0), (float) Math.ceil(ht6.d(oc0Var.U.d()) / 2.0f));
                final float f = fMin / 2.0f;
                final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
                final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (oc0Var.U.d() >> 32)) - fMin)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (oc0Var.U.d() & 4294967295L)) - fMin)) & 4294967295L);
                float f2 = fMin * 2.0f;
                boolean z2 = f2 > ht6.d(oc0Var.U.d());
                c89 c89VarA = u50Var.n0.a(oc0Var.U.d(), oc0Var.U.getLayoutDirection(), oc0Var);
                if (!(c89VarA instanceof ce5)) {
                    if (!(c89VarA instanceof ee5)) {
                        boolean z3 = z2;
                        if (!(c89VarA instanceof de5)) {
                            ev2.m();
                            return null;
                        }
                        ex6 ex6Var = u50Var.m0;
                        long j = z3 ? 0L : jFloatToRawIntBits;
                        if (z3) {
                            jFloatToRawIntBits2 = oc0Var.U.d();
                        }
                        return oc0Var.a(new r50(ex6Var, j, jFloatToRawIntBits2, z3 ? vz2.a : new a37(fMin, 0.0f, 0, 0, 30), 0));
                    }
                    final ex6 ex6Var2 = u50Var.m0;
                    p86 p86Var = ((ee5) c89VarA).a;
                    if (py9.g(p86Var)) {
                        final long j2 = p86Var.e;
                        final a37 a37Var = new a37(fMin, 0.0f, 0, 0, 30);
                        final boolean z4 = z2;
                        return oc0Var.a(new z83() { // from class: s50
                            @Override // defpackage.z83
                            public final Object n(Object obj3) throws Throwable {
                                long j3;
                                w64 w64Var = (w64) obj3;
                                w64Var.a();
                                cm0 cm0Var = w64Var.U;
                                boolean z5 = z4;
                                x80 x80Var = ex6Var2;
                                long j4 = j2;
                                if (z5) {
                                    lj2.K0(w64Var, x80Var, 0L, 0L, j4, null, 246);
                                } else {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
                                    float f3 = f;
                                    if (fIntBitsToFloat < f3) {
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cm0Var.d() >> 32));
                                        float f4 = fMin;
                                        float f5 = fIntBitsToFloat2 - f4;
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L)) - f4;
                                        ic1 ic1Var = cm0Var.V;
                                        long jY = ic1Var.y();
                                        ic1Var.q().m();
                                        try {
                                            ((i36) ic1Var.V).F(f4, f4, f5, fIntBitsToFloat3, 0);
                                            j3 = jY;
                                            try {
                                                lj2.K0(w64Var, x80Var, 0L, 0L, j4, null, 246);
                                                uq1.r(ic1Var, j3);
                                            } catch (Throwable th) {
                                                th = th;
                                                uq1.r(ic1Var, j3);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j3 = jY;
                                        }
                                    } else {
                                        lj2.K0(w64Var, x80Var, jFloatToRawIntBits, jFloatToRawIntBits2, s27.f(f3, j4), a37Var, 208);
                                    }
                                }
                                return mm7.a;
                            }
                        });
                    }
                    boolean z5 = z2;
                    if (u50Var.k0 == null) {
                        u50Var.k0 = new q50();
                    }
                    q50 q50Var = u50Var.k0;
                    q50Var.getClass();
                    zf zfVarA = q50Var.d;
                    if (zfVarA == null) {
                        zfVarA = bg.a();
                        q50Var.d = zfVarA;
                    }
                    zfVarA.k();
                    zf.c(zfVarA, p86Var);
                    if (!z5) {
                        zf zfVarA2 = bg.a();
                        zf.c(zfVarA2, new p86(fMin, fMin, p86Var.b() - fMin, p86Var.a() - fMin, s27.f(fMin, p86Var.e), s27.f(fMin, p86Var.f), s27.f(fMin, p86Var.g), s27.f(fMin, p86Var.h)));
                        zfVarA.j(zfVarA, zfVarA2, 0);
                    }
                    return oc0Var.a(new n(15, zfVarA, ex6Var2));
                }
                ex6 ex6Var3 = u50Var.m0;
                ce5 ce5Var = (ce5) c89VarA;
                zf zfVar = ce5Var.a;
                if (z2) {
                    return oc0Var.a(new n(i9, ce5Var, ex6Var3));
                }
                if (ex6Var3 != null) {
                    o40Var = new o40(5, ef1.b(1.0f, ex6Var3.a));
                    i = 1;
                } else {
                    i = 0;
                    o40Var = null;
                }
                x16 x16VarG = zfVar.g();
                float f3 = x16VarG.b;
                float f4 = x16VarG.a;
                if (u50Var.k0 == null) {
                    u50Var.k0 = new q50();
                }
                q50 q50Var2 = u50Var.k0;
                q50Var2.getClass();
                zf zfVarA3 = q50Var2.d;
                if (zfVarA3 == null) {
                    zfVarA3 = bg.a();
                    q50Var2.d = zfVarA3;
                }
                zfVarA3.k();
                zf.b(zfVarA3, x16VarG);
                zfVarA3.j(zfVarA3, zfVar, 0);
                j26 j26Var = new j26();
                int i10 = i;
                long jCeil = (((long) ((int) Math.ceil(x16VarG.c - f4))) << 32) | (((long) ((int) Math.ceil(x16VarG.d - f3))) & 4294967295L);
                q50 q50Var3 = u50Var.k0;
                q50Var3.getClass();
                ye yeVarB = q50Var3.a;
                yb ybVar = q50Var3.b;
                zr3 zr3Var = yeVarB != null ? new zr3(yeVarB.a()) : null;
                if (zr3Var != null && zr3Var.a == 0) {
                    z = true;
                } else {
                    zr3 zr3Var2 = yeVarB != null ? new zr3(yeVarB.a()) : null;
                    if (zr3Var2 != null && i10 == zr3Var2.a) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (yeVarB == null || ybVar == null) {
                    yeVarB = z4a.b((int) (jCeil >> 32), (int) (jCeil & 4294967295L), i10);
                    q50Var3.a = yeVarB;
                    ybVarA = laa.a(yeVarB);
                    q50Var3.b = ybVarA;
                } else {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (oc0Var.U.d() >> 32));
                    Bitmap bitmap = yeVarB.a;
                    if (fIntBitsToFloat > bitmap.getWidth() || Float.intBitsToFloat((int) (oc0Var.U.d() & 4294967295L)) > bitmap.getHeight() || !z) {
                        yeVarB = z4a.b((int) (jCeil >> 32), (int) (jCeil & 4294967295L), i10);
                        q50Var3.a = yeVarB;
                        ybVarA = laa.a(yeVarB);
                        q50Var3.b = ybVarA;
                    } else {
                        ybVarA = ybVar;
                    }
                }
                cm0 cm0Var = q50Var3.c;
                if (cm0Var == null) {
                    cm0Var = new cm0();
                    q50Var3.c = cm0Var;
                }
                ic1 ic1Var = cm0Var.V;
                bm0 bm0Var = cm0Var.U;
                long jF = m6a.f(jCeil);
                d64 layoutDirection = oc0Var.U.getLayoutDirection();
                dc2 dc2Var = bm0Var.a;
                d64 d64Var = bm0Var.b;
                cm0 cm0Var2 = cm0Var;
                am0 am0Var = bm0Var.c;
                long j3 = bm0Var.d;
                bm0Var.a = oc0Var;
                bm0Var.b = layoutDirection;
                bm0Var.c = ybVarA;
                bm0Var.d = jF;
                ybVarA.m();
                lj2.x0(cm0Var2, ef1.b, 0L, jF, 0.0f, null, 0, 58);
                float f5 = -f4;
                float f6 = -f3;
                ((i36) ic1Var.V).U(f5, f6);
                try {
                    lj2.w(cm0Var2, ce5Var.a, ex6Var3, 0.0f, new a37(f2, 0.0f, 0, 0, 30), 52);
                    float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (cm0Var2.d() >> 32)) + 1.0f) / Float.intBitsToFloat((int) (cm0Var2.d() >> 32));
                    float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (cm0Var2.d() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (cm0Var2.d() & 4294967295L));
                    zf zfVar2 = zfVarA3;
                    long jD0 = cm0Var2.d0();
                    long jY = ic1Var.y();
                    ic1Var.q().m();
                    try {
                        ((i36) ic1Var.V).S(fIntBitsToFloat2, fIntBitsToFloat3, jD0);
                        lj2.w(cm0Var2, zfVar2, ex6Var3, 0.0f, null, 28);
                        ic1Var.q().j();
                        ic1Var.H(jY);
                        ((i36) ic1Var.V).U(-f5, -f6);
                        ybVarA.j();
                        bm0Var.a = dc2Var;
                        bm0Var.b = d64Var;
                        bm0Var.c = am0Var;
                        bm0Var.d = j3;
                        yeVarB.a.prepareToDraw();
                        j26Var.U = yeVarB;
                        return oc0Var.a(new t50(x16VarG, j26Var, jCeil, o40Var));
                    } catch (Throwable th) {
                        ic1Var.q().j();
                        ic1Var.H(jY);
                        throw th;
                    }
                } catch (Throwable th2) {
                    ((i36) ic1Var.V).U(-f5, -f6);
                    throw th2;
                }
            case 16:
                c80 c80Var = (c80) obj2;
                x16 x16Var = (x16) obj;
                if (c80Var.h0) {
                    t7a.e(c80Var.L0(), null, null, new o(c80Var, x16Var, rp1Var, 18), 3);
                }
                return mm7Var;
            case 17:
                ob0 ob0Var = (ob0) obj2;
                Throwable th3 = (Throwable) obj;
                if (th3 != null) {
                    ob0Var.a(th3);
                }
                return mm7Var;
            case 18:
                eb0 eb0Var = (eb0) obj2;
                Throwable th4 = (Throwable) obj;
                if (th4 != null && !eb0Var.o()) {
                    eb0Var.a(th4);
                }
                return mm7Var;
            case 19:
                w64 w64Var = (w64) obj;
                ((qp5) obj2).n(w64Var);
                w64Var.a();
                return mm7Var;
            case 20:
                return Boolean.valueOf(((nj0) obj).a == ((kk0) obj2));
            case 21:
                AppWidgetHostView appWidgetHostView = (AppWidgetHostView) obj2;
                ((Context) obj).getClass();
                return appWidgetHostView;
            case 22:
                h01 h01Var = (h01) obj2;
                xq7.I(h01Var, new c6(h01Var, ((Boolean) obj).booleanValue(), rp1Var, i3));
                return mm7Var;
            case 23:
                return a(obj);
            case 24:
                gp0 gp0Var = (gp0) obj;
                gp0Var.getClass();
                return gp0.a(gp0Var, 0L, false, 0.0f, false, 0.0f, 0L, false, 0.0f, false, 0L, false, 0.0f, (w76) obj2, false, false, false, false, false, 258047);
            case 25:
                ya1 ya1Var = (ya1) obj2;
                String str2 = (String) obj;
                str2.getClass();
                xq7.I(ya1Var, new p5(ya1Var, str2, rp1Var, 29));
                return mm7Var;
            case 26:
                cb1 cb1Var = (cb1) obj2;
                String str3 = (String) obj;
                str3.getClass();
                xq7.I(cb1Var, new bb1(cb1Var, str3, rp1Var, i4));
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                bp1 bp1Var = (bp1) obj2;
                ((mk) obj).getClass();
                return bp1Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                CancellationSignal cancellationSignal = (CancellationSignal) obj2;
                if (((Throwable) obj) != null) {
                    cancellationSignal.cancel();
                }
                return mm7Var;
            default:
                uk1 uk1Var = (uk1) obj2;
                gh ghVar = uk1Var.x;
                if (ghVar != null) {
                    return ghVar;
                }
                gh ghVar2 = new gh(uk1Var.a);
                uk1Var.x = ghVar2;
                return ghVar2;
        }
    }

    public /* synthetic */ x(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }
}
