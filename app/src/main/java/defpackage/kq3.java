package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum kq3 implements uy3 {
    V("ICON_ANIMATION_DEFAULT"),
    W("ICON_ANIMATION_STATIC"),
    X("ICON_ANIMATION_CROSSED"),
    Y("ICON_ANIMATION_ANIMATED"),
    Z("UNRECOGNIZED");

    public final int U;

    kq3(String str) {
        this.U = i;
    }

    public static kq3 a(int i) {
        if (i == 0) {
            return V;
        }
        if (i == 1) {
            return W;
        }
        if (i == 2) {
            return X;
        }
        if (i != 3) {
            return null;
        }
        return Y;
    }

    public final int b() {
        if (this != Z) {
            return this.U;
        }
        ev2.o("Can't get the number of an unknown enum value.");
        return 0;
    }
}
