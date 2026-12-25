package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x47 {
    public static final x47 U;
    public static final x47 V;
    public static final /* synthetic */ x47[] W;

    static {
        x47 x47Var = new x47("FEATURE_COMBINATION_TABLE", 0);
        U = x47Var;
        x47 x47Var2 = new x47("CAPTURE_SESSION_TABLES", 1);
        V = x47Var2;
        W = new x47[]{x47Var, x47Var2};
    }

    public static x47 valueOf(String str) {
        return (x47) Enum.valueOf(x47.class, str);
    }

    public static x47[] values() {
        return (x47[]) W.clone();
    }
}
