package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k1 {
    public static final k1 U;
    public static final k1 V;
    public static final k1 W;
    public static final /* synthetic */ k1[] X;

    static {
        k1 k1Var = new k1("BACK", 0);
        U = k1Var;
        k1 k1Var2 = new k1("HOME", 1);
        V = k1Var2;
        k1 k1Var3 = new k1("MULTITASKING", 2);
        W = k1Var3;
        X = new k1[]{k1Var, k1Var2, k1Var3};
    }

    public static k1 valueOf(String str) {
        return (k1) Enum.valueOf(k1.class, str);
    }

    public static k1[] values() {
        return (k1[]) X.clone();
    }
}
