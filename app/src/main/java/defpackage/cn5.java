package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cn5 {
    public static final cn5 U;
    public static final cn5 V;
    public static final cn5 W;
    public static final cn5 X;
    public static final /* synthetic */ cn5[] Y;
    public static final /* synthetic */ ft2 Z;

    static {
        cn5 cn5Var = new cn5("DEFAULT", 0);
        U = cn5Var;
        cn5 cn5Var2 = new cn5("DEFAULT_OUTLINE", 1);
        V = cn5Var2;
        cn5 cn5Var3 = new cn5("LINES", 2);
        W = cn5Var3;
        cn5 cn5Var4 = new cn5("ALTERNATIVE", 3);
        X = cn5Var4;
        cn5[] cn5VarArr = {cn5Var, cn5Var2, cn5Var3, cn5Var4};
        Y = cn5VarArr;
        Z = new ft2(cn5VarArr);
    }

    public static cn5 valueOf(String str) {
        return (cn5) Enum.valueOf(cn5.class, str);
    }

    public static cn5[] values() {
        return (cn5[]) Y.clone();
    }
}
