package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ep5 {
    public static final ep5 U;
    public static final ep5 V;
    public static final /* synthetic */ ep5[] W;

    static {
        ep5 ep5Var = new ep5("APP_ICON", 0);
        U = ep5Var;
        ep5 ep5Var2 = new ep5("EQUALISER_ONE", 1);
        V = ep5Var2;
        W = new ep5[]{ep5Var, ep5Var2};
    }

    public static ep5 valueOf(String str) {
        return (ep5) Enum.valueOf(ep5.class, str);
    }

    public static ep5[] values() {
        return (ep5[]) W.clone();
    }
}
