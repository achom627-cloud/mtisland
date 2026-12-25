package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum hr3 implements uy3 {
    V("ICON_STYLE_TONAL"),
    W("ICON_STYLE_FILLED"),
    X("ICON_STYLE_PLAIN"),
    Y("UNRECOGNIZED");

    public final int U;

    hr3(String str) {
        this.U = i;
    }

    public static hr3 a(int i) {
        if (i == 0) {
            return V;
        }
        if (i == 1) {
            return W;
        }
        if (i != 2) {
            return null;
        }
        return X;
    }

    public final int b() {
        if (this != Y) {
            return this.U;
        }
        ev2.o("Can't get the number of an unknown enum value.");
        return 0;
    }
}
