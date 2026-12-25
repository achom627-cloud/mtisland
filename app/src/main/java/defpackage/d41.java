package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d41 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ t41 W;

    public /* synthetic */ d41(long j, t41 t41Var, int i) {
        this.U = i;
        this.V = j;
        this.W = t41Var;
    }

    private final Object a(Object obj) throws Exception {
        long j = this.V;
        t41 t41Var = this.W;
        l96 l96Var = (l96) obj;
        l96Var.getClass();
        s96 s96VarR0 = l96Var.r0("SELECT * FROM carditem WHERE card_id=?");
        try {
            s96VarR0.k(1, j);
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
            wg4 wg4Var = new wg4((Object) null);
            while (s96VarR0.m0()) {
                iE11 = iE11;
                long j2 = s96VarR0.getLong(iE);
                if (!wg4Var.b(j2)) {
                    wg4Var.e(j2, new ArrayList());
                    iE10 = iE10;
                }
            }
            int i = iE10;
            int i2 = iE11;
            s96VarR0.reset();
            t41Var.V(l96Var, wg4Var);
            if (!s96VarR0.m0()) {
                throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type 'com.pryshedko.mtisland.model.room.dao.CardWithShortcuts'.");
            }
            k21 k21Var = new k21(s96VarR0.getLong(iE), (int) s96VarR0.getLong(iE2), t41.j(s96VarR0.t(iE3)), t41.h(s96VarR0.t(iE4)), t41.S(s96VarR0.t(iE5)), t41.Q(s96VarR0.t(iE6)), ((int) s96VarR0.getLong(iE7)) != 0, t41.U(s96VarR0.t(iE8)), s96VarR0.getLong(iE9), s96VarR0.getLong(i), s96VarR0.getLong(i2), ((int) s96VarR0.getLong(iE12)) != 0, s96VarR0.getLong(iE13), ((int) s96VarR0.getLong(iE14)) != 0, t41.w(s96VarR0.t(iE15)), (float) s96VarR0.getDouble(iE16), t41.s(s96VarR0.t(iE17)), s96VarR0.getLong(iE18), ((int) s96VarR0.getLong(iE19)) != 0, ((int) s96VarR0.getLong(iE20)) != 0, s96VarR0.getLong(iE21), ((int) s96VarR0.getLong(iE22)) != 0, t41.m(s96VarR0.t(iE23)), s96VarR0.getLong(iE24), ((int) s96VarR0.getLong(iE25)) != 0, ((int) s96VarR0.getLong(iE26)) != 0, ((int) s96VarR0.getLong(iE27)) != 0, ((int) s96VarR0.getLong(iE28)) != 0, ((int) s96VarR0.getLong(iE29)) != 0, t41.z(s96VarR0.t(iE30)), t41.b(s96VarR0.t(iE31)), ((int) s96VarR0.getLong(iE32)) != 0, s96VarR0.t(iE33), s96VarR0.t(iE34), s96VarR0.getLong(iE35), ((int) s96VarR0.getLong(iE36)) != 0, ((int) s96VarR0.getLong(iE37)) != 0, ((int) s96VarR0.getLong(iE38)) != 0, t41.s(s96VarR0.t(iE39)), t41.s(s96VarR0.t(iE40)), s96VarR0.getLong(iE41), ((int) s96VarR0.getLong(iE42)) != 0, s96VarR0.getLong(iE43), s96VarR0.getLong(iE44), t41.w(s96VarR0.t(iE45)), ((int) s96VarR0.getLong(iE46)) != 0, s96VarR0.getLong(iE47), s96VarR0.getLong(iE48), s96VarR0.getLong(iE49), ((int) s96VarR0.getLong(iE50)) != 0, s96VarR0.getLong(iE51), s96VarR0.getLong(iE52), ((int) s96VarR0.getLong(iE53)) != 0, s96VarR0.getLong(iE54), ((int) s96VarR0.getLong(iE55)) != 0, ((int) s96VarR0.getLong(iE56)) != 0, t41.B(s96VarR0.t(iE57)), t41.D(s96VarR0.t(iE58)), t41.F(s96VarR0.t(iE59)), t41.q(s96VarR0.t(iE60)), t41.q(s96VarR0.t(iE61)), (int) s96VarR0.getLong(iE62), t41.q(s96VarR0.t(iE63)), t41.q(s96VarR0.t(iE64)), t41.q(s96VarR0.t(iE65)), (float) s96VarR0.getDouble(iE66), (float) s96VarR0.getDouble(iE67), ((int) s96VarR0.getLong(iE68)) != 0, ((int) s96VarR0.getLong(iE69)) != 0, ((int) s96VarR0.getLong(iE70)) != 0, t41.I(s96VarR0.t(iE71)), ((int) s96VarR0.getLong(iE72)) != 0, ((int) s96VarR0.getLong(iE73)) != 0, t41.l(s96VarR0.t(iE74)), ((int) s96VarR0.getLong(iE75)) != 0, s96VarR0.getLong(iE76), ((int) s96VarR0.getLong(iE77)) != 0, s96VarR0.getLong(iE78), ((int) s96VarR0.getLong(iE79)) != 0, s96VarR0.getLong(iE80), ((int) s96VarR0.getLong(iE81)) != 0, s96VarR0.getLong(iE82), ((int) s96VarR0.getLong(iE83)) != 0, t41.s(s96VarR0.t(iE84)), t41.s(s96VarR0.t(iE85)), t41.u(s96VarR0.t(iE86)), t41.u(s96VarR0.t(iE87)), s96VarR0.getLong(iE88), s96VarR0.getLong(iE89), s96VarR0.getLong(iE90), ((int) s96VarR0.getLong(iE91)) != 0, ((int) s96VarR0.getLong(iE92)) != 0, ((int) s96VarR0.getLong(iE93)) != 0, ((int) s96VarR0.getLong(iE94)) != 0, s96VarR0.getLong(iE95), ((int) s96VarR0.getLong(iE96)) != 0, t41.H(s96VarR0.t(iE97)), t41.M(s96VarR0.t(iE98)), t41.q(s96VarR0.t(iE99)), t41.q(s96VarR0.t(iE100)), t41.d(s96VarR0.t(iE101)), (float) s96VarR0.getDouble(iE102), (float) s96VarR0.getDouble(iE103), t41.o(s96VarR0.t(iE104)), t41.o(s96VarR0.t(iE105)), t41.f(s96VarR0.t(iE106)), t41.K(s96VarR0.t(iE107)), t41.q(s96VarR0.t(iE108)), t41.O(s96VarR0.t(iE109)), (int) s96VarR0.getLong(iE110), t41.y(s96VarR0.t(iE111)));
            Object objC = wg4Var.c(s96VarR0.getLong(iE));
            if (objC == null) {
                throw new IllegalStateException("Required value was null.");
            }
            y31 y31Var = new y31(k21Var, (List) objC);
            s96VarR0.close();
            return y31Var;
        } catch (Throwable th) {
            s96VarR0.close();
            throw th;
        }
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        switch (this.U) {
            case 0:
                return a(obj);
            default:
                long j = this.V;
                t41 t41Var = this.W;
                l96 l96Var = (l96) obj;
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("SELECT * FROM carditem WHERE card_id=?");
                try {
                    s96VarR0.k(1, j);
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
                    wg4 wg4Var = new wg4((Object) null);
                    while (s96VarR0.m0()) {
                        iE11 = iE11;
                        long j2 = s96VarR0.getLong(iE);
                        if (!wg4Var.b(j2)) {
                            wg4Var.e(j2, new ArrayList());
                            iE10 = iE10;
                        }
                    }
                    int i = iE10;
                    int i2 = iE11;
                    s96VarR0.reset();
                    t41Var.V(l96Var, wg4Var);
                    if (!s96VarR0.m0()) {
                        throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type 'com.pryshedko.mtisland.model.room.dao.CardWithShortcuts'.");
                    }
                    k21 k21Var = new k21(s96VarR0.getLong(iE), (int) s96VarR0.getLong(iE2), t41.j(s96VarR0.t(iE3)), t41.h(s96VarR0.t(iE4)), t41.S(s96VarR0.t(iE5)), t41.Q(s96VarR0.t(iE6)), ((int) s96VarR0.getLong(iE7)) != 0, t41.U(s96VarR0.t(iE8)), s96VarR0.getLong(iE9), s96VarR0.getLong(i), s96VarR0.getLong(i2), ((int) s96VarR0.getLong(iE12)) != 0, s96VarR0.getLong(iE13), ((int) s96VarR0.getLong(iE14)) != 0, t41.w(s96VarR0.t(iE15)), (float) s96VarR0.getDouble(iE16), t41.s(s96VarR0.t(iE17)), s96VarR0.getLong(iE18), ((int) s96VarR0.getLong(iE19)) != 0, ((int) s96VarR0.getLong(iE20)) != 0, s96VarR0.getLong(iE21), ((int) s96VarR0.getLong(iE22)) != 0, t41.m(s96VarR0.t(iE23)), s96VarR0.getLong(iE24), ((int) s96VarR0.getLong(iE25)) != 0, ((int) s96VarR0.getLong(iE26)) != 0, ((int) s96VarR0.getLong(iE27)) != 0, ((int) s96VarR0.getLong(iE28)) != 0, ((int) s96VarR0.getLong(iE29)) != 0, t41.z(s96VarR0.t(iE30)), t41.b(s96VarR0.t(iE31)), ((int) s96VarR0.getLong(iE32)) != 0, s96VarR0.t(iE33), s96VarR0.t(iE34), s96VarR0.getLong(iE35), ((int) s96VarR0.getLong(iE36)) != 0, ((int) s96VarR0.getLong(iE37)) != 0, ((int) s96VarR0.getLong(iE38)) != 0, t41.s(s96VarR0.t(iE39)), t41.s(s96VarR0.t(iE40)), s96VarR0.getLong(iE41), ((int) s96VarR0.getLong(iE42)) != 0, s96VarR0.getLong(iE43), s96VarR0.getLong(iE44), t41.w(s96VarR0.t(iE45)), ((int) s96VarR0.getLong(iE46)) != 0, s96VarR0.getLong(iE47), s96VarR0.getLong(iE48), s96VarR0.getLong(iE49), ((int) s96VarR0.getLong(iE50)) != 0, s96VarR0.getLong(iE51), s96VarR0.getLong(iE52), ((int) s96VarR0.getLong(iE53)) != 0, s96VarR0.getLong(iE54), ((int) s96VarR0.getLong(iE55)) != 0, ((int) s96VarR0.getLong(iE56)) != 0, t41.B(s96VarR0.t(iE57)), t41.D(s96VarR0.t(iE58)), t41.F(s96VarR0.t(iE59)), t41.q(s96VarR0.t(iE60)), t41.q(s96VarR0.t(iE61)), (int) s96VarR0.getLong(iE62), t41.q(s96VarR0.t(iE63)), t41.q(s96VarR0.t(iE64)), t41.q(s96VarR0.t(iE65)), (float) s96VarR0.getDouble(iE66), (float) s96VarR0.getDouble(iE67), ((int) s96VarR0.getLong(iE68)) != 0, ((int) s96VarR0.getLong(iE69)) != 0, ((int) s96VarR0.getLong(iE70)) != 0, t41.I(s96VarR0.t(iE71)), ((int) s96VarR0.getLong(iE72)) != 0, ((int) s96VarR0.getLong(iE73)) != 0, t41.l(s96VarR0.t(iE74)), ((int) s96VarR0.getLong(iE75)) != 0, s96VarR0.getLong(iE76), ((int) s96VarR0.getLong(iE77)) != 0, s96VarR0.getLong(iE78), ((int) s96VarR0.getLong(iE79)) != 0, s96VarR0.getLong(iE80), ((int) s96VarR0.getLong(iE81)) != 0, s96VarR0.getLong(iE82), ((int) s96VarR0.getLong(iE83)) != 0, t41.s(s96VarR0.t(iE84)), t41.s(s96VarR0.t(iE85)), t41.u(s96VarR0.t(iE86)), t41.u(s96VarR0.t(iE87)), s96VarR0.getLong(iE88), s96VarR0.getLong(iE89), s96VarR0.getLong(iE90), ((int) s96VarR0.getLong(iE91)) != 0, ((int) s96VarR0.getLong(iE92)) != 0, ((int) s96VarR0.getLong(iE93)) != 0, ((int) s96VarR0.getLong(iE94)) != 0, s96VarR0.getLong(iE95), ((int) s96VarR0.getLong(iE96)) != 0, t41.H(s96VarR0.t(iE97)), t41.M(s96VarR0.t(iE98)), t41.q(s96VarR0.t(iE99)), t41.q(s96VarR0.t(iE100)), t41.d(s96VarR0.t(iE101)), (float) s96VarR0.getDouble(iE102), (float) s96VarR0.getDouble(iE103), t41.o(s96VarR0.t(iE104)), t41.o(s96VarR0.t(iE105)), t41.f(s96VarR0.t(iE106)), t41.K(s96VarR0.t(iE107)), t41.q(s96VarR0.t(iE108)), t41.O(s96VarR0.t(iE109)), (int) s96VarR0.getLong(iE110), t41.y(s96VarR0.t(iE111)));
                    Object objC = wg4Var.c(s96VarR0.getLong(iE));
                    if (objC == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    y31 y31Var = new y31(k21Var, (List) objC);
                    s96VarR0.close();
                    return y31Var;
                } catch (Throwable th) {
                    s96VarR0.close();
                    throw th;
                }
        }
    }
}
