package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class de6 {
    public static final de6 U;
    public static final de6 V;
    public static final de6 W;
    public static final /* synthetic */ de6[] X;

    static {
        de6 de6Var = new de6("PHONE", 0);
        U = de6Var;
        de6 de6Var2 = new de6("FOLDABLE", 1);
        V = de6Var2;
        de6 de6Var3 = new de6("TABLET", 2);
        W = de6Var3;
        X = new de6[]{de6Var, de6Var2, de6Var3};
    }

    public static de6 valueOf(String str) {
        return (de6) Enum.valueOf(de6.class, str);
    }

    public static de6[] values() {
        return (de6[]) X.clone();
    }
}
