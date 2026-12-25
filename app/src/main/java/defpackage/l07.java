package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l07 {
    public static final l07 U;
    public static final l07 V;
    public static final l07 W;
    public static final /* synthetic */ l07[] X;
    public static final /* synthetic */ ft2 Y;

    static {
        l07 l07Var = new l07("COLLAPSED", 0);
        U = l07Var;
        l07 l07Var2 = new l07("MINI", 1);
        V = l07Var2;
        l07 l07Var3 = new l07("EXPANDED", 2);
        W = l07Var3;
        l07[] l07VarArr = {l07Var, l07Var2, l07Var3};
        X = l07VarArr;
        Y = new ft2(l07VarArr);
    }

    public static l07 valueOf(String str) {
        return (l07) Enum.valueOf(l07.class, str);
    }

    public static l07[] values() {
        return (l07[]) X.clone();
    }
}
