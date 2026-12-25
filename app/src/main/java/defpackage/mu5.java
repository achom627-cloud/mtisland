package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mu5 {
    public static final mu5 U;
    public static final mu5 V;
    public static final mu5 W;
    public static final /* synthetic */ mu5[] X;

    static {
        mu5 mu5Var = new mu5("DEFAULT", 0);
        U = mu5Var;
        mu5 mu5Var2 = new mu5("VERY_LOW", 1);
        V = mu5Var2;
        mu5 mu5Var3 = new mu5("HIGHEST", 2);
        W = mu5Var3;
        X = new mu5[]{mu5Var, mu5Var2, mu5Var3};
    }

    public static mu5 valueOf(String str) {
        return (mu5) Enum.valueOf(mu5.class, str);
    }

    public static mu5[] values() {
        return (mu5[]) X.clone();
    }
}
