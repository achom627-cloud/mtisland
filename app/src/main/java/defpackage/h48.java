package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h48 {
    public static final h48 b = new h48(0);
    public static final h48 c = new h48(1);
    public static final h48 d = new h48(2);
    public static final h48 e = new h48(3);
    public static final h48 f = new h48(4);
    public static final h48 g = new h48(5);
    public static final h48 h = new h48(6);
    public final /* synthetic */ int a;

    public /* synthetic */ h48(int i) {
        this.a = i;
    }

    public final boolean a(int i) {
        switch (this.a) {
            case 0:
                return i == 0 || i == 1 || i == 2 || i == 3 || i == 4;
            case 1:
                switch (i) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        return true;
                    case 8:
                    default:
                        return false;
                }
            case 2:
                return zi8.a(i) != 0;
            case 3:
                return ((i < 0 || i > 13) ? 0 : i + 1) != 0;
            case 4:
                return ((i < 0 || i > 6) ? 0 : i + 1) != 0;
            case 5:
                return i == 0 || i == 1 || i == 2 || i == 99;
            default:
                return i == 0 || i == 1;
        }
    }
}
