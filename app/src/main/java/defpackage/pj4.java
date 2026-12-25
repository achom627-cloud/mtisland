package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pj4 extends fq2 {
    public final /* synthetic */ MIRepository_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj4(MIRepository_Impl mIRepository_Impl) {
        super(48, "8e98d98f6adcbaa21e267819d0ce4e98", "a437d46d5b891aa4dffc69f810219afb");
        this.d = mIRepository_Impl;
    }

    @Override // defpackage.fq2
    public final void a(l96 l96Var) {
        l96Var.getClass();
        dz9.b(l96Var, "CREATE TABLE IF NOT EXISTS `CardItem` (`card_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `position` INTEGER NOT NULL, `type` TEXT NOT NULL, `gesture` TEXT NOT NULL, `slider_type` TEXT NOT NULL, `slider_toggle_type` TEXT NOT NULL, `slider_dynamic_animation` INTEGER NOT NULL, `slider_ui_type` TEXT NOT NULL, `slider_hide_card_duration` INTEGER NOT NULL, `slider_track_color_combination` INTEGER NOT NULL, `slider_color_combination_id` INTEGER NOT NULL, `slider_color_is_default` INTEGER NOT NULL, `toggle_color_combination_id` INTEGER NOT NULL, `toggle_color_is_default` INTEGER NOT NULL, `shortcuts_icon_type` TEXT NOT NULL, `shortcuts_scale` REAL NOT NULL, `shortcuts_shape_type` TEXT NOT NULL, `shortcuts_color_combination_id` INTEGER NOT NULL, `shortcuts_color_is_default` INTEGER NOT NULL, `shortcuts_collapse_on_click` INTEGER NOT NULL, `player_color_combination_id` INTEGER NOT NULL, `player_color_is_default` INTEGER NOT NULL, `player_disable_duration` TEXT NOT NULL, `player_card_disable_duration` INTEGER NOT NULL, `player_hide_when_paused` INTEGER NOT NULL, `player_dynamic_animation` INTEGER NOT NULL, `player_use_cover_colors` INTEGER NOT NULL, `player_thinner_cover_border` INTEGER NOT NULL, `player_show_equalizer` INTEGER NOT NULL, `player_app_indicator_type` TEXT NOT NULL, `barcode_type` TEXT NOT NULL, `barcode_flip_barcode` INTEGER NOT NULL, `barcode_barcode` TEXT NOT NULL, `barcode_label` TEXT NOT NULL, `barcode_color_combination_id` INTEGER NOT NULL, `barcode_color_is_default` INTEGER NOT NULL, `card_is_enabled` INTEGER NOT NULL, `card_is_dynamic` INTEGER NOT NULL, `card_left_shape` TEXT NOT NULL, `card_right_shape` TEXT NOT NULL, `progress_icon_color_combination_id` INTEGER NOT NULL, `progress_icon_color_is_default` INTEGER NOT NULL, `progress_progress_color_combination_id` INTEGER NOT NULL, `progress_track_color_combination_id` INTEGER NOT NULL, `progress_icon_type` TEXT NOT NULL, `slider_hide_volume` INTEGER NOT NULL, `charge_indicator_color_combination_one_id` INTEGER NOT NULL, `charge_indicator_color_combination_two_id` INTEGER NOT NULL, `charge_indicator_color_combination_button_id` INTEGER NOT NULL, `charge_indicator_color_combination_button_is_default` INTEGER NOT NULL, `timer_color_combination_time_id` INTEGER NOT NULL, `timer_color_combination_one_id` INTEGER NOT NULL, `timer_color_combination_one_is_default` INTEGER NOT NULL, `timer_color_combination_two_id` INTEGER NOT NULL, `timer_color_combination_two_is_default` INTEGER NOT NULL, `card_vibration_enabled` INTEGER NOT NULL DEFAULT 1, `player_card_background_type` TEXT NOT NULL, `player_card_button_icons` TEXT NOT NULL, `player_card_button_style` TEXT NOT NULL, `player_card_cover_effect` TEXT NOT NULL, `player_card_text_effect` TEXT NOT NULL, `text_size` INTEGER NOT NULL, `player_card_slider_effect` TEXT NOT NULL, `player_card_background_effect` TEXT NOT NULL, `player_card_buttons_effect` TEXT NOT NULL, `player_card_background_alpha` REAL NOT NULL, `player_card_background_blur` REAL NOT NULL, `player_card_cover_app_icon` INTEGER NOT NULL, `player_card_app_name` INTEGER NOT NULL, `player_card_equalizer_animation` INTEGER NOT NULL, `player_capsule_right_icon_type` TEXT NOT NULL, `player_flip_cover` INTEGER NOT NULL, `player_rotate_cover` INTEGER NOT NULL DEFAULT 0, `player_cover_style` TEXT NOT NULL, `minimized_use_own_settings` INTEGER NOT NULL, `minimized_left_day_color_id` INTEGER NOT NULL DEFAULT 1, `minimized_left_day_color_is_default` INTEGER NOT NULL DEFAULT 1, `minimized_left_night_color_id` INTEGER NOT NULL DEFAULT 1, `minimized_left_night_color_is_default` INTEGER NOT NULL DEFAULT 1, `minimized_right_day_color_id` INTEGER NOT NULL DEFAULT 1, `minimized_right_day_color_is_default` INTEGER NOT NULL DEFAULT 1, `minimized_right_night_color_id` INTEGER NOT NULL DEFAULT 1, `minimized_right_night_color_is_default` INTEGER NOT NULL DEFAULT 1, `minimized_left_shape` TEXT NOT NULL, `minimized_right_shape` TEXT NOT NULL, `minimized_left_icon_style` TEXT NOT NULL, `minimized_right_icon_style` TEXT NOT NULL, `minimized_left_content_id` INTEGER NOT NULL, `minimized_right_content_id` INTEGER NOT NULL, `card_theme` INTEGER NOT NULL, `player_capsule_use_cover_colors` INTEGER NOT NULL, `player_capsule_right_use_cover_colors` INTEGER NOT NULL DEFAULT 1, `player_is_seekbar_enabled` INTEGER NOT NULL, `charge_show_f` INTEGER NOT NULL, `progress_right_content_id` INTEGER NOT NULL, `is_start_position` INTEGER NOT NULL, `player_mode` TEXT NOT NULL, `player_slider_type` TEXT NOT NULL, `minimized_left_effect` TEXT NOT NULL, `minimized_right_effect` TEXT NOT NULL, `card_button_style` TEXT NOT NULL, `minimized_left_anim_speed` REAL NOT NULL DEFAULT 1.0, `minimized_right_anim_speed` REAL NOT NULL DEFAULT 1.0, `minimized_left_icon_animation` TEXT NOT NULL DEFAULT 'DEFAULT', `minimized_right_icon_animation` TEXT NOT NULL DEFAULT 'DEFAULT', `card_design` TEXT NOT NULL DEFAULT 'CLASSIC', `player_slider_layout` TEXT NOT NULL DEFAULT 'INLINE', `shortcuts_icon_effect` TEXT NOT NULL DEFAULT 'NO_EFFECT', `slider_orientation` TEXT NOT NULL DEFAULT 'HORIZONTAL', `net_speed_threshold` INTEGER NOT NULL DEFAULT 5, `net_speed_unit` TEXT NOT NULL DEFAULT 'BITS')");
        dz9.b(l96Var, "CREATE TABLE IF NOT EXISTS `Shortcut` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `card_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `type` TEXT NOT NULL, `scale` REAL NOT NULL, `collapse_on_click` INTEGER NOT NULL, `vibration` INTEGER NOT NULL, `shape_type` TEXT NOT NULL, `icon_type` TEXT NOT NULL, `color_combination_id` INTEGER NOT NULL, `color_combination_is_default` INTEGER NOT NULL, `contact_label` TEXT, `phone_number` TEXT, `contact_photo_uri` TEXT, `intent_string` TEXT, `intent_data_extras_key_one` TEXT NOT NULL, `intent_data_extras_value_one` TEXT NOT NULL, `intent_data_broadcast_action` TEXT NOT NULL, `intent_icon_name` TEXT NOT NULL, `intent_icon_type` INTEGER NOT NULL)");
        dz9.b(l96Var, "CREATE TABLE IF NOT EXISTS `ColorCombination` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `foreground_color_day` INTEGER NOT NULL, `background_color_day` INTEGER NOT NULL, `foreground_color_night` INTEGER, `background_color_night` INTEGER)");
        dz9.b(l96Var, "CREATE TABLE IF NOT EXISTS `ColorCombinationPlayer` (`id` INTEGER NOT NULL, `color_one` INTEGER NOT NULL, `color_two` INTEGER NOT NULL, `color_three` INTEGER NOT NULL, `color_one_night` INTEGER, `color_two_night` INTEGER, `color_three_night` INTEGER, PRIMARY KEY(`id`))");
        dz9.b(l96Var, "CREATE TABLE IF NOT EXISTS `ColorCombinationOneDayNight` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `color_one_day` INTEGER NOT NULL, `color_one_night` INTEGER)");
        dz9.b(l96Var, "CREATE TABLE IF NOT EXISTS `ColorCombinationSingle` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `color_day` INTEGER NOT NULL)");
        dz9.b(l96Var, "CREATE TABLE IF NOT EXISTS `UnselectedApp` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `package_name` TEXT NOT NULL, `card_id` INTEGER NOT NULL)");
        dz9.b(l96Var, "CREATE TABLE IF NOT EXISTS `NotificationApp` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `package_name` TEXT NOT NULL)");
        dz9.b(l96Var, "CREATE TABLE IF NOT EXISTS `Note` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `text` TEXT NOT NULL, `audio_path` TEXT, `duration_ms` INTEGER NOT NULL, `created_at` INTEGER NOT NULL, `updated_at` INTEGER NOT NULL)");
        dz9.b(l96Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        dz9.b(l96Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8e98d98f6adcbaa21e267819d0ce4e98')");
    }

    @Override // defpackage.fq2
    public final void b(l96 l96Var) {
        l96Var.getClass();
        dz9.b(l96Var, "DROP TABLE IF EXISTS `CardItem`");
        dz9.b(l96Var, "DROP TABLE IF EXISTS `Shortcut`");
        dz9.b(l96Var, "DROP TABLE IF EXISTS `ColorCombination`");
        dz9.b(l96Var, "DROP TABLE IF EXISTS `ColorCombinationPlayer`");
        dz9.b(l96Var, "DROP TABLE IF EXISTS `ColorCombinationOneDayNight`");
        dz9.b(l96Var, "DROP TABLE IF EXISTS `ColorCombinationSingle`");
        dz9.b(l96Var, "DROP TABLE IF EXISTS `UnselectedApp`");
        dz9.b(l96Var, "DROP TABLE IF EXISTS `NotificationApp`");
        dz9.b(l96Var, "DROP TABLE IF EXISTS `Note`");
    }

    @Override // defpackage.fq2
    public final void c(l96 l96Var) {
        l96Var.getClass();
    }

    @Override // defpackage.fq2
    public final void d(l96 l96Var) {
        l96Var.getClass();
        f04 f04VarD = this.d.d();
        gj7 gj7Var = f04VarD.b;
        gj7Var.getClass();
        s96 s96VarR0 = l96Var.r0("PRAGMA query_only");
        try {
            s96VarR0.m0();
            boolean zY = s96VarR0.Y();
            q4a.c(s96VarR0, null);
            if (!zY) {
                dz9.b(l96Var, "PRAGMA temp_store = MEMORY");
                dz9.b(l96Var, "PRAGMA recursive_triggers = 1");
                dz9.b(l96Var, "DROP TABLE IF EXISTS room_table_modification_log");
                if (gj7Var.d) {
                    dz9.b(l96Var, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    dz9.b(l96Var, y27.r("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""));
                }
                i95 i95Var = gj7Var.h;
                ReentrantLock reentrantLock = i95Var.a;
                reentrantLock.lock();
                try {
                    i95Var.d = true;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            synchronized (f04VarD.h) {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                q4a.c(s96VarR0, th2);
                throw th3;
            }
        }
    }

    @Override // defpackage.fq2
    public final void e(l96 l96Var) {
        l96Var.getClass();
    }

    @Override // defpackage.fq2
    public final void f(l96 l96Var) {
        l96Var.getClass();
        pd4 pd4VarG = qz8.g();
        s96 s96VarR0 = l96Var.r0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (s96VarR0.m0()) {
            try {
                pd4VarG.add(s96VarR0.t(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    q4a.c(s96VarR0, th);
                    throw th2;
                }
            }
        }
        q4a.c(s96VarR0, null);
        ListIterator listIterator = qz8.f(pd4VarG).listIterator(0);
        while (true) {
            hk3 hk3Var = (hk3) listIterator;
            if (!hk3Var.hasNext()) {
                return;
            }
            String str = (String) hk3Var.next();
            if (y27.t(str, "room_fts_content_sync_", false)) {
                dz9.b(l96Var, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    @Override // defpackage.fq2
    public final e86 g(l96 l96Var) {
        l96Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("card_id", new q77("card_id", "INTEGER", true, 1, null, 1));
        linkedHashMap.put("position", new q77("position", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("type", new q77("type", "TEXT", true, 0, null, 1));
        linkedHashMap.put("gesture", new q77("gesture", "TEXT", true, 0, null, 1));
        linkedHashMap.put("slider_type", new q77("slider_type", "TEXT", true, 0, null, 1));
        linkedHashMap.put("slider_toggle_type", new q77("slider_toggle_type", "TEXT", true, 0, null, 1));
        linkedHashMap.put("slider_dynamic_animation", new q77("slider_dynamic_animation", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("slider_ui_type", new q77("slider_ui_type", "TEXT", true, 0, null, 1));
        linkedHashMap.put("slider_hide_card_duration", new q77("slider_hide_card_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("slider_track_color_combination", new q77("slider_track_color_combination", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("slider_color_combination_id", new q77("slider_color_combination_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("slider_color_is_default", new q77("slider_color_is_default", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("toggle_color_combination_id", new q77("toggle_color_combination_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("toggle_color_is_default", new q77("toggle_color_is_default", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("shortcuts_icon_type", new q77("shortcuts_icon_type", "TEXT", true, 0, null, 1));
        linkedHashMap.put("shortcuts_scale", new q77("shortcuts_scale", "REAL", true, 0, null, 1));
        linkedHashMap.put("shortcuts_shape_type", new q77("shortcuts_shape_type", "TEXT", true, 0, null, 1));
        linkedHashMap.put("shortcuts_color_combination_id", new q77("shortcuts_color_combination_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("shortcuts_color_is_default", new q77("shortcuts_color_is_default", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("shortcuts_collapse_on_click", new q77("shortcuts_collapse_on_click", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_color_combination_id", new q77("player_color_combination_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_color_is_default", new q77("player_color_is_default", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_disable_duration", new q77("player_disable_duration", "TEXT", true, 0, null, 1));
        linkedHashMap.put("player_card_disable_duration", new q77("player_card_disable_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_hide_when_paused", new q77("player_hide_when_paused", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_dynamic_animation", new q77("player_dynamic_animation", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_use_cover_colors", new q77("player_use_cover_colors", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_thinner_cover_border", new q77("player_thinner_cover_border", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_show_equalizer", new q77("player_show_equalizer", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_app_indicator_type", new q77("player_app_indicator_type", "TEXT", true, 0, null, 1));
        linkedHashMap.put("barcode_type", new q77("barcode_type", "TEXT", true, 0, null, 1));
        linkedHashMap.put("barcode_flip_barcode", new q77("barcode_flip_barcode", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("barcode_barcode", new q77("barcode_barcode", "TEXT", true, 0, null, 1));
        linkedHashMap.put("barcode_label", new q77("barcode_label", "TEXT", true, 0, null, 1));
        linkedHashMap.put("barcode_color_combination_id", new q77("barcode_color_combination_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("barcode_color_is_default", new q77("barcode_color_is_default", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("card_is_enabled", new q77("card_is_enabled", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("card_is_dynamic", new q77("card_is_dynamic", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("card_left_shape", new q77("card_left_shape", "TEXT", true, 0, null, 1));
        linkedHashMap.put("card_right_shape", new q77("card_right_shape", "TEXT", true, 0, null, 1));
        linkedHashMap.put("progress_icon_color_combination_id", new q77("progress_icon_color_combination_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("progress_icon_color_is_default", new q77("progress_icon_color_is_default", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("progress_progress_color_combination_id", new q77("progress_progress_color_combination_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("progress_track_color_combination_id", new q77("progress_track_color_combination_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("progress_icon_type", new q77("progress_icon_type", "TEXT", true, 0, null, 1));
        linkedHashMap.put("slider_hide_volume", new q77("slider_hide_volume", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("charge_indicator_color_combination_one_id", new q77("charge_indicator_color_combination_one_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("charge_indicator_color_combination_two_id", new q77("charge_indicator_color_combination_two_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("charge_indicator_color_combination_button_id", new q77("charge_indicator_color_combination_button_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("charge_indicator_color_combination_button_is_default", new q77("charge_indicator_color_combination_button_is_default", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("timer_color_combination_time_id", new q77("timer_color_combination_time_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("timer_color_combination_one_id", new q77("timer_color_combination_one_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("timer_color_combination_one_is_default", new q77("timer_color_combination_one_is_default", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("timer_color_combination_two_id", new q77("timer_color_combination_two_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("timer_color_combination_two_is_default", new q77("timer_color_combination_two_is_default", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("card_vibration_enabled", new q77("card_vibration_enabled", "INTEGER", true, 0, "1", 1));
        linkedHashMap.put("player_card_background_type", new q77("player_card_background_type", "TEXT", true, 0, null, 1));
        linkedHashMap.put("player_card_button_icons", new q77("player_card_button_icons", "TEXT", true, 0, null, 1));
        linkedHashMap.put("player_card_button_style", new q77("player_card_button_style", "TEXT", true, 0, null, 1));
        linkedHashMap.put("player_card_cover_effect", new q77("player_card_cover_effect", "TEXT", true, 0, null, 1));
        linkedHashMap.put("player_card_text_effect", new q77("player_card_text_effect", "TEXT", true, 0, null, 1));
        linkedHashMap.put("text_size", new q77("text_size", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_card_slider_effect", new q77("player_card_slider_effect", "TEXT", true, 0, null, 1));
        linkedHashMap.put("player_card_background_effect", new q77("player_card_background_effect", "TEXT", true, 0, null, 1));
        linkedHashMap.put("player_card_buttons_effect", new q77("player_card_buttons_effect", "TEXT", true, 0, null, 1));
        linkedHashMap.put("player_card_background_alpha", new q77("player_card_background_alpha", "REAL", true, 0, null, 1));
        linkedHashMap.put("player_card_background_blur", new q77("player_card_background_blur", "REAL", true, 0, null, 1));
        linkedHashMap.put("player_card_cover_app_icon", new q77("player_card_cover_app_icon", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_card_app_name", new q77("player_card_app_name", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_card_equalizer_animation", new q77("player_card_equalizer_animation", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_capsule_right_icon_type", new q77("player_capsule_right_icon_type", "TEXT", true, 0, null, 1));
        linkedHashMap.put("player_flip_cover", new q77("player_flip_cover", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_rotate_cover", new q77("player_rotate_cover", "INTEGER", true, 0, "0", 1));
        linkedHashMap.put("player_cover_style", new q77("player_cover_style", "TEXT", true, 0, null, 1));
        linkedHashMap.put("minimized_use_own_settings", new q77("minimized_use_own_settings", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("minimized_left_day_color_id", new q77("minimized_left_day_color_id", "INTEGER", true, 0, "1", 1));
        linkedHashMap.put("minimized_left_day_color_is_default", new q77("minimized_left_day_color_is_default", "INTEGER", true, 0, "1", 1));
        linkedHashMap.put("minimized_left_night_color_id", new q77("minimized_left_night_color_id", "INTEGER", true, 0, "1", 1));
        linkedHashMap.put("minimized_left_night_color_is_default", new q77("minimized_left_night_color_is_default", "INTEGER", true, 0, "1", 1));
        linkedHashMap.put("minimized_right_day_color_id", new q77("minimized_right_day_color_id", "INTEGER", true, 0, "1", 1));
        linkedHashMap.put("minimized_right_day_color_is_default", new q77("minimized_right_day_color_is_default", "INTEGER", true, 0, "1", 1));
        linkedHashMap.put("minimized_right_night_color_id", new q77("minimized_right_night_color_id", "INTEGER", true, 0, "1", 1));
        linkedHashMap.put("minimized_right_night_color_is_default", new q77("minimized_right_night_color_is_default", "INTEGER", true, 0, "1", 1));
        linkedHashMap.put("minimized_left_shape", new q77("minimized_left_shape", "TEXT", true, 0, null, 1));
        linkedHashMap.put("minimized_right_shape", new q77("minimized_right_shape", "TEXT", true, 0, null, 1));
        linkedHashMap.put("minimized_left_icon_style", new q77("minimized_left_icon_style", "TEXT", true, 0, null, 1));
        linkedHashMap.put("minimized_right_icon_style", new q77("minimized_right_icon_style", "TEXT", true, 0, null, 1));
        linkedHashMap.put("minimized_left_content_id", new q77("minimized_left_content_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("minimized_right_content_id", new q77("minimized_right_content_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("card_theme", new q77("card_theme", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_capsule_use_cover_colors", new q77("player_capsule_use_cover_colors", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_capsule_right_use_cover_colors", new q77("player_capsule_right_use_cover_colors", "INTEGER", true, 0, "1", 1));
        linkedHashMap.put("player_is_seekbar_enabled", new q77("player_is_seekbar_enabled", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("charge_show_f", new q77("charge_show_f", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("progress_right_content_id", new q77("progress_right_content_id", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("is_start_position", new q77("is_start_position", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("player_mode", new q77("player_mode", "TEXT", true, 0, null, 1));
        linkedHashMap.put("player_slider_type", new q77("player_slider_type", "TEXT", true, 0, null, 1));
        linkedHashMap.put("minimized_left_effect", new q77("minimized_left_effect", "TEXT", true, 0, null, 1));
        linkedHashMap.put("minimized_right_effect", new q77("minimized_right_effect", "TEXT", true, 0, null, 1));
        linkedHashMap.put("card_button_style", new q77("card_button_style", "TEXT", true, 0, null, 1));
        linkedHashMap.put("minimized_left_anim_speed", new q77("minimized_left_anim_speed", "REAL", true, 0, "1.0", 1));
        linkedHashMap.put("minimized_right_anim_speed", new q77("minimized_right_anim_speed", "REAL", true, 0, "1.0", 1));
        linkedHashMap.put("minimized_left_icon_animation", new q77("minimized_left_icon_animation", "TEXT", true, 0, "'DEFAULT'", 1));
        linkedHashMap.put("minimized_right_icon_animation", new q77("minimized_right_icon_animation", "TEXT", true, 0, "'DEFAULT'", 1));
        linkedHashMap.put("card_design", new q77("card_design", "TEXT", true, 0, "'CLASSIC'", 1));
        linkedHashMap.put("player_slider_layout", new q77("player_slider_layout", "TEXT", true, 0, "'INLINE'", 1));
        linkedHashMap.put("shortcuts_icon_effect", new q77("shortcuts_icon_effect", "TEXT", true, 0, "'NO_EFFECT'", 1));
        linkedHashMap.put("slider_orientation", new q77("slider_orientation", "TEXT", true, 0, "'HORIZONTAL'", 1));
        linkedHashMap.put("net_speed_threshold", new q77("net_speed_threshold", "INTEGER", true, 0, "5", 1));
        linkedHashMap.put("net_speed_unit", new q77("net_speed_unit", "TEXT", true, 0, "'BITS'", 1));
        t77 t77Var = new t77("CardItem", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        t77 t77VarC = e8a.c(l96Var, "CardItem");
        if (!t77Var.equals(t77VarC)) {
            return new e86(false, "CardItem(com.pryshedko.mtisland.model.room.model.CardItem).\n Expected:\n" + t77Var + "\n Found:\n" + t77VarC);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", new q77("id", "INTEGER", true, 1, null, 1));
        linkedHashMap2.put("card_id", new q77("card_id", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("name", new q77("name", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("type", new q77("type", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("scale", new q77("scale", "REAL", true, 0, null, 1));
        linkedHashMap2.put("collapse_on_click", new q77("collapse_on_click", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("vibration", new q77("vibration", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("shape_type", new q77("shape_type", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("icon_type", new q77("icon_type", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("color_combination_id", new q77("color_combination_id", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("color_combination_is_default", new q77("color_combination_is_default", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("contact_label", new q77("contact_label", "TEXT", false, 0, null, 1));
        linkedHashMap2.put("phone_number", new q77("phone_number", "TEXT", false, 0, null, 1));
        linkedHashMap2.put("contact_photo_uri", new q77("contact_photo_uri", "TEXT", false, 0, null, 1));
        linkedHashMap2.put("intent_string", new q77("intent_string", "TEXT", false, 0, null, 1));
        linkedHashMap2.put("intent_data_extras_key_one", new q77("intent_data_extras_key_one", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("intent_data_extras_value_one", new q77("intent_data_extras_value_one", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("intent_data_broadcast_action", new q77("intent_data_broadcast_action", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("intent_icon_name", new q77("intent_icon_name", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("intent_icon_type", new q77("intent_icon_type", "INTEGER", true, 0, null, 1));
        t77 t77Var2 = new t77("Shortcut", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
        t77 t77VarC2 = e8a.c(l96Var, "Shortcut");
        if (!t77Var2.equals(t77VarC2)) {
            return new e86(false, "Shortcut(com.pryshedko.mtisland.model.room.model.Shortcut).\n Expected:\n" + t77Var2 + "\n Found:\n" + t77VarC2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("id", new q77("id", "INTEGER", true, 1, null, 1));
        linkedHashMap3.put("foreground_color_day", new q77("foreground_color_day", "INTEGER", true, 0, null, 1));
        linkedHashMap3.put("background_color_day", new q77("background_color_day", "INTEGER", true, 0, null, 1));
        linkedHashMap3.put("foreground_color_night", new q77("foreground_color_night", "INTEGER", false, 0, null, 1));
        linkedHashMap3.put("background_color_night", new q77("background_color_night", "INTEGER", false, 0, null, 1));
        t77 t77Var3 = new t77("ColorCombination", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
        t77 t77VarC3 = e8a.c(l96Var, "ColorCombination");
        if (!t77Var3.equals(t77VarC3)) {
            return new e86(false, "ColorCombination(com.pryshedko.mtisland.model.room.model.ColorCombinationTwoDayNight).\n Expected:\n" + t77Var3 + "\n Found:\n" + t77VarC3);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("id", new q77("id", "INTEGER", true, 1, null, 1));
        linkedHashMap4.put("color_one", new q77("color_one", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("color_two", new q77("color_two", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("color_three", new q77("color_three", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("color_one_night", new q77("color_one_night", "INTEGER", false, 0, null, 1));
        linkedHashMap4.put("color_two_night", new q77("color_two_night", "INTEGER", false, 0, null, 1));
        linkedHashMap4.put("color_three_night", new q77("color_three_night", "INTEGER", false, 0, null, 1));
        t77 t77Var4 = new t77("ColorCombinationPlayer", linkedHashMap4, new LinkedHashSet(), new LinkedHashSet());
        t77 t77VarC4 = e8a.c(l96Var, "ColorCombinationPlayer");
        if (!t77Var4.equals(t77VarC4)) {
            return new e86(false, "ColorCombinationPlayer(com.pryshedko.mtisland.model.room.model.ColorCombinationThreeDayNight).\n Expected:\n" + t77Var4 + "\n Found:\n" + t77VarC4);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("id", new q77("id", "INTEGER", true, 1, null, 1));
        linkedHashMap5.put("color_one_day", new q77("color_one_day", "INTEGER", true, 0, null, 1));
        linkedHashMap5.put("color_one_night", new q77("color_one_night", "INTEGER", false, 0, null, 1));
        t77 t77Var5 = new t77("ColorCombinationOneDayNight", linkedHashMap5, new LinkedHashSet(), new LinkedHashSet());
        t77 t77VarC5 = e8a.c(l96Var, "ColorCombinationOneDayNight");
        if (!t77Var5.equals(t77VarC5)) {
            return new e86(false, "ColorCombinationOneDayNight(com.pryshedko.mtisland.model.room.model.ColorCombinationOneDayNight).\n Expected:\n" + t77Var5 + "\n Found:\n" + t77VarC5);
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("id", new q77("id", "INTEGER", true, 1, null, 1));
        linkedHashMap6.put("color_day", new q77("color_day", "INTEGER", true, 0, null, 1));
        t77 t77Var6 = new t77("ColorCombinationSingle", linkedHashMap6, new LinkedHashSet(), new LinkedHashSet());
        t77 t77VarC6 = e8a.c(l96Var, "ColorCombinationSingle");
        if (!t77Var6.equals(t77VarC6)) {
            return new e86(false, "ColorCombinationSingle(com.pryshedko.mtisland.model.room.model.ColorCombinationOne).\n Expected:\n" + t77Var6 + "\n Found:\n" + t77VarC6);
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("id", new q77("id", "INTEGER", true, 1, null, 1));
        linkedHashMap7.put("package_name", new q77("package_name", "TEXT", true, 0, null, 1));
        linkedHashMap7.put("card_id", new q77("card_id", "INTEGER", true, 0, null, 1));
        t77 t77Var7 = new t77("UnselectedApp", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
        t77 t77VarC7 = e8a.c(l96Var, "UnselectedApp");
        if (!t77Var7.equals(t77VarC7)) {
            return new e86(false, "UnselectedApp(com.pryshedko.mtisland.model.room.model.UnselectedApp).\n Expected:\n" + t77Var7 + "\n Found:\n" + t77VarC7);
        }
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        linkedHashMap8.put("id", new q77("id", "INTEGER", true, 1, null, 1));
        linkedHashMap8.put("package_name", new q77("package_name", "TEXT", true, 0, null, 1));
        t77 t77Var8 = new t77("NotificationApp", linkedHashMap8, new LinkedHashSet(), new LinkedHashSet());
        t77 t77VarC8 = e8a.c(l96Var, "NotificationApp");
        if (!t77Var8.equals(t77VarC8)) {
            return new e86(false, "NotificationApp(com.pryshedko.mtisland.model.room.model.NotificationApp).\n Expected:\n" + t77Var8 + "\n Found:\n" + t77VarC8);
        }
        LinkedHashMap linkedHashMap9 = new LinkedHashMap();
        linkedHashMap9.put("id", new q77("id", "INTEGER", true, 1, null, 1));
        linkedHashMap9.put("title", new q77("title", "TEXT", true, 0, null, 1));
        linkedHashMap9.put("text", new q77("text", "TEXT", true, 0, null, 1));
        linkedHashMap9.put("audio_path", new q77("audio_path", "TEXT", false, 0, null, 1));
        linkedHashMap9.put("duration_ms", new q77("duration_ms", "INTEGER", true, 0, null, 1));
        linkedHashMap9.put("created_at", new q77("created_at", "INTEGER", true, 0, null, 1));
        linkedHashMap9.put("updated_at", new q77("updated_at", "INTEGER", true, 0, null, 1));
        t77 t77Var9 = new t77("Note", linkedHashMap9, new LinkedHashSet(), new LinkedHashSet());
        t77 t77VarC9 = e8a.c(l96Var, "Note");
        if (t77Var9.equals(t77VarC9)) {
            return new e86(true, (String) null);
        }
        return new e86(false, "Note(com.pryshedko.mtisland.model.room.model.Note).\n Expected:\n" + t77Var9 + "\n Found:\n" + t77VarC9);
    }
}
