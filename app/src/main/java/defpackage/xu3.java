package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xu3 {
    public static final xu3 U;
    public static final xu3 V;
    public static final xu3 W;
    public static final /* synthetic */ xu3[] X;

    static {
        xu3 xu3Var = new xu3("Yes", 0);
        U = xu3Var;
        xu3 xu3Var2 = new xu3("No", 1);
        V = xu3Var2;
        xu3 xu3Var3 = new xu3("NotInitialized", 2);
        W = xu3Var3;
        X = new xu3[]{xu3Var, xu3Var2, xu3Var3};
    }

    public static xu3 valueOf(String str) {
        return (xu3) Enum.valueOf(xu3.class, str);
    }

    public static xu3[] values() {
        return (xu3[]) X.clone();
    }
}
