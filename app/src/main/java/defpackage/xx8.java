package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xx8 {
    public static final xx8 b = new xx8(0);
    public static final xx8 c = new xx8(1);
    public static final xx8 d = new xx8(2);
    public static final xx8 e = new xx8(3);
    public static final xx8 f = new xx8(4);
    public static final xx8 g = new xx8(5);
    public static final xx8 h = new xx8(6);
    public static final xx8 i = new xx8(7);
    public static final xx8 j = new xx8(8);
    public final /* synthetic */ int a;

    public /* synthetic */ xx8(int i2) {
        this.a = i2;
    }

    public final boolean a(int i2) {
        pd9 pd9Var;
        switch (this.a) {
            case 0:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        return true;
                    default:
                        return false;
                }
            case 1:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    default:
                        switch (i2) {
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                            case 29:
                            case 30:
                            case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                            case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                                break;
                            default:
                                return false;
                        }
                        break;
                }
                return true;
            case 2:
                return zi8.b(i2) != 0;
            case 3:
                if (i2 == 0) {
                    pd9Var = pd9.V;
                } else if (i2 == 1) {
                    pd9Var = pd9.W;
                } else if (i2 == 2) {
                    pd9Var = pd9.X;
                } else if (i2 == 3) {
                    pd9Var = pd9.Y;
                } else if (i2 != 4) {
                    pd9Var = i2 != 5 ? null : pd9.a0;
                } else {
                    pd9Var = pd9.Z;
                }
                return pd9Var != null;
            case 4:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case 5:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                        return true;
                    case 14:
                    case 15:
                    case 16:
                    default:
                        return false;
                }
            case 6:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                    default:
                        return false;
                }
            case 7:
                return i2 == 0 || i2 == 1;
            default:
                return i2 == 0 || i2 == 1;
        }
    }
}
