package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class du4 {
    public static final du4 U;
    public static final du4 V;
    public static final du4 W;
    public static final /* synthetic */ du4[] X;

    static {
        du4 du4Var = new du4("Hidden", 0);
        U = du4Var;
        du4 du4Var2 = new du4("Expanded", 1);
        V = du4Var2;
        du4 du4Var3 = new du4("HalfExpanded", 2);
        W = du4Var3;
        X = new du4[]{du4Var, du4Var2, du4Var3};
    }

    public static du4 valueOf(String str) {
        return (du4) Enum.valueOf(du4.class, str);
    }

    public static du4[] values() {
        return (du4[]) X.clone();
    }
}
