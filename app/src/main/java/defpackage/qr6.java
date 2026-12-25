package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qr6 {
    public final c86 a;
    public final x45 b = new x45(this);

    public qr6(c86 c86Var) {
        this.a = c86Var;
    }

    public static String a(er3 er3Var) {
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
    public static er3 b(String str) {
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

    public final void c(mr6 mr6Var) {
        mr6Var.getClass();
        f89.g(this.a, false, true, new qp5(12, this, mr6Var));
    }
}
