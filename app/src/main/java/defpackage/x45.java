package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x45 extends ws9 {
    public final /* synthetic */ int c;

    public x45(qr6 qr6Var) {
        this.c = 2;
    }

    @Override // defpackage.ws9
    public final void b(s96 s96Var, Object obj) {
        String str;
        String str2;
        switch (this.c) {
            case 0:
                r45 r45Var = (r45) obj;
                s96Var.getClass();
                r45Var.getClass();
                s96Var.k(1, r45Var.a);
                s96Var.s(r45Var.b, 2);
                s96Var.s(r45Var.c, 3);
                String str3 = r45Var.d;
                if (str3 == null) {
                    s96Var.i(4);
                } else {
                    s96Var.s(str3, 4);
                }
                s96Var.k(5, r45Var.e);
                s96Var.k(6, r45Var.f);
                s96Var.k(7, r45Var.g);
                break;
            case 1:
                x65 x65Var = (x65) obj;
                s96Var.getClass();
                x65Var.getClass();
                s96Var.k(1, x65Var.a);
                s96Var.s(x65Var.b, 2);
                break;
            case 2:
                mr6 mr6Var = (mr6) obj;
                s96Var.getClass();
                mr6Var.getClass();
                s96Var.k(1, mr6Var.a);
                s96Var.k(2, mr6Var.b);
                s96Var.s(mr6Var.c, 3);
                int iOrdinal = mr6Var.d.ordinal();
                if (iOrdinal == 0) {
                    str = "APPLICATION";
                } else if (iOrdinal == 1) {
                    str = "CONTACT";
                } else if (iOrdinal != 2) {
                    ev2.m();
                } else {
                    str = "APPLICATION_INTENT";
                }
                s96Var.s(str, 4);
                s96Var.f(mr6Var.e, 5);
                s96Var.k(6, mr6Var.f ? 1L : 0L);
                s96Var.k(7, mr6Var.g ? 1L : 0L);
                s96Var.s(qr6.a(mr6Var.h), 8);
                int iOrdinal2 = mr6Var.i.ordinal();
                if (iOrdinal2 == 0) {
                    str2 = "ICON";
                } else if (iOrdinal2 != 1) {
                    ev2.m();
                } else {
                    str2 = "THEMED_ICON";
                }
                s96Var.s(str2, 9);
                s96Var.k(10, mr6Var.j);
                s96Var.k(11, mr6Var.k ? 1L : 0L);
                String str4 = mr6Var.l;
                if (str4 == null) {
                    s96Var.i(12);
                } else {
                    s96Var.s(str4, 12);
                }
                String str5 = mr6Var.m;
                if (str5 == null) {
                    s96Var.i(13);
                } else {
                    s96Var.s(str5, 13);
                }
                String str6 = mr6Var.n;
                if (str6 == null) {
                    s96Var.i(14);
                } else {
                    s96Var.s(str6, 14);
                }
                String str7 = mr6Var.o;
                if (str7 == null) {
                    s96Var.i(15);
                } else {
                    s96Var.s(str7, 15);
                }
                s96Var.s(mr6Var.p, 16);
                s96Var.s(mr6Var.q, 17);
                s96Var.s(mr6Var.r, 18);
                s96Var.s(mr6Var.s, 19);
                s96Var.k(20, mr6Var.t);
                break;
            case 3:
                wn7 wn7Var = (wn7) obj;
                s96Var.getClass();
                wn7Var.getClass();
                s96Var.k(1, wn7Var.a);
                s96Var.s(wn7Var.b, 2);
                s96Var.k(3, wn7Var.c);
                break;
            case 4:
                ff1 ff1Var = (ff1) obj;
                s96Var.getClass();
                ff1Var.getClass();
                s96Var.k(1, ff1Var.a);
                s96Var.k(2, ff1Var.b);
                break;
            case 5:
                if1 if1Var = (if1) obj;
                s96Var.getClass();
                if1Var.getClass();
                s96Var.k(1, if1Var.a);
                s96Var.k(2, if1Var.b);
                s96Var.k(3, if1Var.c);
                Integer num = if1Var.d;
                if (num == null) {
                    s96Var.i(4);
                } else {
                    s96Var.k(4, num.intValue());
                }
                Integer num2 = if1Var.e;
                if (num2 != null) {
                    s96Var.k(5, num2.intValue());
                } else {
                    s96Var.i(5);
                }
                break;
            case 6:
                hf1 hf1Var = (hf1) obj;
                s96Var.getClass();
                hf1Var.getClass();
                s96Var.k(1, hf1Var.a);
                s96Var.k(2, hf1Var.b);
                s96Var.k(3, hf1Var.c);
                s96Var.k(4, hf1Var.d);
                Integer num3 = hf1Var.e;
                if (num3 == null) {
                    s96Var.i(5);
                } else {
                    s96Var.k(5, num3.intValue());
                }
                Integer num4 = hf1Var.f;
                if (num4 == null) {
                    s96Var.i(6);
                } else {
                    s96Var.k(6, num4.intValue());
                }
                Integer num5 = hf1Var.g;
                if (num5 != null) {
                    s96Var.k(7, num5.intValue());
                } else {
                    s96Var.i(7);
                }
                break;
            default:
                gf1 gf1Var = (gf1) obj;
                s96Var.getClass();
                gf1Var.getClass();
                s96Var.k(1, gf1Var.a);
                s96Var.k(2, gf1Var.b);
                Integer num6 = gf1Var.c;
                if (num6 != null) {
                    s96Var.k(3, num6.intValue());
                } else {
                    s96Var.i(3);
                }
                break;
        }
    }

    @Override // defpackage.ws9
    public final String c() {
        switch (this.c) {
            case 0:
                return "INSERT OR ABORT INTO `Note` (`id`,`title`,`text`,`audio_path`,`duration_ms`,`created_at`,`updated_at`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `NotificationApp` (`id`,`package_name`) VALUES (nullif(?, 0),?)";
            case 2:
                return "INSERT OR REPLACE INTO `Shortcut` (`id`,`card_id`,`name`,`type`,`scale`,`collapse_on_click`,`vibration`,`shape_type`,`icon_type`,`color_combination_id`,`color_combination_is_default`,`contact_label`,`phone_number`,`contact_photo_uri`,`intent_string`,`intent_data_extras_key_one`,`intent_data_extras_value_one`,`intent_data_broadcast_action`,`intent_icon_name`,`intent_icon_type`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 3:
                return "INSERT OR REPLACE INTO `UnselectedApp` (`id`,`package_name`,`card_id`) VALUES (nullif(?, 0),?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `ColorCombinationSingle` (`id`,`color_day`) VALUES (nullif(?, 0),?)";
            case 5:
                return "INSERT OR REPLACE INTO `ColorCombination` (`id`,`foreground_color_day`,`background_color_day`,`foreground_color_night`,`background_color_night`) VALUES (nullif(?, 0),?,?,?,?)";
            case 6:
                return "INSERT OR REPLACE INTO `ColorCombinationPlayer` (`id`,`color_one`,`color_two`,`color_three`,`color_one_night`,`color_two_night`,`color_three_night`) VALUES (?,?,?,?,?,?,?)";
            default:
                return "INSERT OR REPLACE INTO `ColorCombinationOneDayNight` (`id`,`color_one_day`,`color_one_night`) VALUES (nullif(?, 0),?,?)";
        }
    }
}
