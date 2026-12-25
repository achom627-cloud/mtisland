package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public enum rq3 implements uy3 {
    V("NO_EFFECT"),
    W("LIQUID"),
    X("ABERRATION"),
    Y("HOLOGRAM"),
    Z("GLITTER"),
    a0("LIGHT_LIQUID"),
    b0("DITHER"),
    c0("PIXEL"),
    d0("GLOW"),
    e0("VICE"),
    f0("UNRECOGNIZED");

    public final int U;

    rq3(String str) {
        this.U = i;
    }

    public static rq3 a(int i) {
        switch (i) {
            case 0:
                return V;
            case 1:
                return W;
            case 2:
                return X;
            case 3:
                return Y;
            case 4:
                return Z;
            case 5:
                return a0;
            case 6:
                return b0;
            case 7:
                return c0;
            case 8:
                return d0;
            case 9:
                return e0;
            default:
                return null;
        }
    }

    public final int b() {
        if (this != f0) {
            return this.U;
        }
        ev2.o("Can't get the number of an unknown enum value.");
        return 0;
    }
}
