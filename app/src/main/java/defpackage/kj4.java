package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kj4 extends rr4 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kj4(int i, int i2, int i3) {
        super(i, i2);
        this.c = i3;
    }

    @Override // defpackage.rr4
    public final void a(n83 n83Var) {
        int i = this.c;
        n83Var.getClass();
        switch (i) {
            case 0:
                n83Var.m("ALTER TABLE CardItem \nADD COLUMN player_thinner_cover_border INTEGER NOT NULL DEFAULT 0");
                break;
            case 1:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN charge_indicator_color_combination_one_id INTEGER NOT NULL DEFAULT 10");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN charge_indicator_color_combination_two_id INTEGER NOT NULL DEFAULT 4");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN charge_indicator_color_combination_button_id INTEGER NOT NULL DEFAULT 0");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN charge_indicator_color_combination_button_is_default INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN charge_indicator_is_vibration_enabled INTEGER NOT NULL DEFAULT 1");
                break;
            case 2:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN timer_color_combination_time_id INTEGER NOT NULL DEFAULT 0");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN timer_color_combination_one_id INTEGER NOT NULL DEFAULT 0");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN timer_color_combination_one_is_default INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN timer_color_combination_two_id INTEGER NOT NULL DEFAULT 0");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN timer_color_combination_two_is_default INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN timer_is_vibration_enabled INTEGER NOT NULL DEFAULT 1");
                break;
            case 3:
                n83Var.m("ALTER TABLE CardItem \nADD COLUMN barcode_flip_barcode INTEGER NOT NULL DEFAULT 0");
                break;
            case 4:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_background_type TEXT NOT NULL DEFAULT 'NONE'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_capsule_left_shape TEXT NOT NULL DEFAULT 'STAR'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_capsule_right_shape TEXT NOT NULL DEFAULT 'PILL'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_capsule_use_own_params INTEGER NOT NULL DEFAULT 0");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_capsule_right_icon_type TEXT NOT NULL DEFAULT 'APP_ICON'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_capsule_left_combination_id INTEGER NOT NULL DEFAULT 4");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_capsule_right_combination_id INTEGER NOT NULL DEFAULT 4");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_capsule_use_cover_colors INTEGER NOT NULL DEFAULT 0");
                break;
            case 5:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_is_seekbar_enabled INTEGER NOT NULL DEFAULT 0");
                break;
            case 6:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN charge_capsule_right_content_id INTEGER NOT NULL DEFAULT 4");
                break;
            case 7:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN charge_capsule_left_content_id INTEGER NOT NULL DEFAULT 0");
                break;
            case 8:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_disable_duration INTEGER NOT NULL DEFAULT 0");
                break;
            case 9:
                n83Var.m("ALTER TABLE Shortcut ADD COLUMN intent_data_extras_key_one TEXT NOT NULL DEFAULT ''");
                n83Var.m("ALTER TABLE Shortcut ADD COLUMN intent_data_extras_value_one TEXT NOT NULL DEFAULT ''");
                n83Var.m("ALTER TABLE Shortcut ADD COLUMN intent_data_broadcast_action TEXT NOT NULL DEFAULT ''");
                n83Var.m("ALTER TABLE Shortcut ADD COLUMN intent_icon_name TEXT NOT NULL DEFAULT ''");
                n83Var.m("ALTER TABLE Shortcut ADD COLUMN intent_icon_type INTEGER NOT NULL DEFAULT 0");
                break;
            case 10:
                break;
            case 11:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN charge_show_f INTEGER NOT NULL DEFAULT 0");
                break;
            case 12:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN progress_right_content_id INTEGER NOT NULL DEFAULT 0");
                break;
            case 13:
                n83Var.m("UPDATE CardItem SET gesture = 'TAP' WHERE gesture = 'NONE' AND card_is_dynamic = 0");
                break;
            case 14:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN is_start_position INTEGER NOT NULL DEFAULT 0");
                break;
            case 15:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_mode TEXT NOT NULL DEFAULT 'COMPACT'");
                break;
            case 16:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_slider_type TEXT NOT NULL DEFAULT 'NORMAL'");
                break;
            case 17:
                n83Var.m("CREATE TABLE IF NOT EXISTS `NotificationApp` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,`package_name` TEXT NOT NULL)");
                break;
            case 18:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN card_theme INTEGER NOT NULL DEFAULT 0");
                break;
            case 19:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN picture_icon_shape TEXT NOT NULL DEFAULT 'SQUARE'");
                break;
            case 20:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_left_icon_style TEXT NOT NULL DEFAULT 'FILLED'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_right_icon_style TEXT NOT NULL DEFAULT 'FILLED'");
                break;
            case 21:
                v48.c(n83Var, "player_rotate_album", "player_capsule_left_combination_id", "player_capsule_right_combination_id");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_left_day_color_id INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_left_day_color_is_default INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_left_night_color_id INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_left_night_color_is_default INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_right_day_color_id INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_right_day_color_is_default INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_right_night_color_id INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_right_night_color_is_default INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem RENAME COLUMN player_capsule_use_own_params TO minimized_use_own_settings");
                n83Var.m("ALTER TABLE CardItem RENAME COLUMN player_capsule_left_shape TO minimized_left_shape");
                n83Var.m("ALTER TABLE CardItem RENAME COLUMN player_capsule_right_shape TO minimized_right_shape");
                n83Var.m("ALTER TABLE CardItem RENAME COLUMN charge_capsule_right_content_id TO minimized_right_content_id");
                n83Var.m("ALTER TABLE CardItem RENAME COLUMN charge_capsule_left_content_id TO minimized_left_content_id");
                break;
            case 22:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN card_vibration_enabled INTEGER NOT NULL DEFAULT 1");
                v48.c(n83Var, "timer_is_vibration_enabled", "charge_indicator_is_vibration_enabled", "progress_is_vibration_enabled", "player_vibration", "shortcuts_vibration", "slider_vibration");
                break;
            case 23:
                n83Var.m("ALTER TABLE CardItem RENAME COLUMN player_cover_shape TO card_left_shape");
                n83Var.m("ALTER TABLE CardItem RENAME COLUMN player_buttons_shape TO card_right_shape");
                v48.c(n83Var, "progress_icon_shape", "picture_icon_shape");
                break;
            case 24:
                v48.c(n83Var, "toggle_shape");
                break;
            case 25:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_background_alpha REAL NOT NULL DEFAULT 1.0");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_background_blur REAL NOT NULL DEFAULT 0.0");
                break;
            case 26:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_left_effect TEXT NOT NULL DEFAULT 'NO_EFFECT'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_right_effect TEXT NOT NULL DEFAULT 'NO_EFFECT'");
                break;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_button_icons TEXT NOT NULL DEFAULT 'DEFAULT'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_button_style TEXT NOT NULL DEFAULT 'DESIGN_1'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_cover_effect TEXT NOT NULL DEFAULT 'NO_EFFECT'");
                break;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_slider_effect TEXT NOT NULL DEFAULT 'NO_EFFECT'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_background_effect TEXT NOT NULL DEFAULT 'NO_EFFECT'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_buttons_effect TEXT NOT NULL DEFAULT 'NO_EFFECT'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_text_effect TEXT NOT NULL DEFAULT 'NO_EFFECT'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_cover_app_icon INTEGER NOT NULL DEFAULT 0");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_app_name INTEGER NOT NULL DEFAULT 0");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_card_equalizer_animation INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN text_size INTEGER NOT NULL DEFAULT 0");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_flip_cover INTEGER NOT NULL DEFAULT 0");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_cover_style TEXT NOT NULL DEFAULT 'STYLE_0'");
                n83Var.m("UPDATE CardItem SET player_cover_style = CASE\n    WHEN card_left_shape = 'NONE' THEN 'NO_COVER'\n    WHEN player_thinner_cover_border = 1 THEN 'STYLE_1'\n    ELSE 'STYLE_0'\nEND");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN card_button_style TEXT NOT NULL DEFAULT 'FILLED'");
                n83Var.m("UPDATE CardItem SET\n    minimized_left_icon_style = CASE minimized_left_icon_style\n        WHEN 'FILLED' THEN 'TONAL'\n        WHEN 'CUTOUT' THEN 'FILLED'\n        ELSE minimized_left_icon_style\n    END,\n    minimized_right_icon_style = CASE minimized_right_icon_style\n        WHEN 'FILLED' THEN 'TONAL'\n        WHEN 'CUTOUT' THEN 'FILLED'\n        ELSE minimized_right_icon_style\n    END");
                n83Var.m("UPDATE CardItem SET position = 6 WHERE type = 'BATTERY' AND card_is_dynamic = 1");
                break;
            default:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_left_anim_speed REAL NOT NULL DEFAULT 1.0");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_right_anim_speed REAL NOT NULL DEFAULT 1.0");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_left_icon_animation TEXT NOT NULL DEFAULT 'DEFAULT'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN minimized_right_icon_animation TEXT NOT NULL DEFAULT 'DEFAULT'");
                break;
        }
    }
}
