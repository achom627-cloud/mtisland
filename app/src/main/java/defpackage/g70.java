package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g70 {
    public static final g70 U;
    public static final g70 V;
    public static final g70 W;
    public static final g70 X;
    public static final /* synthetic */ g70[] Y;
    public static final /* synthetic */ ft2 Z;

    static {
        g70 g70Var = new g70("NO", 0);
        U = g70Var;
        g70 g70Var2 = new g70("NORMAL", 1);
        V = g70Var2;
        g70 g70Var3 = new g70("HIGH", 2);
        W = g70Var3;
        g70 g70Var4 = new g70("HIGHEST", 3);
        X = g70Var4;
        g70[] g70VarArr = {g70Var, g70Var2, g70Var3, g70Var4};
        Y = g70VarArr;
        Z = new ft2(g70VarArr);
    }

    public static g70 valueOf(String str) {
        return (g70) Enum.valueOf(g70.class, str);
    }

    public static g70[] values() {
        return (g70[]) Y.clone();
    }
}
