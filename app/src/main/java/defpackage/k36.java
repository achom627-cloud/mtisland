package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k36 {
    public static final k36 U;
    public static final /* synthetic */ k36[] V;

    static {
        k36 k36Var = new k36("AUTOMATIC", 0);
        U = k36Var;
        V = new k36[]{k36Var, new k36("HARDWARE", 1), new k36("SOFTWARE", 2)};
    }

    public static k36 valueOf(String str) {
        return (k36) Enum.valueOf(k36.class, str);
    }

    public static k36[] values() {
        return (k36[]) V.clone();
    }
}
