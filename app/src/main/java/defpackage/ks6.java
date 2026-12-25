package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ks6 {
    public static final g68 U;
    public static final ks6 V;
    public static final ks6 W;
    public static final /* synthetic */ ks6[] X;
    public static final /* synthetic */ ft2 Y;

    static {
        ks6 ks6Var = new ks6("SWAP", 0);
        V = ks6Var;
        ks6 ks6Var2 = new ks6("OPEN", 1);
        W = ks6Var2;
        ks6[] ks6VarArr = {ks6Var, ks6Var2};
        X = ks6VarArr;
        Y = new ft2(ks6VarArr);
        U = new g68(23);
    }

    public static ks6 valueOf(String str) {
        return (ks6) Enum.valueOf(ks6.class, str);
    }

    public static ks6[] values() {
        return (ks6[]) X.clone();
    }
}
