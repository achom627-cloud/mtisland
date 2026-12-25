package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lj4 extends rr4 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lj4(int i, int i2, int i3) {
        super(i, i2);
        this.c = i3;
    }

    @Override // defpackage.rr4
    public final void a(n83 n83Var) {
        int i = this.c;
        n83Var.getClass();
        switch (i) {
            case 0:
                n83Var.m("CREATE TABLE IF NOT EXISTS `ColorCombinationSingle` (\n    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `color_day` INTEGER NOT NULL\n)");
                break;
            case 1:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_capsule_right_use_cover_colors INTEGER NOT NULL DEFAULT 1");
                n83Var.m("UPDATE CardItem SET player_capsule_right_use_cover_colors = player_capsule_use_cover_colors");
                break;
            case 2:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN card_design TEXT NOT NULL DEFAULT 'CLASSIC'");
                break;
            case 3:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_slider_layout TEXT NOT NULL DEFAULT 'INLINE'");
                break;
            case 4:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN shortcuts_icon_effect TEXT NOT NULL DEFAULT 'NO_EFFECT'");
                break;
            case 5:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN slider_orientation TEXT NOT NULL DEFAULT 'HORIZONTAL'");
                break;
            case 6:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN net_speed_threshold INTEGER NOT NULL DEFAULT 5");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN net_speed_unit TEXT NOT NULL DEFAULT 'BITS'");
                break;
            case 7:
                n83Var.m("CREATE TABLE IF NOT EXISTS `Note` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `text` TEXT NOT NULL, `audio_path` TEXT, `duration_ms` INTEGER NOT NULL, `created_at` INTEGER NOT NULL, `updated_at` INTEGER NOT NULL)");
                break;
            case 8:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN player_rotate_cover INTEGER NOT NULL DEFAULT 0");
                break;
            case 9:
                n83Var.m("ALTER TABLE CardItem \nADD COLUMN player_app_indicator_type TEXT NOT NULL DEFAULT 'NONE'");
                break;
            case 10:
                n83Var.m("ALTER TABLE CardItem \nADD COLUMN player_rotate_album INTEGER NOT NULL DEFAULT 0");
                break;
            case 11:
                n83Var.m("CREATE TABLE IF NOT EXISTS `ColorCombinationOneDayNight` (\n    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `color_one_day` INTEGER NOT NULL,\n    `color_one_night` INTEGER\n)");
                break;
            case 12:
                n83Var.m("ALTER TABLE CardItem \nADD COLUMN slider_ui_type TEXT NOT NULL DEFAULT 'ANDROID_15'");
                n83Var.m("ALTER TABLE CardItem \nADD COLUMN slider_track_color_combination INTEGER NOT NULL DEFAULT 0");
                n83Var.m("ALTER TABLE CardItem \nADD COLUMN toggle_shape TEXT NOT NULL DEFAULT 'CIRCLE'");
                break;
            case 13:
                n83Var.m("ALTER TABLE CardItem \nADD COLUMN player_show_equalizer INTEGER NOT NULL DEFAULT 0");
                break;
            default:
                n83Var.m("ALTER TABLE CardItem ADD COLUMN progress_icon_shape TEXT NOT NULL DEFAULT 'SQUARE'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN progress_icon_color_combination_id INTEGER NOT NULL DEFAULT 0");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN progress_icon_color_is_default INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN progress_progress_color_combination_id INTEGER NOT NULL DEFAULT 4");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN progress_track_color_combination_id INTEGER NOT NULL DEFAULT 8");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN progress_is_vibration_enabled INTEGER NOT NULL DEFAULT 1");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN progress_icon_type TEXT NOT NULL DEFAULT 'ICON'");
                n83Var.m("ALTER TABLE CardItem ADD COLUMN slider_hide_volume INTEGER NOT NULL DEFAULT 0");
                break;
        }
    }
}
