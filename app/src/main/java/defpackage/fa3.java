package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fa3 {
    public static final fa3 U;
    public static final fa3 V;
    public static final fa3 W;
    public static final /* synthetic */ fa3[] X;

    static {
        fa3 fa3Var = new fa3("UNKNOWN", 0);
        U = fa3Var;
        fa3 fa3Var2 = new fa3("DEFAULT", 1);
        V = fa3Var2;
        fa3 fa3Var3 = new fa3("YUV", 2);
        W = fa3Var3;
        X = new fa3[]{fa3Var, fa3Var2, fa3Var3};
    }

    public static fa3 valueOf(String str) {
        return (fa3) Enum.valueOf(fa3.class, str);
    }

    public static fa3[] values() {
        return (fa3[]) X.clone();
    }
}
