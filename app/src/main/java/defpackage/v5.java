package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v5 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;

    public /* synthetic */ v5(int i, long j) {
        this.U = i;
        this.V = j;
    }

    private final Object a(Object obj) throws Exception {
        long j = this.V;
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
            if (!s96VarR0.m0()) {
                throw new IllegalStateException("The query result was empty, but expected a single row to return a NON-NULL object of type 'com.pryshedko.mtisland.model.room.model.CardItem'.");
            }
            k21 k21Var = new k21(s96VarR0.getLong(iE), (int) s96VarR0.getLong(iE2), t41.j(s96VarR0.t(iE3)), t41.h(s96VarR0.t(iE4)), t41.S(s96VarR0.t(iE5)), t41.Q(s96VarR0.t(iE6)), ((int) s96VarR0.getLong(iE7)) != 0, t41.U(s96VarR0.t(iE8)), s96VarR0.getLong(iE9), s96VarR0.getLong(iE10), s96VarR0.getLong(iE11), ((int) s96VarR0.getLong(iE12)) != 0, s96VarR0.getLong(iE13), ((int) s96VarR0.getLong(iE14)) != 0, t41.w(s96VarR0.t(iE15)), (float) s96VarR0.getDouble(iE16), t41.s(s96VarR0.t(iE17)), s96VarR0.getLong(iE18), ((int) s96VarR0.getLong(iE19)) != 0, ((int) s96VarR0.getLong(iE20)) != 0, s96VarR0.getLong(iE21), ((int) s96VarR0.getLong(iE22)) != 0, t41.m(s96VarR0.t(iE23)), s96VarR0.getLong(iE24), ((int) s96VarR0.getLong(iE25)) != 0, ((int) s96VarR0.getLong(iE26)) != 0, ((int) s96VarR0.getLong(iE27)) != 0, ((int) s96VarR0.getLong(iE28)) != 0, ((int) s96VarR0.getLong(iE29)) != 0, t41.z(s96VarR0.t(iE30)), t41.b(s96VarR0.t(iE31)), ((int) s96VarR0.getLong(iE32)) != 0, s96VarR0.t(iE33), s96VarR0.t(iE34), s96VarR0.getLong(iE35), ((int) s96VarR0.getLong(iE36)) != 0, ((int) s96VarR0.getLong(iE37)) != 0, ((int) s96VarR0.getLong(iE38)) != 0, t41.s(s96VarR0.t(iE39)), t41.s(s96VarR0.t(iE40)), s96VarR0.getLong(iE41), ((int) s96VarR0.getLong(iE42)) != 0, s96VarR0.getLong(iE43), s96VarR0.getLong(iE44), t41.w(s96VarR0.t(iE45)), ((int) s96VarR0.getLong(iE46)) != 0, s96VarR0.getLong(iE47), s96VarR0.getLong(iE48), s96VarR0.getLong(iE49), ((int) s96VarR0.getLong(iE50)) != 0, s96VarR0.getLong(iE51), s96VarR0.getLong(iE52), ((int) s96VarR0.getLong(iE53)) != 0, s96VarR0.getLong(iE54), ((int) s96VarR0.getLong(iE55)) != 0, ((int) s96VarR0.getLong(iE56)) != 0, t41.B(s96VarR0.t(iE57)), t41.D(s96VarR0.t(iE58)), t41.F(s96VarR0.t(iE59)), t41.q(s96VarR0.t(iE60)), t41.q(s96VarR0.t(iE61)), (int) s96VarR0.getLong(iE62), t41.q(s96VarR0.t(iE63)), t41.q(s96VarR0.t(iE64)), t41.q(s96VarR0.t(iE65)), (float) s96VarR0.getDouble(iE66), (float) s96VarR0.getDouble(iE67), ((int) s96VarR0.getLong(iE68)) != 0, ((int) s96VarR0.getLong(iE69)) != 0, ((int) s96VarR0.getLong(iE70)) != 0, t41.I(s96VarR0.t(iE71)), ((int) s96VarR0.getLong(iE72)) != 0, ((int) s96VarR0.getLong(iE73)) != 0, t41.l(s96VarR0.t(iE74)), ((int) s96VarR0.getLong(iE75)) != 0, s96VarR0.getLong(iE76), ((int) s96VarR0.getLong(iE77)) != 0, s96VarR0.getLong(iE78), ((int) s96VarR0.getLong(iE79)) != 0, s96VarR0.getLong(iE80), ((int) s96VarR0.getLong(iE81)) != 0, s96VarR0.getLong(iE82), ((int) s96VarR0.getLong(iE83)) != 0, t41.s(s96VarR0.t(iE84)), t41.s(s96VarR0.t(iE85)), t41.u(s96VarR0.t(iE86)), t41.u(s96VarR0.t(iE87)), s96VarR0.getLong(iE88), s96VarR0.getLong(iE89), s96VarR0.getLong(iE90), ((int) s96VarR0.getLong(iE91)) != 0, ((int) s96VarR0.getLong(iE92)) != 0, ((int) s96VarR0.getLong(iE93)) != 0, ((int) s96VarR0.getLong(iE94)) != 0, s96VarR0.getLong(iE95), ((int) s96VarR0.getLong(iE96)) != 0, t41.H(s96VarR0.t(iE97)), t41.M(s96VarR0.t(iE98)), t41.q(s96VarR0.t(iE99)), t41.q(s96VarR0.t(iE100)), t41.d(s96VarR0.t(iE101)), (float) s96VarR0.getDouble(iE102), (float) s96VarR0.getDouble(iE103), t41.o(s96VarR0.t(iE104)), t41.o(s96VarR0.t(iE105)), t41.f(s96VarR0.t(iE106)), t41.K(s96VarR0.t(iE107)), t41.q(s96VarR0.t(iE108)), t41.O(s96VarR0.t(iE109)), (int) s96VarR0.getLong(iE110), t41.y(s96VarR0.t(iE111)));
            s96VarR0.close();
            return k21Var;
        } catch (Throwable th) {
            s96VarR0.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0120 A[Catch: all -> 0x018c, TryCatch #7 {all -> 0x018c, blocks: (B:5:0x002c, B:7:0x00b5, B:14:0x00ff, B:16:0x0107, B:24:0x0128, B:28:0x013b, B:32:0x0147, B:34:0x015f, B:38:0x016c, B:42:0x0180, B:44:0x0188, B:48:0x0195, B:50:0x019b, B:53:0x01a8, B:55:0x01ae, B:58:0x01bb, B:60:0x01c1, B:63:0x01ce, B:62:0x01c7, B:57:0x01b4, B:52:0x01a1, B:47:0x018f, B:35:0x0162, B:37:0x016a, B:64:0x0202, B:65:0x0213, B:23:0x0120, B:17:0x010a, B:19:0x0112, B:20:0x0115, B:22:0x011d), top: B:235:0x002c }] */
    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        wl0 wl0Var;
        Object g66Var;
        long j;
        mr6 mr6Var;
        nr6 nr6Var;
        jr3 jr3Var;
        int i = this.U;
        long j2 = this.V;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                w64 w64Var = (w64) obj;
                w64Var.getClass();
                w64Var.a();
                lj2.h0(w64Var, new ed4(qz8.l(new ef1(j2), new ef1(ef1.i)), null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(w64Var.C(22.0f))) & 4294967295L)), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (w64Var.U.d() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(w64Var.C(22.0f))) & 4294967295L), 0.0f, null, 0, 120);
                return mm7Var;
            case 1:
                oc0 oc0Var = (oc0) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (oc0Var.U.d() >> 32)) / 2.0f;
                return oc0Var.a(new sd(fIntBitsToFloat, l2a.d(oc0Var, fIntBitsToFloat), new o40(5, j2), 0));
            case 2:
                p80 p80Var = (p80) obj;
                z83 z83Var = p80Var.b;
                if (z83Var != null && (wl0Var = p80Var.a) != null) {
                    try {
                        g66Var = z83Var.n(Long.valueOf(j2));
                    } catch (Throwable th) {
                        g66Var = new g66(th);
                    }
                    wl0Var.j(g66Var);
                    break;
                }
                return mm7Var;
            case 3:
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                lj2.x(lj2Var, this.V, (ht6.d(lj2Var.d()) * 0.4f) / 2.0f, 0L, null, 0, 124);
                return mm7Var;
            case 4:
                lj2 lj2Var2 = (lj2) obj;
                lj2Var2.getClass();
                lj2.x(lj2Var2, this.V, 0.0f, 0L, null, 0, 126);
                return mm7Var;
            case 5:
                lj2 lj2Var3 = (lj2) obj;
                lj2Var3.getClass();
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var3.d() >> 32)) * 0.12f;
                float f = fIntBitsToFloat2 / 2.0f;
                float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (lj2Var3.d() >> 32)) * 0.62f) - f;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var3.d() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (lj2Var3.d() & 4294967295L)) * 0.86f) - f)) & 4294967295L);
                zf zfVarA = bg.a();
                zfVarA.i(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)));
                zfVarA.d(nv9.b(fIntBitsToFloat3, jFloatToRawIntBits), 225.0f, 90.0f);
                zfVarA.e();
                long j3 = this.V;
                lj2.G0(lj2Var3, zfVarA, j3, 0.0f, null, 60);
                lj2.G0(lj2Var3, zfVarA, j3, 0.0f, new a37(fIntBitsToFloat2, 0.0f, 1, 1, 18), 52);
                return mm7Var;
            case 6:
                return a(obj);
            case 7:
                l96 l96Var = (l96) obj;
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("DELETE FROM carditem WHERE card_id= ?");
                try {
                    s96VarR0.k(1, j2);
                    s96VarR0.m0();
                    return mm7Var;
                } finally {
                    s96VarR0.close();
                }
            case 8:
                l96 l96Var2 = (l96) obj;
                l96Var2.getClass();
                s96 s96VarR1 = l96Var2.r0("UPDATE carditem SET slider_color_combination_id = 0, slider_color_is_default = true WHERE slider_color_combination_id = ?");
                try {
                    s96VarR1.k(1, j2);
                    s96VarR1.m0();
                    return mm7Var;
                } finally {
                    s96VarR1.close();
                }
            case 9:
                l96 l96Var3 = (l96) obj;
                l96Var3.getClass();
                s96 s96VarR2 = l96Var3.r0("UPDATE carditem SET toggle_color_combination_id = 0, toggle_color_is_default = true WHERE toggle_color_combination_id = ?");
                try {
                    s96VarR2.k(1, j2);
                    s96VarR2.m0();
                    return mm7Var;
                } finally {
                    s96VarR2.close();
                }
            case 10:
                l96 l96Var4 = (l96) obj;
                l96Var4.getClass();
                s96 s96VarR3 = l96Var4.r0("UPDATE carditem SET barcode_color_combination_id = 0, barcode_color_is_default = true WHERE barcode_color_combination_id = ?");
                try {
                    s96VarR3.k(1, j2);
                    s96VarR3.m0();
                    return mm7Var;
                } finally {
                    s96VarR3.close();
                }
            case 11:
                l96 l96Var5 = (l96) obj;
                l96Var5.getClass();
                s96 s96VarR4 = l96Var5.r0("UPDATE carditem SET player_color_combination_id = 0, player_color_is_default = true WHERE player_color_combination_id = ?");
                try {
                    s96VarR4.k(1, j2);
                    s96VarR4.m0();
                    return mm7Var;
                } finally {
                    s96VarR4.close();
                }
            case 12:
                l96 l96Var6 = (l96) obj;
                l96Var6.getClass();
                s96 s96VarR5 = l96Var6.r0("UPDATE carditem SET is_start_position = true WHERE card_id = ?");
                try {
                    s96VarR5.k(1, j2);
                    s96VarR5.m0();
                    return mm7Var;
                } finally {
                    s96VarR5.close();
                }
            case 13:
                l96 l96Var7 = (l96) obj;
                l96Var7.getClass();
                s96 s96VarR6 = l96Var7.r0("UPDATE carditem SET is_start_position = false WHERE card_id = ?");
                try {
                    s96VarR6.k(1, j2);
                    s96VarR6.m0();
                    return mm7Var;
                } finally {
                    s96VarR6.close();
                }
            case 14:
                l96 l96Var8 = (l96) obj;
                l96Var8.getClass();
                s96 s96VarR7 = l96Var8.r0("UPDATE carditem SET shortcuts_color_combination_id = 0, shortcuts_color_is_default = true WHERE shortcuts_color_combination_id = ?");
                try {
                    s96VarR7.k(1, j2);
                    s96VarR7.m0();
                    return mm7Var;
                } finally {
                    s96VarR7.close();
                }
            case 15:
                lj2 lj2Var4 = (lj2) obj;
                lj2Var4.getClass();
                float fC = lj2Var4.C(20.0f);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fC)) & 4294967295L);
                lj2.K0(lj2Var4, k6a.q(qz8.l(new ef1(ef1.e), new ef1(j2)), 0.0f, 0.0f, 14), 0L, 0L, jFloatToRawIntBits2, null, 246);
                lj2.K0(lj2Var4, k6a.x(qz8.l(new ef1(ef1.i), new ef1(ef1.b)), 0.0f, 0.0f, 14), 0L, 0L, jFloatToRawIntBits2, null, 246);
                return mm7Var;
            case 16:
                ((zk6) obj).b(jk6.a, new ik6(ai3.U, this.V, hk6.V, true));
                return mm7Var;
            case 17:
                oc0 oc0Var2 = (oc0) obj;
                oc0Var2.getClass();
                return oc0Var2.a(new v5(18, j2));
            case 18:
                w64 w64Var2 = (w64) obj;
                w64Var2.getClass();
                w64Var2.a();
                if (Build.VERSION.SDK_INT < 33 && !ef1.d(j2, ef1.j)) {
                    lj2.x0(w64Var2, ef1.b(0.2f, j2), 0L, 0L, 0.0f, null, 9, 62);
                }
                return mm7Var;
            case 19:
                return Long.valueOf(j2);
            case 20:
                oc0 oc0Var3 = (oc0) obj;
                oc0Var3.getClass();
                return oc0Var3.a(new n41(j2, xu9.b(0.9f, 0.0f, 1.0f), 8));
            case 21:
                l96 l96Var9 = (l96) obj;
                l96Var9.getClass();
                s96 s96VarR8 = l96Var9.r0("SELECT * FROM note WHERE id = ?");
                try {
                    s96VarR8.k(1, j2);
                    int iE = hz9.e(s96VarR8, "id");
                    int iE2 = hz9.e(s96VarR8, "title");
                    int iE3 = hz9.e(s96VarR8, "text");
                    int iE4 = hz9.e(s96VarR8, "audio_path");
                    return s96VarR8.m0() ? new r45(s96VarR8.getLong(iE), s96VarR8.t(iE2), s96VarR8.t(iE3), s96VarR8.isNull(iE4) ? null : s96VarR8.t(iE4), s96VarR8.getLong(hz9.e(s96VarR8, "duration_ms")), s96VarR8.getLong(hz9.e(s96VarR8, "created_at")), s96VarR8.getLong(hz9.e(s96VarR8, "updated_at"))) : null;
                } finally {
                    s96VarR8.close();
                }
            case 22:
                l96 l96Var10 = (l96) obj;
                l96Var10.getClass();
                s96 s96VarR9 = l96Var10.r0("DELETE FROM note WHERE id = ?");
                try {
                    s96VarR9.k(1, j2);
                    s96VarR9.m0();
                    return mm7Var;
                } finally {
                    s96VarR9.close();
                }
            case 23:
                lj2 lj2Var5 = (lj2) obj;
                lj2Var5.getClass();
                lj2.x(lj2Var5, this.V, Float.intBitsToFloat((int) (lj2Var5.d() & 4294967295L)) / 3.5f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var5.d() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var5.d() & 4294967295L)) / 2.0f)) & 4294967295L), null, 0, 120);
                return mm7Var;
            case 24:
                lj2 lj2Var6 = (lj2) obj;
                lj2Var6.getClass();
                lj2.x(lj2Var6, this.V, Float.intBitsToFloat((int) (lj2Var6.d() & 4294967295L)) / 3.5f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var6.d() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var6.d() & 4294967295L)) / 2.0f)) & 4294967295L), null, 0, 120);
                return mm7Var;
            case 25:
                w64 w64Var3 = (w64) obj;
                w64Var3.getClass();
                w64Var3.a();
                cm0 cm0Var = w64Var3.U;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L));
                if (fIntBitsToFloat4 > 0.0f && Float.intBitsToFloat((int) (cm0Var.d() >> 32)) > 0.0f) {
                    ic1 ic1Var = cm0Var.V;
                    long jY = ic1Var.y();
                    ic1Var.q().m();
                    try {
                        i36 i36Var = (i36) ic1Var.V;
                        ic1 ic1Var2 = (ic1) i36Var.V;
                        i36Var.S(Float.intBitsToFloat((int) (ic1Var2.y() >> 32)) / fIntBitsToFloat4, 1.0f, e4a.c(ic1Var2.y()));
                        j = jY;
                        try {
                            lj2.h0(w64Var3, new lz5(qz8.l(new ef1(ef1.i), new ef1(j2)), null, cm0Var.d0(), fIntBitsToFloat4 * 0.45f), (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cm0Var.d0() >> 32)) - (fIntBitsToFloat4 / 2.0f))) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) << 32), 0.0f, null, 0, 120);
                            uq1.r(ic1Var, j);
                        } catch (Throwable th2) {
                            th = th2;
                            uq1.r(ic1Var, j);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j = jY;
                    }
                }
                return mm7Var;
            case 26:
                w64 w64Var4 = (w64) obj;
                w64Var4.getClass();
                w64Var4.a();
                lj2.h0(w64Var4, new lz5(qz8.l(new ef1(ef1.i), new ef1(j2)), null, 9205357640488583168L, ht6.c(w64Var4.U.d()) * 0.45f), 0L, 0L, 0.0f, null, 0, 126);
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                lj2 lj2Var7 = (lj2) obj;
                lj2Var7.getClass();
                lj2.x(lj2Var7, this.V, Float.intBitsToFloat((int) (lj2Var7.d() & 4294967295L)) / 3.5f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var7.d() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var7.d() & 4294967295L)) / 2.0f)) & 4294967295L), null, 0, 120);
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                l96 l96Var11 = (l96) obj;
                l96Var11.getClass();
                s96 s96VarR10 = l96Var11.r0("UPDATE shortcut SET color_combination_id = 0, color_combination_is_default = true WHERE color_combination_id = ?");
                try {
                    s96VarR10.k(1, j2);
                    s96VarR10.m0();
                    return mm7Var;
                } finally {
                    s96VarR10.close();
                }
            default:
                l96 l96Var12 = (l96) obj;
                l96Var12.getClass();
                s96 s96VarR11 = l96Var12.r0("SELECT * FROM shortcut WHERE id =?");
                try {
                    s96VarR11.k(1, j2);
                    int iE5 = hz9.e(s96VarR11, "id");
                    int iE6 = hz9.e(s96VarR11, "card_id");
                    int iE7 = hz9.e(s96VarR11, "name");
                    int iE8 = hz9.e(s96VarR11, "type");
                    int iE9 = hz9.e(s96VarR11, "scale");
                    int iE10 = hz9.e(s96VarR11, "collapse_on_click");
                    int iE11 = hz9.e(s96VarR11, "vibration");
                    int iE12 = hz9.e(s96VarR11, "shape_type");
                    int iE13 = hz9.e(s96VarR11, "icon_type");
                    int iE14 = hz9.e(s96VarR11, "color_combination_id");
                    int iE15 = hz9.e(s96VarR11, "color_combination_is_default");
                    int iE16 = hz9.e(s96VarR11, "contact_label");
                    int iE17 = hz9.e(s96VarR11, "phone_number");
                    int iE18 = hz9.e(s96VarR11, "contact_photo_uri");
                    int iE19 = hz9.e(s96VarR11, "intent_string");
                    int iE20 = hz9.e(s96VarR11, "intent_data_extras_key_one");
                    int iE21 = hz9.e(s96VarR11, "intent_data_extras_value_one");
                    int iE22 = hz9.e(s96VarR11, "intent_data_broadcast_action");
                    int iE23 = hz9.e(s96VarR11, "intent_icon_name");
                    int iE24 = hz9.e(s96VarR11, "intent_icon_type");
                    if (s96VarR11.m0()) {
                        mr6Var = new mr6(0L, 0L, null, null, null, null, 67108863);
                        mr6Var.a = s96VarR11.getLong(iE5);
                        mr6Var.b = s96VarR11.getLong(iE6);
                        String strT = s96VarR11.t(iE7);
                        strT.getClass();
                        mr6Var.c = strT;
                        String strT2 = s96VarR11.t(iE8);
                        int iHashCode = strT2.hashCode();
                        if (iHashCode != -587753168) {
                            if (iHashCode != 531028107) {
                                if (iHashCode == 1669509120 && strT2.equals("CONTACT")) {
                                    nr6Var = nr6.V;
                                } else {
                                    ev2.o("Can't convert value to enum, unknown value: ".concat(strT2));
                                    nr6Var = null;
                                }
                            } else if (strT2.equals("APPLICATION_INTENT")) {
                                nr6Var = nr6.W;
                            } else {
                                ev2.o("Can't convert value to enum, unknown value: ".concat(strT2));
                                nr6Var = null;
                            }
                        } else if (strT2.equals("APPLICATION")) {
                            nr6Var = nr6.U;
                        } else {
                            ev2.o("Can't convert value to enum, unknown value: ".concat(strT2));
                            nr6Var = null;
                        }
                        mr6Var.d = nr6Var;
                        mr6Var.e = (float) s96VarR11.getDouble(iE9);
                        mr6Var.f = ((int) s96VarR11.getLong(iE10)) != 0;
                        mr6Var.g = ((int) s96VarR11.getLong(iE11)) != 0;
                        mr6Var.h = qr6.b(s96VarR11.t(iE12));
                        String strT3 = s96VarR11.t(iE13);
                        if (oz3.d(strT3, "ICON")) {
                            jr3Var = jr3.U;
                        } else {
                            if (!oz3.d(strT3, "THEMED_ICON")) {
                                throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + strT3);
                            }
                            jr3Var = jr3.V;
                        }
                        mr6Var.i = jr3Var;
                        mr6Var.j = s96VarR11.getLong(iE14);
                        mr6Var.k = ((int) s96VarR11.getLong(iE15)) != 0;
                        if (s96VarR11.isNull(iE16)) {
                            mr6Var.l = null;
                        } else {
                            mr6Var.l = s96VarR11.t(iE16);
                        }
                        if (s96VarR11.isNull(iE17)) {
                            mr6Var.m = null;
                        } else {
                            mr6Var.m = s96VarR11.t(iE17);
                        }
                        if (s96VarR11.isNull(iE18)) {
                            mr6Var.n = null;
                        } else {
                            mr6Var.n = s96VarR11.t(iE18);
                        }
                        if (s96VarR11.isNull(iE19)) {
                            mr6Var.o = null;
                        } else {
                            mr6Var.o = s96VarR11.t(iE19);
                        }
                        String strT4 = s96VarR11.t(iE20);
                        strT4.getClass();
                        mr6Var.p = strT4;
                        String strT5 = s96VarR11.t(iE21);
                        strT5.getClass();
                        mr6Var.q = strT5;
                        String strT6 = s96VarR11.t(iE22);
                        strT6.getClass();
                        mr6Var.r = strT6;
                        String strT7 = s96VarR11.t(iE23);
                        strT7.getClass();
                        mr6Var.s = strT7;
                        mr6Var.t = (int) s96VarR11.getLong(iE24);
                    } else {
                        mr6Var = null;
                    }
                    s96VarR11.close();
                    return mr6Var;
                } catch (Throwable th4) {
                    s96VarR11.close();
                    throw th4;
                }
        }
    }

    public /* synthetic */ v5(int i, long j, Object obj) {
        this.U = i;
        this.V = j;
    }
}
