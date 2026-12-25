package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hc7 {
    public static final hc7 U;
    public static final hc7 V;
    public static final hc7 W;
    public static final hc7 X;
    public static final /* synthetic */ hc7[] Y;

    static {
        hc7 hc7Var = new hc7("StartInput", 0);
        U = hc7Var;
        hc7 hc7Var2 = new hc7("StopInput", 1);
        V = hc7Var2;
        hc7 hc7Var3 = new hc7("ShowKeyboard", 2);
        W = hc7Var3;
        hc7 hc7Var4 = new hc7("HideKeyboard", 3);
        X = hc7Var4;
        Y = new hc7[]{hc7Var, hc7Var2, hc7Var3, hc7Var4};
    }

    public static hc7 valueOf(String str) {
        return (hc7) Enum.valueOf(hc7.class, str);
    }

    public static hc7[] values() {
        return (hc7[]) Y.clone();
    }
}
