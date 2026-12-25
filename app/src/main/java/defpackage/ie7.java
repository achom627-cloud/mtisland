package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ie7 {
    public static final ie7 U;
    public static final ie7 V;
    public static final ie7 W;
    public static final /* synthetic */ ie7[] X;

    static {
        ie7 ie7Var = new ie7("TITLE", 0);
        U = ie7Var;
        ie7 ie7Var2 = new ie7("MAIN", 1);
        V = ie7Var2;
        ie7 ie7Var3 = new ie7("ON_BUTTON", 2);
        W = ie7Var3;
        X = new ie7[]{ie7Var, ie7Var2, ie7Var3};
    }

    public static ie7 valueOf(String str) {
        return (ie7) Enum.valueOf(ie7.class, str);
    }

    public static ie7[] values() {
        return (ie7[]) X.clone();
    }
}
