package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t41 {
    public final c86 a;
    public final r41 b = new r41(this);
    public final s41 c = new s41(this);

    public t41(c86 c86Var) {
        this.a = c86Var;
    }

    public static String A(zm5 zm5Var) {
        switch (zm5Var.ordinal()) {
            case 0:
                return "NONE";
            case 1:
                return "COVER";
            case 2:
                return "COVER_2";
            case 3:
                return "COVER_3";
            case 4:
                return "COVER_4";
            case 5:
                return "WAVES";
            case 6:
                return "GRADIENT";
            case 7:
                return "GRADIENT_DOTS";
            case 8:
                return "RAIN";
            default:
                ev2.m();
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static zm5 B(String str) {
        switch (str.hashCode()) {
            case 2402104:
                if (str.equals("NONE")) {
                    return zm5.U;
                }
                break;
            case 2507668:
                if (str.equals("RAIN")) {
                    return zm5.c0;
                }
                break;
            case 64314263:
                if (str.equals("COVER")) {
                    return zm5.V;
                }
                break;
            case 82367610:
                if (str.equals("WAVES")) {
                    return zm5.Z;
                }
                break;
            case 872277808:
                if (str.equals("GRADIENT")) {
                    return zm5.a0;
                }
                break;
            case 1222503417:
                if (str.equals("GRADIENT_DOTS")) {
                    return zm5.b0;
                }
                break;
            case 1676467594:
                if (str.equals("COVER_2")) {
                    return zm5.W;
                }
                break;
            case 1676467595:
                if (str.equals("COVER_3")) {
                    return zm5.X;
                }
                break;
            case 1676467596:
                if (str.equals("COVER_4")) {
                    return zm5.Y;
                }
                break;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String C(cn5 cn5Var) {
        int iOrdinal = cn5Var.ordinal();
        if (iOrdinal == 0) {
            return "DEFAULT";
        }
        if (iOrdinal == 1) {
            return "DEFAULT_OUTLINE";
        }
        if (iOrdinal == 2) {
            return "LINES";
        }
        if (iOrdinal == 3) {
            return "ALTERNATIVE";
        }
        ev2.m();
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static cn5 D(String str) {
        switch (str.hashCode()) {
            case -2032180703:
                if (str.equals("DEFAULT")) {
                    return cn5.U;
                }
                break;
            case -56955900:
                if (str.equals("DEFAULT_OUTLINE")) {
                    return cn5.V;
                }
                break;
            case 72439519:
                if (str.equals("LINES")) {
                    return cn5.W;
                }
                break;
            case 1956166541:
                if (str.equals("ALTERNATIVE")) {
                    return cn5.X;
                }
                break;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String E(dn5 dn5Var) {
        switch (dn5Var.ordinal()) {
            case 0:
                return "DESIGN_0";
            case 1:
                return "DESIGN_1";
            case 2:
                return "DESIGN_2";
            case 3:
                return "DESIGN_3";
            case 4:
                return "DESIGN_4";
            case 5:
                return "DESIGN_5";
            case 6:
                return "DESIGN_6";
            case 7:
                return "DESIGN_7";
            case 8:
                return "DESIGN_8";
            default:
                ev2.m();
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static dn5 F(String str) {
        switch (str.hashCode()) {
            case 1806060015:
                if (str.equals("DESIGN_0")) {
                    return dn5.W;
                }
                break;
            case 1806060016:
                if (str.equals("DESIGN_1")) {
                    return dn5.X;
                }
                break;
            case 1806060017:
                if (str.equals("DESIGN_2")) {
                    return dn5.Y;
                }
                break;
            case 1806060018:
                if (str.equals("DESIGN_3")) {
                    return dn5.Z;
                }
                break;
            case 1806060019:
                if (str.equals("DESIGN_4")) {
                    return dn5.a0;
                }
                break;
            case 1806060020:
                if (str.equals("DESIGN_5")) {
                    return dn5.b0;
                }
                break;
            case 1806060021:
                if (str.equals("DESIGN_6")) {
                    return dn5.c0;
                }
                break;
            case 1806060022:
                if (str.equals("DESIGN_7")) {
                    return dn5.d0;
                }
                break;
            case 1806060023:
                if (str.equals("DESIGN_8")) {
                    return dn5.e0;
                }
                break;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String G(xo5 xo5Var) {
        int iOrdinal = xo5Var.ordinal();
        if (iOrdinal == 0) {
            return "COMPACT";
        }
        if (iOrdinal == 1) {
            return "FULL";
        }
        ev2.m();
        return null;
    }

    public static xo5 H(String str) {
        if (oz3.d(str, "COMPACT")) {
            return xo5.U;
        }
        if (oz3.d(str, "FULL")) {
            return xo5.V;
        }
        ev2.o(hi0.k("Can't convert value to enum, unknown value: ", str));
        return null;
    }

    public static ep5 I(String str) {
        if (oz3.d(str, "APP_ICON")) {
            return ep5.U;
        }
        if (oz3.d(str, "EQUALISER_ONE")) {
            return ep5.V;
        }
        ev2.o(hi0.k("Can't convert value to enum, unknown value: ", str));
        return null;
    }

    public static String J(fp5 fp5Var) {
        int iOrdinal = fp5Var.ordinal();
        if (iOrdinal == 0) {
            return "INLINE";
        }
        if (iOrdinal == 1) {
            return "STACKED";
        }
        ev2.m();
        return null;
    }

    public static fp5 K(String str) {
        if (oz3.d(str, "INLINE")) {
            return fp5.U;
        }
        if (oz3.d(str, "STACKED")) {
            return fp5.V;
        }
        ev2.o(hi0.k("Can't convert value to enum, unknown value: ", str));
        return null;
    }

    public static String L(gp5 gp5Var) {
        switch (gp5Var.ordinal()) {
            case 0:
                return "NORMAL";
            case 1:
                return "WAVY";
            case 2:
                return "NORMAL_DOT";
            case 3:
                return "MINIMAL";
            case 4:
                return "AURORA";
            case 5:
                return "AURORA_DOT";
            case 6:
                return "DOTS";
            case 7:
                return "GLOW";
            default:
                ev2.m();
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static gp5 M(String str) {
        switch (str.hashCode()) {
            case -1986416409:
                if (str.equals("NORMAL")) {
                    return gp5.V;
                }
                break;
            case -769319471:
                if (str.equals("NORMAL_DOT")) {
                    return gp5.X;
                }
                break;
            case 2104394:
                if (str.equals("DOTS")) {
                    return gp5.b0;
                }
                break;
            case 2190733:
                if (str.equals("GLOW")) {
                    return gp5.c0;
                }
                break;
            case 2657037:
                if (str.equals("WAVY")) {
                    return gp5.W;
                }
                break;
            case 1782108106:
                if (str.equals("AURORA_DOT")) {
                    return gp5.a0;
                }
                break;
            case 1782520193:
                if (str.equals("MINIMAL")) {
                    return gp5.Y;
                }
                break;
            case 1941915488:
                if (str.equals("AURORA")) {
                    return gp5.Z;
                }
                break;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String N(uu6 uu6Var) {
        int iOrdinal = uu6Var.ordinal();
        if (iOrdinal == 0) {
            return "HORIZONTAL";
        }
        if (iOrdinal == 1) {
            return "VERTICAL";
        }
        ev2.m();
        return null;
    }

    public static uu6 O(String str) {
        if (oz3.d(str, "HORIZONTAL")) {
            return uu6.U;
        }
        if (oz3.d(str, "VERTICAL")) {
            return uu6.V;
        }
        ev2.o(hi0.k("Can't convert value to enum, unknown value: ", str));
        return null;
    }

    public static String P(cv6 cv6Var) {
        switch (cv6Var.ordinal()) {
            case 0:
                return "NONE";
            case 1:
                return "BRIGHTNESS";
            case 2:
                return "VOLUME";
            case 3:
                return "FLASHLIGHT";
            case 4:
                return "SCREENSHOT";
            case 5:
                return "WIFI_SCREEN";
            case 6:
                return "INTERNET_SCREEN";
            case 7:
                return "VOLUME_SCREEN";
            case 8:
                return "LOCK_SCREEN";
            case 9:
                return "LOCATION_SCREEN";
            default:
                ev2.m();
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static cv6 Q(String str) {
        switch (str.hashCode()) {
            case -1757553894:
                if (str.equals("VOLUME")) {
                    return cv6.W;
                }
                break;
            case -1689451215:
                if (str.equals("VOLUME_SCREEN")) {
                    return cv6.b0;
                }
                break;
            case -1619076906:
                if (str.equals("WIFI_SCREEN")) {
                    return cv6.Z;
                }
                break;
            case -697981146:
                if (str.equals("FLASHLIGHT")) {
                    return cv6.X;
                }
                break;
            case -543622090:
                if (str.equals("LOCATION_SCREEN")) {
                    return cv6.d0;
                }
                break;
            case 2402104:
                if (str.equals("NONE")) {
                    return cv6.U;
                }
                break;
            case 68645222:
                if (str.equals("SCREENSHOT")) {
                    return cv6.Y;
                }
                break;
            case 106487296:
                if (str.equals("LOCK_SCREEN")) {
                    return cv6.c0;
                }
                break;
            case 635666218:
                if (str.equals("INTERNET_SCREEN")) {
                    return cv6.a0;
                }
                break;
            case 1133254737:
                if (str.equals("BRIGHTNESS")) {
                    return cv6.V;
                }
                break;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String R(dv6 dv6Var) {
        int iOrdinal = dv6Var.ordinal();
        if (iOrdinal == 0) {
            return "VOLUME";
        }
        if (iOrdinal == 1) {
            return "BRIGHTNESS";
        }
        if (iOrdinal == 2) {
            return "FLASHLIGHT";
        }
        ev2.m();
        return null;
    }

    public static dv6 S(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1757553894) {
            if (iHashCode != -697981146) {
                if (iHashCode == 1133254737 && str.equals("BRIGHTNESS")) {
                    return dv6.V;
                }
            } else if (str.equals("FLASHLIGHT")) {
                return dv6.W;
            }
        } else if (str.equals("VOLUME")) {
            return dv6.U;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String T(ev6 ev6Var) {
        int iOrdinal = ev6Var.ordinal();
        if (iOrdinal == 0) {
            return "SAMSUNG";
        }
        if (iOrdinal == 1) {
            return "ANDROID_15";
        }
        if (iOrdinal == 2) {
            return "ANDROID_16";
        }
        if (iOrdinal == 3) {
            return "LABEL";
        }
        if (iOrdinal == 4) {
            return "BEAM";
        }
        ev2.m();
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static ev6 U(String str) {
        switch (str.hashCode()) {
            case -1712043046:
                if (str.equals("SAMSUNG")) {
                    return ev6.U;
                }
                break;
            case 2034607:
                if (str.equals("BEAM")) {
                    return ev6.Y;
                }
                break;
            case 72189652:
                if (str.equals("LABEL")) {
                    return ev6.X;
                }
                break;
            case 1208111636:
                if (str.equals("ANDROID_15")) {
                    return ev6.V;
                }
                break;
            case 1208111637:
                if (str.equals("ANDROID_16")) {
                    return ev6.W;
                }
                break;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static final String W(t41 t41Var, oe2 oe2Var) {
        int iOrdinal = oe2Var.ordinal();
        if (iOrdinal == 0) {
            return "NEVER";
        }
        if (iOrdinal == 1) {
            return "IMMEDIETLY";
        }
        if (iOrdinal == 2) {
            return "HALF_MINUTE";
        }
        if (iOrdinal == 3) {
            return "MINUTE";
        }
        if (iOrdinal == 4) {
            return "FIVE_MINUTES";
        }
        ev2.m();
        return null;
    }

    public static final String X(t41 t41Var, um5 um5Var) {
        int iOrdinal = um5Var.ordinal();
        if (iOrdinal == 0) {
            return "NONE";
        }
        if (iOrdinal == 1) {
            return "SMALL_ICON";
        }
        if (iOrdinal == 2) {
            return "APP_NAME";
        }
        ev2.m();
        return null;
    }

    public static String a(h00 h00Var) {
        switch (h00Var.ordinal()) {
            case 0:
                return "CODEBAR";
            case 1:
                return "CODE_39";
            case 2:
                return "CODE_93";
            case 3:
                return "CODE_128";
            case 4:
                return "CODE_EAN_8";
            case 5:
                return "CODE_EAN_13";
            case 6:
                return "CODE_ITF";
            case 7:
                return "CODE_UPCA";
            case 8:
                return "CODE_UPCE";
            default:
                ev2.m();
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static h00 b(String str) {
        switch (str.hashCode()) {
            case -682984223:
                if (str.equals("CODE_EAN_13")) {
                    return h00.b0;
                }
                break;
            case -84093723:
                if (str.equals("CODE_128")) {
                    return h00.Z;
                }
                break;
            case -84069591:
                if (str.equals("CODE_ITF")) {
                    return h00.c0;
                }
                break;
            case 809252249:
                if (str.equals("CODE_EAN_8")) {
                    return h00.a0;
                }
                break;
            case 1659827942:
                if (str.equals("CODEBAR")) {
                    return h00.W;
                }
                break;
            case 1659855352:
                if (str.equals("CODE_39")) {
                    return h00.X;
                }
                break;
            case 1659855532:
                if (str.equals("CODE_93")) {
                    return h00.Y;
                }
                break;
            case 1689163595:
                if (str.equals("CODE_UPCA")) {
                    return h00.d0;
                }
                break;
            case 1689163599:
                if (str.equals("CODE_UPCE")) {
                    return h00.e0;
                }
                break;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String c(p11 p11Var) {
        int iOrdinal = p11Var.ordinal();
        if (iOrdinal == 0) {
            return "FILLED";
        }
        if (iOrdinal == 1) {
            return "TONAL";
        }
        if (iOrdinal == 2) {
            return "OUTLINE";
        }
        ev2.m();
        return null;
    }

    public static p11 d(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -388262878) {
            if (iHashCode != 80006302) {
                if (iHashCode == 2073796962 && str.equals("FILLED")) {
                    return p11.U;
                }
            } else if (str.equals("TONAL")) {
                return p11.V;
            }
        } else if (str.equals("OUTLINE")) {
            return p11.W;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String e(h21 h21Var) {
        int iOrdinal = h21Var.ordinal();
        if (iOrdinal == 0) {
            return "CLASSIC";
        }
        if (iOrdinal == 1) {
            return "EXPRESSIVE";
        }
        ev2.m();
        return null;
    }

    public static h21 f(String str) {
        if (oz3.d(str, "CLASSIC")) {
            return h21.V;
        }
        if (oz3.d(str, "EXPRESSIVE")) {
            return h21.W;
        }
        ev2.o(hi0.k("Can't convert value to enum, unknown value: ", str));
        return null;
    }

    public static String g(j21 j21Var) {
        int iOrdinal = j21Var.ordinal();
        if (iOrdinal == 0) {
            return "TAP";
        }
        if (iOrdinal == 1) {
            return "LONG_PRESS";
        }
        if (iOrdinal == 2) {
            return "DOUBLE_TAP";
        }
        if (iOrdinal == 3) {
            return "NONE";
        }
        if (iOrdinal == 4) {
            return "SWIPE_LEFT";
        }
        if (iOrdinal == 5) {
            return "SWIPE_RIGHT";
        }
        ev2.m();
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static j21 h(String str) {
        switch (str.hashCode()) {
            case -238208873:
                if (str.equals("SWIPE_RIGHT")) {
                    return j21.Z;
                }
                break;
            case 82819:
                if (str.equals("TAP")) {
                    return j21.U;
                }
                break;
            case 2402104:
                if (str.equals("NONE")) {
                    return j21.X;
                }
                break;
            case 961964556:
                if (str.equals("SWIPE_LEFT")) {
                    return j21.Y;
                }
                break;
            case 1074528416:
                if (str.equals("LONG_PRESS")) {
                    return j21.V;
                }
                break;
            case 1265144341:
                if (str.equals("DOUBLE_TAP")) {
                    return j21.W;
                }
                break;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String i(x31 x31Var) {
        switch (x31Var.ordinal()) {
            case 0:
                return "SHORTCUTS";
            case 1:
                return "SLIDER";
            case 2:
                return "PLAYER";
            case 3:
                return "FLASHLIGHT_CONTROL";
            case 4:
                return "VOLUME_CONTROL";
            case 5:
                return "LOADING_INDICATION";
            case 6:
                return "BARCODE";
            case 7:
                return "WARNING_CONFIGURE_CARD";
            case 8:
                return "NONE";
            case 9:
                return "BATTERY";
            case 10:
                return "TIMER";
            case 11:
                return "CALL";
            case 12:
                return "UNLOCK_PRO_CARD";
            case 13:
                return "APP_SEARCH";
            case 14:
                return "NETWORK_SPEED";
            case 15:
                return "VOICE_NOTE";
            default:
                ev2.m();
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static x31 j(String str) {
        switch (str.hashCode()) {
            case -1932423455:
                if (str.equals("PLAYER")) {
                    return x31.Y;
                }
                break;
            case -1846317855:
                if (str.equals("SLIDER")) {
                    return x31.X;
                }
                break;
            case -1808221928:
                if (str.equals("VOLUME_CONTROL")) {
                    return x31.a0;
                }
                break;
            case -1000385793:
                if (str.equals("VOICE_NOTE")) {
                    return x31.l0;
                }
                break;
            case -940519412:
                if (str.equals("WARNING_CONFIGURE_CARD")) {
                    return x31.d0;
                }
                break;
            case -866971978:
                if (str.equals("NETWORK_SPEED")) {
                    return x31.k0;
                }
                break;
            case -726943649:
                if (str.equals("LOADING_INDICATION")) {
                    return x31.b0;
                }
                break;
            case 2060894:
                if (str.equals("CALL")) {
                    return x31.h0;
                }
                break;
            case 2402104:
                if (str.equals("NONE")) {
                    return x31.e0;
                }
                break;
            case 79826725:
                if (str.equals("TIMER")) {
                    return x31.g0;
                }
                break;
            case 90424742:
                if (str.equals("APP_SEARCH")) {
                    return x31.j0;
                }
                break;
            case 384398432:
                if (str.equals("BARCODE")) {
                    return x31.c0;
                }
                break;
            case 386742765:
                if (str.equals("BATTERY")) {
                    return x31.f0;
                }
                break;
            case 759020749:
                if (str.equals("SHORTCUTS")) {
                    return x31.W;
                }
                break;
            case 940161316:
                if (str.equals("FLASHLIGHT_CONTROL")) {
                    return x31.Z;
                }
                break;
            case 1496305693:
                if (str.equals("UNLOCK_PRO_CARD")) {
                    return x31.i0;
                }
                break;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String k(pr1 pr1Var) {
        int iOrdinal = pr1Var.ordinal();
        if (iOrdinal == 0) {
            return "NO_COVER";
        }
        if (iOrdinal == 1) {
            return "STYLE_0";
        }
        if (iOrdinal == 2) {
            return "STYLE_1";
        }
        if (iOrdinal == 3) {
            return "STYLE_2";
        }
        if (iOrdinal == 4) {
            return "STYLE_3";
        }
        ev2.m();
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static pr1 l(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1617316967) {
            switch (iHashCode) {
                case -1157230334:
                    if (str.equals("STYLE_0")) {
                        return pr1.V;
                    }
                    break;
                case -1157230333:
                    if (str.equals("STYLE_1")) {
                        return pr1.W;
                    }
                    break;
                case -1157230332:
                    if (str.equals("STYLE_2")) {
                        return pr1.X;
                    }
                    break;
                case -1157230331:
                    if (str.equals("STYLE_3")) {
                        return pr1.Y;
                    }
                    break;
            }
        } else if (str.equals("NO_COVER")) {
            return pr1.U;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static oe2 m(String str) {
        switch (str.hashCode()) {
            case -2020697580:
                if (str.equals("MINUTE")) {
                    return oe2.X;
                }
                break;
            case -1917031374:
                if (str.equals("FIVE_MINUTES")) {
                    return oe2.Y;
                }
                break;
            case 74175084:
                if (str.equals("NEVER")) {
                    return oe2.U;
                }
                break;
            case 981335357:
                if (str.equals("IMMEDIETLY")) {
                    return oe2.V;
                }
                break;
            case 2077872032:
                if (str.equals("HALF_MINUTE")) {
                    return oe2.W;
                }
                break;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String n(jq3 jq3Var) {
        int iOrdinal = jq3Var.ordinal();
        if (iOrdinal == 0) {
            return "DEFAULT";
        }
        if (iOrdinal == 1) {
            return "STATIC";
        }
        if (iOrdinal == 2) {
            return "ANIMATED";
        }
        if (iOrdinal == 3) {
            return "CROSSED";
        }
        ev2.m();
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static jq3 o(String str) {
        switch (str.hashCode()) {
            case -2032180703:
                if (str.equals("DEFAULT")) {
                    return jq3.U;
                }
                break;
            case -1839152530:
                if (str.equals("STATIC")) {
                    return jq3.V;
                }
                break;
            case -12576349:
                if (str.equals("ANIMATED")) {
                    return jq3.W;
                }
                break;
            case 1756307647:
                if (str.equals("CROSSED")) {
                    return jq3.X;
                }
                break;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String p(pq3 pq3Var) {
        switch (pq3Var.ordinal()) {
            case 0:
                return "NO_EFFECT";
            case 1:
                return "LIQUID";
            case 2:
                return "LIGHT_LIQUID";
            case 3:
                return "ABERRATION";
            case 4:
                return "HOLOGRAM";
            case 5:
                return "GLITTER";
            case 6:
                return "DITHER";
            case 7:
                return "PIXEL";
            case 8:
                return "GLOW";
            case 9:
                return "VICE";
            default:
                ev2.m();
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static pq3 q(String str) {
        switch (str.hashCode()) {
            case -2049237700:
                if (str.equals("LIQUID")) {
                    return pq3.V;
                }
                break;
            case -1050472495:
                if (str.equals("ABERRATION")) {
                    return pq3.X;
                }
                break;
            case 2190733:
                if (str.equals("GLOW")) {
                    return pq3.c0;
                }
                break;
            case 2634325:
                if (str.equals("VICE")) {
                    return pq3.d0;
                }
                break;
            case 76143206:
                if (str.equals("PIXEL")) {
                    return pq3.b0;
                }
                break;
            case 277608993:
                if (str.equals("HOLOGRAM")) {
                    return pq3.Y;
                }
                break;
            case 834069809:
                if (str.equals("GLITTER")) {
                    return pq3.Z;
                }
                break;
            case 1451251151:
                if (str.equals("NO_EFFECT")) {
                    return pq3.U;
                }
                break;
            case 1858043045:
                if (str.equals("LIGHT_LIQUID")) {
                    return pq3.W;
                }
                break;
            case 2016773158:
                if (str.equals("DITHER")) {
                    return pq3.a0;
                }
                break;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String r(er3 er3Var) {
        switch (er3Var.ordinal()) {
            case 0:
                return "NONE";
            case 1:
                return "SYSTEM";
            case 2:
                return "CIRCLE";
            case 3:
                return "STAR";
            case 4:
                return "ROUNDED_CORNER";
            case 5:
                return "SQUARE";
            case 6:
                return "HEXAGON";
            case 7:
                return "FOUR_CORNER_SHAPE";
            case 8:
                return "RHOMBUS";
            case 9:
                return "TRIANGLE";
            case 10:
                return "TTRIANGLE_2";
            case 11:
                return "RECTANGLE";
            case 12:
                return "ARROW";
            case 13:
                return "SUNNY";
            case 14:
                return "VERY_SUNNY";
            case 15:
                return "DIAMOND";
            case 16:
                return "PENTAGON";
            case 17:
                return "SEMI_CICRLE";
            case 18:
                return "ARCH";
            case 19:
                return "GHOST_ISH";
            case 20:
                return "PILL";
            case 21:
                return "BURST";
            case 22:
                return "SOFT_BURST";
            case 23:
                return "CLOVER8";
            case 24:
                return "CLOVER4";
            case 25:
                return "FLOWER";
            case 26:
                return "CLAMSHELL";
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return "COOKIE";
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return "FAN";
            case 29:
                return "PIXEL_CIRCLE";
            case 30:
                return "BUN";
            case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                return "HEART";
            case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                return "HEART_SOFT";
            case 33:
                return "CLOUD";
            case 34:
                return "LEAF";
            case 35:
                return "TEARDROP";
            case 36:
                return "TICKET";
            case 37:
                return "BOOKMARK";
            case 38:
                return "SQUIRCLE";
            case 39:
                return "TEARDROP_TOP_LEFT";
            case 40:
                return "TEARDROP_BOTTOM_RIGHT";
            case 41:
                return "TEARDROP_BOTTOM_LEFT";
            case 42:
                return "ROUND_RIGHT";
            case 43:
                return "ROUND_BOTTOM";
            case 44:
                return "ROUND_LEFT";
            case 45:
                return "LEAF_MIRRORED";
            case 46:
                return "PILL_MIRRORED";
            case 47:
                return "GHOST_RIGHT";
            case 48:
                return "GHOST_BOTTOM";
            case 49:
                return "GHOST_LEFT";
            default:
                ev2.m();
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static er3 s(String str) {
        switch (str.hashCode()) {
            case -2059427585:
                if (str.equals("TEARDROP_TOP_LEFT")) {
                    return er3.H0;
                }
                break;
            case -2014578168:
                if (str.equals("TRIANGLE")) {
                    return er3.d0;
                }
                break;
            case -1921929932:
                if (str.equals("DIAMOND")) {
                    return er3.j0;
                }
                break;
            case -1849830237:
                if (str.equals("HEART_SOFT")) {
                    return er3.A0;
                }
                break;
            case -1841345251:
                if (str.equals("SQUARE")) {
                    return er3.Z;
                }
                break;
            case -1833998801:
                if (str.equals("SYSTEM")) {
                    return er3.V;
                }
                break;
            case -1820631284:
                if (str.equals("TICKET")) {
                    return er3.E0;
                }
                break;
            case -1689257765:
                if (str.equals("CLAMSHELL")) {
                    return er3.u0;
                }
                break;
            case -1682635754:
                if (str.equals("TEARDROP_BOTTOM_RIGHT")) {
                    return er3.I0;
                }
                break;
            case -1545318917:
                if (str.equals("GHOST_BOTTOM")) {
                    return er3.Q0;
                }
                break;
            case -1506962122:
                if (str.equals("BOOKMARK")) {
                    return er3.F0;
                }
                break;
            case -1456890901:
                if (str.equals("ROUND_RIGHT")) {
                    return er3.K0;
                }
                break;
            case -1154190135:
                if (str.equals("PIXEL_CIRCLE")) {
                    return er3.x0;
                }
                break;
            case -880844719:
                if (str.equals("TEARDROP")) {
                    return er3.D0;
                }
                break;
            case -387072689:
                if (str.equals("RECTANGLE")) {
                    return er3.f0;
                }
                break;
            case 66139:
                if (str.equals("BUN")) {
                    return er3.y0;
                }
                break;
            case 69363:
                if (str.equals("FAN")) {
                    return er3.w0;
                }
                break;
            case 1128412:
                if (str.equals("SQUIRCLE")) {
                    return er3.G0;
                }
                break;
            case 2017366:
                if (str.equals("ARCH")) {
                    return er3.m0;
                }
                break;
            case 2332510:
                if (str.equals("LEAF")) {
                    return er3.C0;
                }
                break;
            case 2402104:
                if (str.equals("NONE")) {
                    return er3.U;
                }
                break;
            case 2455865:
                if (str.equals("PILL")) {
                    return er3.o0;
                }
                break;
            case 2555474:
                if (str.equals("STAR")) {
                    return er3.X;
                }
                break;
            case 62553065:
                if (str.equals("ARROW")) {
                    return er3.g0;
                }
                break;
            case 63566080:
                if (str.equals("BURST")) {
                    return er3.p0;
                }
                break;
            case 64218645:
                if (str.equals("CLOUD")) {
                    return er3.B0;
                }
                break;
            case 68614182:
                if (str.equals("HEART")) {
                    return er3.z0;
                }
                break;
            case 79261943:
                if (str.equals("SUNNY")) {
                    return er3.h0;
                }
                break;
            case 368462904:
                if (str.equals("ROUND_LEFT")) {
                    return er3.M0;
                }
                break;
            case 400575247:
                if (str.equals("TTRIANGLE_2")) {
                    return er3.e0;
                }
                break;
            case 1003089550:
                if (str.equals("GHOST_ISH")) {
                    return er3.n0;
                }
                break;
            case 1031080919:
                if (str.equals("GHOST_LEFT")) {
                    return er3.R0;
                }
                break;
            case 1111774592:
                if (str.equals("PENTAGON")) {
                    return er3.k0;
                }
                break;
            case 1454096272:
                if (str.equals("FOUR_CORNER_SHAPE")) {
                    return er3.b0;
                }
                break;
            case 1469559469:
                if (str.equals("TEARDROP_BOTTOM_LEFT")) {
                    return er3.J0;
                }
                break;
            case 1478408366:
                if (str.equals("VERY_SUNNY")) {
                    return er3.i0;
                }
                break;
            case 1534444032:
                if (str.equals("HEXAGON")) {
                    return er3.a0;
                }
                break;
            case 1576138923:
                if (str.equals("SOFT_BURST")) {
                    return er3.q0;
                }
                break;
            case 1584609047:
                if (str.equals("CLOVER4")) {
                    return er3.s0;
                }
                break;
            case 1584609051:
                if (str.equals("CLOVER8")) {
                    return er3.r0;
                }
                break;
            case 1588165860:
                if (str.equals("PILL_MIRRORED")) {
                    return er3.O0;
                }
                break;
            case 1628895772:
                if (str.equals("ROUND_BOTTOM")) {
                    return er3.L0;
                }
                break;
            case 1716156511:
                if (str.equals("LEAF_MIRRORED")) {
                    return er3.N0;
                }
                break;
            case 1764506695:
                if (str.equals("ROUNDED_CORNER")) {
                    return er3.Y;
                }
                break;
            case 1839576447:
                if (str.equals("SEMI_CICRLE")) {
                    return er3.l0;
                }
                break;
            case 1897474892:
                if (str.equals("RHOMBUS")) {
                    return er3.c0;
                }
                break;
            case 1904398380:
                if (str.equals("GHOST_RIGHT")) {
                    return er3.P0;
                }
                break;
            case 1988079824:
                if (str.equals("CIRCLE")) {
                    return er3.W;
                }
                break;
            case 1993539172:
                if (str.equals("COOKIE")) {
                    return er3.v0;
                }
                break;
            case 2076667483:
                if (str.equals("FLOWER")) {
                    return er3.t0;
                }
                break;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String t(gr3 gr3Var) {
        int iOrdinal = gr3Var.ordinal();
        if (iOrdinal == 0) {
            return "FILLED";
        }
        if (iOrdinal == 1) {
            return "TONAL";
        }
        if (iOrdinal == 2) {
            return "PLAIN";
        }
        ev2.m();
        return null;
    }

    public static gr3 u(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 76210602) {
            if (iHashCode != 80006302) {
                if (iHashCode == 2073796962 && str.equals("FILLED")) {
                    return gr3.U;
                }
            } else if (str.equals("TONAL")) {
                return gr3.V;
            }
        } else if (str.equals("PLAIN")) {
            return gr3.W;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    public static String v(jr3 jr3Var) {
        int iOrdinal = jr3Var.ordinal();
        if (iOrdinal == 0) {
            return "ICON";
        }
        if (iOrdinal == 1) {
            return "THEMED_ICON";
        }
        ev2.m();
        return null;
    }

    public static jr3 w(String str) {
        if (oz3.d(str, "ICON")) {
            return jr3.U;
        }
        if (oz3.d(str, "THEMED_ICON")) {
            return jr3.V;
        }
        ev2.o(hi0.k("Can't convert value to enum, unknown value: ", str));
        return null;
    }

    public static String x(x25 x25Var) {
        int iOrdinal = x25Var.ordinal();
        if (iOrdinal == 0) {
            return "BITS";
        }
        if (iOrdinal == 1) {
            return "BYTES";
        }
        ev2.m();
        return null;
    }

    public static x25 y(String str) {
        if (oz3.d(str, "BITS")) {
            return x25.U;
        }
        if (oz3.d(str, "BYTES")) {
            return x25.V;
        }
        ev2.o(hi0.k("Can't convert value to enum, unknown value: ", str));
        return null;
    }

    public static um5 z(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 2402104) {
            if (iHashCode != 1744324817) {
                if (iHashCode == 1979827721 && str.equals("APP_NAME")) {
                    return um5.W;
                }
            } else if (str.equals("SMALL_ICON")) {
                return um5.V;
            }
        } else if (str.equals("NONE")) {
            return um5.U;
        }
        ev2.o("Can't convert value to enum, unknown value: ".concat(str));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00fe A[Catch: all -> 0x0164, TryCatch #0 {all -> 0x0164, blocks: (B:24:0x007c, B:29:0x008c, B:31:0x0092, B:33:0x009e, B:39:0x00dd, B:41:0x00e5, B:49:0x0108, B:53:0x011d, B:57:0x012a, B:61:0x0157, B:63:0x0161, B:67:0x016e, B:69:0x0176, B:71:0x017f, B:73:0x0187, B:75:0x0190, B:77:0x0198, B:79:0x01a1, B:78:0x019b, B:74:0x018a, B:70:0x0179, B:66:0x0168, B:48:0x00fe, B:42:0x00e8, B:44:0x00f0, B:45:0x00f3, B:47:0x00fb), top: B:85:0x007c }] */
    public final void V(l96 l96Var, wg4 wg4Var) throws Exception {
        nr6 nr6Var;
        if (wg4Var.g() == 0) {
            return;
        }
        if (wg4Var.g() > 999) {
            wg4 wg4Var2 = new wg4(999);
            int iG = wg4Var.g();
            int i = 0;
            int i2 = 0;
            while (i < iG) {
                wg4Var2.e(wg4Var.d(i), wg4Var.h(i));
                i++;
                i2++;
                if (i2 == 999) {
                    V(l96Var, wg4Var2);
                    wg4Var2.a();
                    i2 = 0;
                }
            }
            if (i2 > 0) {
                V(l96Var, wg4Var2);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder("SELECT `id`,`card_id`,`name`,`type`,`scale`,`collapse_on_click`,`vibration`,`shape_type`,`icon_type`,`color_combination_id`,`color_combination_is_default`,`contact_label`,`phone_number`,`contact_photo_uri`,`intent_string`,`intent_data_extras_key_one`,`intent_data_extras_value_one`,`intent_data_broadcast_action`,`intent_icon_name`,`intent_icon_type` FROM `Shortcut` WHERE `card_id` IN (");
        int iG2 = wg4Var.g();
        for (int i3 = 0; i3 < iG2; i3++) {
            sb.append("?");
            if (i3 < iG2 - 1) {
                sb.append(",");
            }
        }
        sb.append(")");
        s96 s96VarR0 = l96Var.r0(sb.toString());
        int iG3 = wg4Var.g();
        int i4 = 1;
        for (int i5 = 0; i5 < iG3; i5++) {
            s96VarR0.k(i4, wg4Var.d(i5));
            i4++;
        }
        try {
            s96VarR0.getClass();
            int iC = hz9.c(s96VarR0, "card_id");
            if (iC == -1) {
                return;
            }
            while (s96VarR0.m0()) {
                List list = (List) wg4Var.c(s96VarR0.getLong(iC));
                if (list != null) {
                    mr6 mr6Var = new mr6(0L, 0L, null, null, null, null, 67108863);
                    mr6Var.a = s96VarR0.getLong(0);
                    mr6Var.b = s96VarR0.getLong(1);
                    String strT = s96VarR0.t(2);
                    strT.getClass();
                    mr6Var.c = strT;
                    String strT2 = s96VarR0.t(3);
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
                    mr6Var.e = (float) s96VarR0.getDouble(4);
                    mr6Var.f = ((int) s96VarR0.getLong(5)) != 0;
                    mr6Var.g = ((int) s96VarR0.getLong(6)) != 0;
                    mr6Var.h = s(s96VarR0.t(7));
                    mr6Var.i = w(s96VarR0.t(8));
                    mr6Var.j = s96VarR0.getLong(9);
                    mr6Var.k = ((int) s96VarR0.getLong(10)) != 0;
                    if (s96VarR0.isNull(11)) {
                        mr6Var.l = null;
                    } else {
                        mr6Var.l = s96VarR0.t(11);
                    }
                    if (s96VarR0.isNull(12)) {
                        mr6Var.m = null;
                    } else {
                        mr6Var.m = s96VarR0.t(12);
                    }
                    if (s96VarR0.isNull(13)) {
                        mr6Var.n = null;
                    } else {
                        mr6Var.n = s96VarR0.t(13);
                    }
                    if (s96VarR0.isNull(14)) {
                        mr6Var.o = null;
                    } else {
                        mr6Var.o = s96VarR0.t(14);
                    }
                    String strT3 = s96VarR0.t(15);
                    strT3.getClass();
                    mr6Var.p = strT3;
                    String strT4 = s96VarR0.t(16);
                    strT4.getClass();
                    mr6Var.q = strT4;
                    String strT5 = s96VarR0.t(17);
                    strT5.getClass();
                    mr6Var.r = strT5;
                    String strT6 = s96VarR0.t(18);
                    strT6.getClass();
                    mr6Var.s = strT6;
                    mr6Var.t = (int) s96VarR0.getLong(19);
                    list.add(mr6Var);
                }
            }
        } finally {
            s96VarR0.close();
        }
    }

    public final s33 Y(x31 x31Var) {
        x xVar = new x(this, x31Var);
        return f0a.a(this.a, true, new String[]{"carditem"}, xVar);
    }

    public final s33 Z() {
        b41 b41Var = new b41(this, 0);
        return f0a.a(this.a, true, new String[]{"Shortcut", "carditem"}, b41Var);
    }

    public final long a0(k21 k21Var) {
        k21Var.getClass();
        return ((Number) f89.g(this.a, false, true, new h41(this, k21Var, 1))).longValue();
    }

    public final void b0(long j, p11 p11Var) {
        p11Var.getClass();
        f89.g(this.a, false, true, new l41(this, p11Var, j, 2));
    }

    public final void c0(k21 k21Var) {
        f89.g(this.a, false, true, new h41(this, k21Var, 0));
    }

    public final void d0(long j, pq3 pq3Var) {
        pq3Var.getClass();
        f89.g(this.a, false, true, new m41(this, pq3Var, j, 3));
    }

    public final void e0(long j, gr3 gr3Var) {
        gr3Var.getClass();
        f89.g(this.a, false, true, new f41(this, gr3Var, j, 0));
    }

    public final void f0(long j, er3 er3Var) {
        er3Var.getClass();
        f89.g(this.a, false, true, new e41(this, er3Var, j, 1));
    }

    public final void g0(long j, pq3 pq3Var) {
        pq3Var.getClass();
        f89.g(this.a, false, true, new m41(this, pq3Var, j, 0));
    }

    public final void h0(long j, gr3 gr3Var) {
        gr3Var.getClass();
        f89.g(this.a, false, true, new f41(this, gr3Var, j, 1));
    }

    public final void i0(long j, er3 er3Var) {
        er3Var.getClass();
        f89.g(this.a, false, true, new e41(this, er3Var, j, 0));
    }

    public final void j0(long j, boolean z) {
        f89.g(this.a, false, true, new i41(1, j, z));
    }
}
