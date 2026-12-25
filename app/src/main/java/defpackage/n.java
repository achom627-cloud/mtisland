package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.net.Uri;
import android.os.Build;
import android.widget.Toast;
import com.pryshedko.mtisland.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ n(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    private final Object a(Object obj) throws Exception {
        t41 t41Var = (t41) this.V;
        j21 j21Var = (j21) this.W;
        l96 l96Var = (l96) obj;
        l96Var.getClass();
        s96 s96VarR0 = l96Var.r0("SELECT * FROM carditem WHERE card_is_dynamic = false AND gesture = ? ORDER BY position ");
        try {
            s96VarR0.s(t41.g(j21Var), 1);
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
            int i = iE12;
            wg4 wg4Var = new wg4((Object) null);
            while (s96VarR0.m0()) {
                iE11 = iE11;
                long j = s96VarR0.getLong(iE);
                if (!wg4Var.b(j)) {
                    wg4Var.e(j, new ArrayList());
                    iE10 = iE10;
                }
            }
            int i2 = iE10;
            int i3 = iE11;
            s96VarR0.reset();
            t41Var.V(l96Var, wg4Var);
            ArrayList arrayList = new ArrayList();
            while (s96VarR0.m0()) {
                long j2 = s96VarR0.getLong(iE);
                int i4 = (int) s96VarR0.getLong(iE2);
                x31 x31VarJ = t41.j(s96VarR0.t(iE3));
                j21 j21VarH = t41.h(s96VarR0.t(iE4));
                dv6 dv6VarS = t41.S(s96VarR0.t(iE5));
                cv6 cv6VarQ = t41.Q(s96VarR0.t(iE6));
                boolean z = ((int) s96VarR0.getLong(iE7)) != 0;
                ev6 ev6VarU = t41.U(s96VarR0.t(iE8));
                long j3 = s96VarR0.getLong(iE9);
                int i5 = i2;
                long j4 = s96VarR0.getLong(i5);
                int i6 = i3;
                long j5 = s96VarR0.getLong(i6);
                int i7 = iE3;
                int i8 = i;
                int i9 = iE2;
                boolean z2 = ((int) s96VarR0.getLong(i8)) != 0;
                int i10 = iE13;
                long j6 = s96VarR0.getLong(i10);
                int i11 = iE4;
                int i12 = iE14;
                int i13 = iE5;
                boolean z3 = ((int) s96VarR0.getLong(i12)) != 0;
                int i14 = iE15;
                jr3 jr3VarW = t41.w(s96VarR0.t(i14));
                int i15 = iE16;
                float f = (float) s96VarR0.getDouble(i15);
                int i16 = iE17;
                er3 er3VarS = t41.s(s96VarR0.t(i16));
                int i17 = iE18;
                long j7 = s96VarR0.getLong(i17);
                iE18 = i17;
                iE17 = i16;
                int i18 = iE19;
                boolean z4 = ((int) s96VarR0.getLong(i18)) != 0;
                int i19 = iE20;
                boolean z5 = ((int) s96VarR0.getLong(i19)) != 0;
                int i20 = iE21;
                long j8 = s96VarR0.getLong(i20);
                iE20 = i19;
                iE21 = i20;
                int i21 = iE22;
                boolean z6 = ((int) s96VarR0.getLong(i21)) != 0;
                int i22 = iE23;
                oe2 oe2VarM = t41.m(s96VarR0.t(i22));
                int i23 = iE24;
                long j9 = s96VarR0.getLong(i23);
                iE23 = i22;
                iE24 = i23;
                int i24 = iE25;
                boolean z7 = ((int) s96VarR0.getLong(i24)) != 0;
                int i25 = iE26;
                boolean z8 = ((int) s96VarR0.getLong(i25)) != 0;
                int i26 = iE27;
                boolean z9 = ((int) s96VarR0.getLong(i26)) != 0;
                iE27 = i26;
                int i27 = iE28;
                boolean z10 = ((int) s96VarR0.getLong(i27)) != 0;
                iE28 = i27;
                int i28 = iE29;
                boolean z11 = ((int) s96VarR0.getLong(i28)) != 0;
                int i29 = iE30;
                um5 um5VarZ = t41.z(s96VarR0.t(i29));
                int i30 = iE31;
                h00 h00VarB = t41.b(s96VarR0.t(i30));
                int i31 = iE32;
                boolean z12 = ((int) s96VarR0.getLong(i31)) != 0;
                int i32 = iE33;
                String strT = s96VarR0.t(i32);
                int i33 = iE34;
                String strT2 = s96VarR0.t(i33);
                iE32 = i31;
                int i34 = iE35;
                long j10 = s96VarR0.getLong(i34);
                iE35 = i34;
                iE33 = i32;
                iE34 = i33;
                int i35 = iE36;
                boolean z13 = ((int) s96VarR0.getLong(i35)) != 0;
                int i36 = iE37;
                boolean z14 = ((int) s96VarR0.getLong(i36)) != 0;
                int i37 = iE38;
                boolean z15 = ((int) s96VarR0.getLong(i37)) != 0;
                int i38 = iE39;
                er3 er3VarS2 = t41.s(s96VarR0.t(i38));
                int i39 = iE40;
                er3 er3VarS3 = t41.s(s96VarR0.t(i39));
                int i40 = iE41;
                long j11 = s96VarR0.getLong(i40);
                iE41 = i40;
                int i41 = iE42;
                boolean z16 = ((int) s96VarR0.getLong(i41)) != 0;
                int i42 = iE43;
                long j12 = s96VarR0.getLong(i42);
                int i43 = iE44;
                long j13 = s96VarR0.getLong(i43);
                iE42 = i41;
                int i44 = iE45;
                jr3 jr3VarW2 = t41.w(s96VarR0.t(i44));
                iE45 = i44;
                iE43 = i42;
                iE44 = i43;
                int i45 = iE46;
                boolean z17 = ((int) s96VarR0.getLong(i45)) != 0;
                int i46 = iE47;
                long j14 = s96VarR0.getLong(i46);
                int i47 = iE48;
                long j15 = s96VarR0.getLong(i47);
                iE46 = i45;
                int i48 = iE49;
                long j16 = s96VarR0.getLong(i48);
                iE49 = i48;
                iE47 = i46;
                iE48 = i47;
                int i49 = iE50;
                boolean z18 = ((int) s96VarR0.getLong(i49)) != 0;
                int i50 = iE51;
                long j17 = s96VarR0.getLong(i50);
                int i51 = iE52;
                long j18 = s96VarR0.getLong(i51);
                iE50 = i49;
                iE51 = i50;
                iE52 = i51;
                int i52 = iE53;
                boolean z19 = ((int) s96VarR0.getLong(i52)) != 0;
                int i53 = iE54;
                long j19 = s96VarR0.getLong(i53);
                int i54 = iE55;
                boolean z20 = ((int) s96VarR0.getLong(i54)) != 0;
                iE55 = i54;
                int i55 = iE56;
                boolean z21 = ((int) s96VarR0.getLong(i55)) != 0;
                int i56 = iE57;
                zm5 zm5VarB = t41.B(s96VarR0.t(i56));
                int i57 = iE58;
                cn5 cn5VarD = t41.D(s96VarR0.t(i57));
                int i58 = iE59;
                dn5 dn5VarF = t41.F(s96VarR0.t(i58));
                iE59 = i58;
                int i59 = iE60;
                pq3 pq3VarQ = t41.q(s96VarR0.t(i59));
                iE60 = i59;
                int i60 = iE61;
                pq3 pq3VarQ2 = t41.q(s96VarR0.t(i60));
                iE61 = i60;
                iE57 = i56;
                iE58 = i57;
                int i61 = iE62;
                int i62 = (int) s96VarR0.getLong(i61);
                int i63 = iE63;
                pq3 pq3VarQ3 = t41.q(s96VarR0.t(i63));
                iE62 = i61;
                int i64 = iE64;
                pq3 pq3VarQ4 = t41.q(s96VarR0.t(i64));
                iE64 = i64;
                int i65 = iE65;
                pq3 pq3VarQ5 = t41.q(s96VarR0.t(i65));
                iE65 = i65;
                iE63 = i63;
                int i66 = iE66;
                float f2 = (float) s96VarR0.getDouble(i66);
                int i67 = iE67;
                float f3 = (float) s96VarR0.getDouble(i67);
                int i68 = iE68;
                boolean z22 = ((int) s96VarR0.getLong(i68)) != 0;
                int i69 = iE69;
                boolean z23 = ((int) s96VarR0.getLong(i69)) != 0;
                int i70 = iE70;
                boolean z24 = ((int) s96VarR0.getLong(i70)) != 0;
                int i71 = iE71;
                ep5 ep5VarI = t41.I(s96VarR0.t(i71));
                int i72 = iE72;
                boolean z25 = ((int) s96VarR0.getLong(i72)) != 0;
                int i73 = iE73;
                boolean z26 = ((int) s96VarR0.getLong(i73)) != 0;
                int i74 = iE74;
                pr1 pr1VarL = t41.l(s96VarR0.t(i74));
                iE73 = i73;
                iE74 = i74;
                int i75 = iE75;
                boolean z27 = ((int) s96VarR0.getLong(i75)) != 0;
                int i76 = iE76;
                long j20 = s96VarR0.getLong(i76);
                int i77 = iE77;
                boolean z28 = ((int) s96VarR0.getLong(i77)) != 0;
                int i78 = iE78;
                long j21 = s96VarR0.getLong(i78);
                int i79 = iE79;
                boolean z29 = ((int) s96VarR0.getLong(i79)) != 0;
                int i80 = iE80;
                long j22 = s96VarR0.getLong(i80);
                int i81 = iE81;
                boolean z30 = ((int) s96VarR0.getLong(i81)) != 0;
                int i82 = iE82;
                long j23 = s96VarR0.getLong(i82);
                int i83 = iE83;
                boolean z31 = ((int) s96VarR0.getLong(i83)) != 0;
                int i84 = iE84;
                er3 er3VarS4 = t41.s(s96VarR0.t(i84));
                int i85 = iE85;
                er3 er3VarS5 = t41.s(s96VarR0.t(i85));
                int i86 = iE86;
                gr3 gr3VarU = t41.u(s96VarR0.t(i86));
                iE86 = i86;
                int i87 = iE87;
                gr3 gr3VarU2 = t41.u(s96VarR0.t(i87));
                iE87 = i87;
                int i88 = iE88;
                long j24 = s96VarR0.getLong(i88);
                iE88 = i88;
                int i89 = iE89;
                long j25 = s96VarR0.getLong(i89);
                iE89 = i89;
                int i90 = iE90;
                long j26 = s96VarR0.getLong(i90);
                iE90 = i90;
                iE84 = i84;
                iE85 = i85;
                int i91 = iE91;
                boolean z32 = ((int) s96VarR0.getLong(i91)) != 0;
                int i92 = iE92;
                boolean z33 = ((int) s96VarR0.getLong(i92)) != 0;
                int i93 = iE93;
                boolean z34 = ((int) s96VarR0.getLong(i93)) != 0;
                iE93 = i93;
                int i94 = iE94;
                boolean z35 = ((int) s96VarR0.getLong(i94)) != 0;
                int i95 = iE95;
                long j27 = s96VarR0.getLong(i95);
                iE94 = i94;
                int i96 = iE96;
                boolean z36 = ((int) s96VarR0.getLong(i96)) != 0;
                int i97 = iE97;
                xo5 xo5VarH = t41.H(s96VarR0.t(i97));
                int i98 = iE98;
                gp5 gp5VarM = t41.M(s96VarR0.t(i98));
                int i99 = iE99;
                pq3 pq3VarQ6 = t41.q(s96VarR0.t(i99));
                iE99 = i99;
                int i100 = iE100;
                pq3 pq3VarQ7 = t41.q(s96VarR0.t(i100));
                iE100 = i100;
                int i101 = iE101;
                p11 p11VarD = t41.d(s96VarR0.t(i101));
                iE101 = i101;
                int i102 = iE102;
                float f4 = (float) s96VarR0.getDouble(i102);
                int i103 = iE103;
                float f5 = (float) s96VarR0.getDouble(i103);
                int i104 = iE104;
                jq3 jq3VarO = t41.o(s96VarR0.t(i104));
                int i105 = iE105;
                jq3 jq3VarO2 = t41.o(s96VarR0.t(i105));
                iE105 = i105;
                int i106 = iE106;
                h21 h21VarF = t41.f(s96VarR0.t(i106));
                iE106 = i106;
                int i107 = iE107;
                fp5 fp5VarK = t41.K(s96VarR0.t(i107));
                iE107 = i107;
                int i108 = iE108;
                pq3 pq3VarQ8 = t41.q(s96VarR0.t(i108));
                iE108 = i108;
                int i109 = iE109;
                uu6 uu6VarO = t41.O(s96VarR0.t(i109));
                iE109 = i109;
                int i110 = iE110;
                int i111 = iE111;
                k21 k21Var = new k21(j2, i4, x31VarJ, j21VarH, dv6VarS, cv6VarQ, z, ev6VarU, j3, j4, j5, z2, j6, z3, jr3VarW, f, er3VarS, j7, z4, z5, j8, z6, oe2VarM, j9, z7, z8, z9, z10, z11, um5VarZ, h00VarB, z12, strT, strT2, j10, z13, z14, z15, er3VarS2, er3VarS3, j11, z16, j12, j13, jr3VarW2, z17, j14, j15, j16, z18, j17, j18, z19, j19, z20, z21, zm5VarB, cn5VarD, dn5VarF, pq3VarQ, pq3VarQ2, i62, pq3VarQ3, pq3VarQ4, pq3VarQ5, f2, f3, z22, z23, z24, ep5VarI, z25, z26, pr1VarL, z27, j20, z28, j21, z29, j22, z30, j23, z31, er3VarS4, er3VarS5, gr3VarU, gr3VarU2, j24, j25, j26, z32, z33, z34, z35, j27, z36, xo5VarH, gp5VarM, pq3VarQ6, pq3VarQ7, p11VarD, f4, f5, jq3VarO, jq3VarO2, h21VarF, fp5VarK, pq3VarQ8, uu6VarO, (int) s96VarR0.getLong(i110), t41.y(s96VarR0.t(i111)));
                iE111 = i111;
                Object objC = wg4Var.c(s96VarR0.getLong(iE));
                if (objC == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                arrayList.add(new y31(k21Var, (List) objC));
                iE104 = i104;
                iE5 = i13;
                iE14 = i12;
                iE16 = i15;
                iE26 = i25;
                iE37 = i36;
                iE39 = i38;
                iE53 = i52;
                iE56 = i55;
                iE66 = i66;
                iE83 = i83;
                iE92 = i92;
                iE95 = i95;
                iE97 = i97;
                iE102 = i102;
                iE4 = i11;
                i3 = i6;
                iE13 = i10;
                iE15 = i14;
                iE19 = i18;
                iE22 = i21;
                iE25 = i24;
                iE29 = i28;
                iE30 = i29;
                iE31 = i30;
                iE36 = i35;
                iE38 = i37;
                iE40 = i39;
                iE54 = i53;
                iE67 = i67;
                iE68 = i68;
                iE69 = i69;
                iE70 = i70;
                iE71 = i71;
                iE72 = i72;
                iE75 = i75;
                iE76 = i76;
                iE77 = i77;
                iE78 = i78;
                iE79 = i79;
                iE80 = i80;
                iE81 = i81;
                iE82 = i82;
                iE91 = i91;
                iE96 = i96;
                iE98 = i98;
                iE103 = i103;
                iE2 = i9;
                iE3 = i7;
                iE110 = i110;
                i2 = i5;
                i = i8;
            }
            s96VarR0.close();
            return arrayList;
        } catch (Throwable th) {
            s96VarR0.close();
            throw th;
        }
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws IOException {
        String strE;
        float f;
        float f2;
        float fA;
        float f3;
        float f4;
        float fB;
        float[] fArr;
        Object value;
        float f5 = 0.0f;
        int i = 5;
        int i2 = 13;
        int i3 = 2;
        int i4 = 3;
        int i5 = 0;
        rp1 rp1Var = null;
        int i6 = 1;
        switch (this.U) {
            case 0:
                ((nx4) this.V).b((ts5) this.W);
                return mm7.a;
            case 1:
                j7 j7Var = (j7) this.V;
                q05 q05Var = (q05) this.W;
                nr6 nr6Var = (nr6) obj;
                nr6Var.getClass();
                tz6 tz6Var = j7Var.k;
                q05Var.getClass();
                int iOrdinal = nr6Var.ordinal();
                if (iOrdinal == 0) {
                    List list = hc6.b;
                    strE = hc6.e(0L, j7Var.w, ((n31) tz6Var.getValue()).b);
                } else if (iOrdinal == 1) {
                    strE = z50.a.f(0L, j7Var.w, ((n31) tz6Var.getValue()).b);
                } else if (iOrdinal != 2) {
                    List list2 = hc6.b;
                    strE = hc6.e(0L, j7Var.w, ((n31) tz6Var.getValue()).b);
                } else {
                    List list3 = x50.a;
                    strE = "add_application_intent/0/" + j7Var.w + "/" + ((n31) tz6Var.getValue()).b;
                }
                xq7.S(q05Var, strE);
                return mm7.a;
            case 2:
                dt7 dt7Var = (dt7) this.V;
                j7 j7Var2 = (j7) this.W;
                float fFloatValue = ((Float) obj).floatValue();
                dt7Var.d();
                xq7.I(j7Var2, new w6(j7Var2, fFloatValue, rp1Var, i3));
                return mm7.a;
            case 3:
                l8 l8Var = (l8) this.V;
                qz6 qz6Var = (qz6) this.W;
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(-642474396, true, new d71(6, l8Var, qz6Var)), 3);
                return mm7.a;
            case 4:
                ta taVar = (ta) this.V;
                cb cbVar = (cb) this.W;
                long j = ((qh2) obj).a;
                long jI = taVar.t1() ? p95.i(-1.0f, j) : p95.i(1.0f, j);
                cbVar.a(taVar.D0.k(Float.intBitsToFloat((int) (taVar.k0 == vd5.U ? jI & 4294967295L : jI >> 32))), 0.0f);
                return mm7.a;
            case 5:
                return new gw3((jb4) this.V, new o8(1, (eg) this.W));
            case 6:
                nr5 nr5Var = (nr5) this.V;
                nr5Var.setPositionProvider((or5) this.W);
                nr5Var.r();
                return new lg(0);
            case 7:
                ((u64) this.V).e0(((lu4) obj).c((lu4) this.W));
                return mm7.a;
            case 8:
                z83 z83Var = (z83) this.V;
                oq3 oq3Var = (oq3) this.W;
                ((Boolean) obj).booleanValue();
                z83Var.n(Boolean.valueOf(!oq3Var.e));
                return mm7.a;
            case 9:
                bx6 bx6Var = (bx6) this.V;
                qx0 qx0Var = (qx0) this.W;
                ((g44) obj).getClass();
                if (bx6Var != null) {
                    ((sb2) bx6Var).a();
                }
                qx0Var.n(new ou0(qx0Var, (rp1) null, 1));
                return mm7.a;
            case 10:
                qx0 qx0Var2 = (qx0) this.V;
                oy4 oy4Var = (oy4) this.W;
                ac7 ac7Var = (ac7) obj;
                ac7Var.getClass();
                oy4Var.setValue(ac7Var);
                String str = ac7Var.a.V;
                str.getClass();
                qx0Var2.n(new p5(qx0Var2, str, null, 26));
                return mm7.a;
            case 11:
                xx xxVar = (xx) this.V;
                yx yxVar = (yx) this.W;
                mm7 mm7Var = mm7.a;
                re7 re7Var = xxVar.i0;
                if (re7Var != null) {
                    re7Var.b();
                }
                xxVar.i0 = null;
                ei1 ei1Var = yxVar.c;
                if (ei1Var != null) {
                    ei1Var.e0(mm7Var);
                }
                yxVar.c = null;
                return mm7Var;
            case 12:
                hy hyVar = (hy) this.V;
                zj1 zj1Var = (zj1) this.W;
                hyVar.a(zj1Var);
                return new my(0, hyVar, zj1Var);
            case 13:
                ac7 ac7Var2 = (ac7) this.V;
                z83 z83Var2 = (z83) this.W;
                ac7 ac7Var3 = (ac7) obj;
                if (!oz3.d(ac7Var2, ac7Var3)) {
                    z83Var2.n(ac7Var3);
                }
                return mm7.a;
            case 14:
                sl5.s((sl5) obj, (tl5) this.V, 0, 0, ((q40) this.W).i0, 4);
                return mm7.a;
            case 15:
                zf zfVar = (zf) this.V;
                x80 x80Var = (x80) this.W;
                w64 w64Var = (w64) obj;
                w64Var.a();
                lj2.w(w64Var, zfVar, x80Var, 0.0f, null, 60);
                return mm7.a;
            case 16:
                ce5 ce5Var = (ce5) this.V;
                x80 x80Var2 = (x80) this.W;
                w64 w64Var2 = (w64) obj;
                w64Var2.a();
                lj2.w(w64Var2, ce5Var.a, x80Var2, 0.0f, null, 60);
                return mm7.a;
            case 17:
                ((d80) this.V).a.m((go1) this.W);
                return mm7.a;
            case 18:
                da0 da0Var = (da0) this.V;
                oy4 oy4Var2 = (oy4) this.W;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                RuntimeShader runtimeShader = da0Var.c;
                float[] fArr2 = da0Var.e;
                ji5 ji5Var = da0Var.h;
                float fFloatValue2 = ((Number) da0Var.i.e()).floatValue();
                rs1 rs1Var = (rs1) ((x83) oy4Var2.getValue()).c();
                float fFloatValue3 = ((Number) da0Var.l.e()).floatValue();
                boolean z = fFloatValue3 > fFloatValue2;
                if (!z) {
                    fFloatValue3 = fFloatValue2;
                }
                float fB2 = xu9.b(fFloatValue3, -0.3f, 1.2f);
                long j2 = z ? ((p95) da0Var.k.getValue()).a : ((p95) ji5Var.getValue()).a;
                if (!pt0.e(rs1Var) || Float.intBitsToFloat((int) (v66Var.l0 >> 32)) <= 0.0f || Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L)) <= 0.0f) {
                    f = fB2;
                } else {
                    x16 x16VarA = pt0.a(rs1Var);
                    long jC = x16VarA.c();
                    int i7 = (int) (jC >> 32);
                    int i8 = (int) (jC & 4294967295L);
                    f = fB2;
                    v66Var.D(hz4.b(Float.intBitsToFloat(i7) / Float.intBitsToFloat((int) (v66Var.l0 >> 32)), Float.intBitsToFloat(i8) / Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L))));
                    long j3 = j2 & 9223372034707292159L;
                    float fB3 = j3 != 9205357640488583168L ? xu9.b((Float.intBitsToFloat((int) (j2 >> 32)) - Float.intBitsToFloat(i7)) / ((x16VarA.c - x16VarA.a) / 2.0f), -1.0f, 1.0f) : 0.0f;
                    float fB4 = j3 != 9205357640488583168L ? xu9.b((Float.intBitsToFloat((int) (j2 & 4294967295L)) - Float.intBitsToFloat(i8)) / ((x16VarA.d - x16VarA.b) / 2.0f), -1.0f, 1.0f) : 0.0f;
                    v66Var.m((-1.5f) * fB3 * f);
                    v66Var.l(4.0f * fB4 * f);
                    v66Var.g(v66Var.n0.b() * 14.0f);
                }
                v66Var.r(((f < 0.0f ? 0.0f : f) * 0.006f) + 1.0f);
                v66Var.s((0.006f * (f < 0.0f ? 0.0f : f)) + 1.0f);
                v66Var.I((-(v66Var.n0.b() * 0.5f)) * (f < 0.0f ? 0.0f : f));
                if (Build.VERSION.SDK_INT < 33 || runtimeShader == 0) {
                    float fFloatValue4 = ((Number) da0Var.g.e()).floatValue();
                    if (fFloatValue4 <= 0.0f) {
                        fA = 0.0f;
                        f2 = 1.0f;
                    } else {
                        f2 = 1.0f;
                        fA = j33.a(fFloatValue4, 0.5f, 1.0f, (float) Math.sin(3.1415927f * fFloatValue4));
                    }
                    float f6 = (fA * 0.02f) + f2;
                    v66Var.r(v66Var.V * f6);
                    v66Var.s(v66Var.W * f6);
                } else {
                    tw6 tw6Var = da0Var.b;
                    if (!tw6Var.isEmpty() || fFloatValue2 > 0.0f) {
                        float[] fArr3 = da0Var.d;
                        int i9 = 0;
                        while (i9 < 3) {
                            ea0 ea0Var = (ea0) df1.I(i9, tw6Var);
                            if (ea0Var == null) {
                                int i10 = i9 * 4;
                                fArr3.getClass();
                                Arrays.fill(fArr3, i10, i10 + 4, f5);
                            } else {
                                long j4 = ea0Var.a;
                                float fFloatValue5 = ((Number) ea0Var.d.e()).floatValue();
                                float fA2 = ba0.c.a(fFloatValue5);
                                float f7 = ea0Var.b * fA2;
                                float fB5 = xu9.b(fFloatValue5 / (80.0f / ea0Var.c), f5, 1.0f) * uq1.b(1.0f, fA2, 0.65f, 0.35f) * (1.0f - nm2.b.a(fFloatValue5));
                                int i11 = i9 * 4;
                                fArr3[i11] = Float.intBitsToFloat((int) (j4 >> 32));
                                fArr3[i11 + 1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
                                fArr3[i11 + 2] = f7;
                                fArr3[i11 + 3] = fB5;
                            }
                            i9++;
                            oy4Var2 = oy4Var2;
                            f5 = f5;
                            tw6Var = tw6Var;
                        }
                        oy4 oy4Var3 = oy4Var2;
                        float f8 = f5;
                        float fB6 = v66Var.n0.b() * 36.0f;
                        if (fB6 < 1.0f) {
                            fB6 = 1.0f;
                        }
                        fArr3[12] = fB6;
                        fArr3[13] = v66Var.n0.b() * 2.5f;
                        long j5 = ((p95) ji5Var.getValue()).a;
                        boolean z2 = fFloatValue2 > f8 && (j5 & 9223372034707292159L) != 9205357640488583168L;
                        fArr3[14] = z2 ? Float.intBitsToFloat((int) (j5 >> 32)) : f8;
                        fArr3[15] = z2 ? Float.intBitsToFloat((int) (j5 & 4294967295L)) : f8;
                        fArr3[16] = f8;
                        if (!z2) {
                            fFloatValue2 = f8;
                        }
                        fArr3[17] = fFloatValue2;
                        float fB7 = v66Var.n0.b() * 56.0f;
                        if (fB7 < 1.0f) {
                            fB7 = 1.0f;
                        }
                        fArr3[18] = fB7;
                        fArr3[19] = v66Var.n0.b() * 2.5f;
                        rs1 rs1Var2 = (rs1) ((x83) oy4Var3.getValue()).c();
                        x16 x16VarA2 = pt0.a(rs1Var2);
                        float f9 = rs1Var2.c;
                        float f10 = rs1Var2.e;
                        float f11 = rs1Var2.d;
                        float fMin = Math.min(f9, f11) / 2.0f;
                        if (fMin < f8) {
                            fMin = f8;
                        }
                        if (rs1Var2.h || f10 >= f11 / 2.0f) {
                            f3 = f8;
                            f4 = 1.0f;
                            fB = f3;
                        } else {
                            float f12 = rs1Var2.f;
                            f3 = f8;
                            f4 = 1.0f;
                            fB = xu9.b(f12, f3, 1.0f);
                        }
                        float fB8 = xu9.b((fB + f4) * f10, f3, fMin);
                        fArr3[20] = x16VarA2.a;
                        fArr3[21] = x16VarA2.b;
                        fArr3[22] = x16VarA2.c;
                        fArr3[23] = x16VarA2.d;
                        fArr3[24] = fB8;
                        fArr3[25] = (fB * 1.6f) + 2.0f;
                        float fMax = Math.max(v66Var.n0.b() * 2.5f, v66Var.n0.b() * 2.5f) * 2.5f;
                        fArr3[26] = fMax < 1.0f ? 1.0f : fMax;
                        if (da0Var.f != null) {
                            fArr = fArr2;
                            if (!Arrays.equals(fArr3, fArr)) {
                            }
                            v66Var.k(da0Var.f);
                        } else {
                            fArr = fArr2;
                        }
                        for (int i12 = 0; i12 < 3; i12++) {
                            int i13 = i12 * 4;
                            runtimeShader.setFloatUniform(ba0.b[i12], fArr3[i13], fArr3[i13 + 1], fArr3[i13 + 2], fArr3[i13 + 3]);
                        }
                        runtimeShader.setFloatUniform("in_width", fArr3[12]);
                        runtimeShader.setFloatUniform("in_amplitude", fArr3[13]);
                        runtimeShader.setFloatUniform("in_hold", fArr3[14], fArr3[15], fArr3[16], fArr3[17]);
                        runtimeShader.setFloatUniform("in_holdWidth", fArr3[18]);
                        runtimeShader.setFloatUniform("in_holdAmp", fArr3[19]);
                        runtimeShader.setFloatUniform("in_rect", fArr3[20], fArr3[21], fArr3[22], fArr3[23]);
                        runtimeShader.setFloatUniform("in_cornerRadius", fArr3[24]);
                        runtimeShader.setFloatUniform("in_cornerPower", fArr3[25]);
                        runtimeShader.setFloatUniform("in_edgeFade", fArr3[26]);
                        bt.l(fArr3, fArr, 0, 0, (6 & 8) != 0 ? fArr3.length : 6);
                        RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(runtimeShader, "content");
                        renderEffectCreateRuntimeShaderEffect.getClass();
                        da0Var.f = new tg(renderEffectCreateRuntimeShaderEffect);
                        v66Var.k(da0Var.f);
                    } else {
                        v66Var.k(null);
                    }
                }
                return mm7.a;
            case 19:
                j6 j6Var = (j6) this.V;
                qz6 qz6Var2 = (qz6) this.W;
                j94 j94Var2 = (j94) obj;
                j94Var2.getClass();
                j94.g(j94Var2, null, new ij1(-1531936445, true, new ae0(j6Var, qz6Var2, i5)), 3);
                return mm7.a;
            case 20:
                ed0 ed0Var = (ed0) this.V;
                dz6 dz6Var = (dz6) this.W;
                WeakHashMap weakHashMap = ro0.a;
                synchronized (weakHashMap) {
                    if (weakHashMap.get(ed0Var) == dz6Var) {
                        weakHashMap.remove(ed0Var);
                    }
                    break;
                }
                return mm7.a;
            case 21:
                t7a.e((gr1) this.V, null, null, new e10((v92) this.W, ((Integer) obj).intValue(), rp1Var, i), 3);
                return mm7.a;
            case 22:
                tl5 tl5Var = (tl5) this.V;
                rs1 rs1Var3 = (rs1) this.W;
                sl5 sl5Var = (sl5) obj;
                sl5Var.getClass();
                sl5Var.i(tl5Var, ln4.i(rs1Var3.a), ln4.i(rs1Var3.b), 0.0f);
                return mm7.a;
            case 23:
                fi5 fi5Var = (fi5) this.V;
                qx0 qx0Var3 = (qx0) this.W;
                fi5Var.k(((Float) obj).floatValue());
                qx0Var3.o();
                return mm7.a;
            case 24:
                m85 m85Var = (m85) this.V;
                qz6 qz6Var3 = (qz6) this.W;
                j94 j94Var3 = (j94) obj;
                j94Var3.getClass();
                j94.g(j94Var3, null, new ij1(-1822063510, true, new u21(m85Var, qz6Var3, i5)), 3);
                j94.g(j94Var3, null, new ij1(-1973121631, true, new u21(m85Var, qz6Var3, i6)), 3);
                j94.g(j94Var3, null, new ij1(-25391198, true, new u21(m85Var, qz6Var3, i3)), 3);
                j94.g(j94Var3, null, new ij1(1922339235, true, new u21(m85Var, qz6Var3, i4)), 3);
                j94.g(j94Var3, null, new ij1(-424897628, true, new u21(m85Var, qz6Var3, 4)), 3);
                j94.g(j94Var3, null, new ij1(1522832805, true, new u21(m85Var, qz6Var3, i)), 3);
                return mm7.a;
            case 25:
                gi5 gi5Var = (gi5) this.V;
                x6 x6Var = (x6) this.W;
                j94 j94Var4 = (j94) obj;
                j94Var4.getClass();
                j94.g(j94Var4, null, new ij1(215756456, true, new d71(i2, gi5Var, x6Var)), 3);
                return mm7.a;
            case 26:
                return a(obj);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                t41 t41Var = (t41) this.V;
                List list4 = (List) this.W;
                ((l96) obj).getClass();
                list4.getClass();
                int i14 = 0;
                for (Object obj2 : list4) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        qz8.q();
                        throw null;
                    }
                    f89.g(t41Var.a, false, true, new k41(i14, 2, ((Number) obj2).longValue()));
                    i14 = i15;
                }
                return mm7.a;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                p61 p61Var = (p61) this.V;
                oy4 oy4Var4 = (oy4) this.W;
                ((Boolean) obj).getClass();
                xq7.I(p61Var, new n61(!((l61) oy4Var4.getValue()).b, p61Var, (rp1) null));
                return mm7.a;
            default:
                c71 c71Var = (c71) this.V;
                Context context = (Context) this.W;
                Uri uri = (Uri) obj;
                context.getClass();
                if (uri != null) {
                    Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_id", "display_name", "photo_uri"}, null, null, null);
                    try {
                        if (cursorQuery != null) {
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    String string = cursorQuery.getString(0);
                                    String string2 = cursorQuery.getString(1);
                                    string.getClass();
                                    String strB = xq7.B(context, string);
                                    tz6 tz6Var2 = c71Var.f;
                                    do {
                                        value = tz6Var2.getValue();
                                    } while (!tz6Var2.j(value, mr6.a((mr6) value, 0L, string2, strB, null, null, null, null, 0, 67102719)));
                                }
                            } catch (Exception unused) {
                                Toast.makeText(context, context.getString(R.string.add_contact_read_permission_error), 0).show();
                            }
                            cursorQuery.close();
                        }
                        break;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ip8.a(cursorQuery, th);
                            throw th2;
                        }
                    }
                }
                return mm7.a;
        }
    }
}
