package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h21 {
    public static final m7a U;
    public static final h21 V;
    public static final h21 W;
    public static final /* synthetic */ h21[] X;
    public static final /* synthetic */ ft2 Y;

    static {
        h21 h21Var = new h21("CLASSIC", 0);
        V = h21Var;
        h21 h21Var2 = new h21("EXPRESSIVE", 1);
        W = h21Var2;
        h21[] h21VarArr = {h21Var, h21Var2};
        X = h21VarArr;
        Y = new ft2(h21VarArr);
        U = new m7a(12);
    }

    public static h21 valueOf(String str) {
        return (h21) Enum.valueOf(h21.class, str);
    }

    public static h21[] values() {
        return (h21[]) X.clone();
    }
}
