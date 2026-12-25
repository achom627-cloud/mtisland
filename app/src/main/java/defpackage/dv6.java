package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dv6 {
    public static final dv6 U;
    public static final dv6 V;
    public static final dv6 W;
    public static final /* synthetic */ dv6[] X;

    static {
        dv6 dv6Var = new dv6("VOLUME", 0);
        U = dv6Var;
        dv6 dv6Var2 = new dv6("BRIGHTNESS", 1);
        V = dv6Var2;
        dv6 dv6Var3 = new dv6("FLASHLIGHT", 2);
        W = dv6Var3;
        X = new dv6[]{dv6Var, dv6Var2, dv6Var3};
    }

    public static dv6 valueOf(String str) {
        return (dv6) Enum.valueOf(dv6.class, str);
    }

    public static dv6[] values() {
        return (dv6[]) X.clone();
    }
}
