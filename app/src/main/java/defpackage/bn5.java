package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bn5 {
    public static final bn5 U;
    public static final bn5 V;
    public static final bn5 W;
    public static final bn5 X;
    public static final bn5 Y;
    public static final /* synthetic */ bn5[] Z;

    static {
        bn5 bn5Var = new bn5("NONE", 0);
        U = bn5Var;
        bn5 bn5Var2 = new bn5("SOLID", 1);
        V = bn5Var2;
        bn5 bn5Var3 = new bn5("OUTLINE", 2);
        W = bn5Var3;
        bn5 bn5Var4 = new bn5("TONAL", 3);
        X = bn5Var4;
        bn5 bn5Var5 = new bn5("OUTLINE_TONAL", 4);
        Y = bn5Var5;
        Z = new bn5[]{bn5Var, bn5Var2, bn5Var3, bn5Var4, bn5Var5};
    }

    public static bn5 valueOf(String str) {
        return (bn5) Enum.valueOf(bn5.class, str);
    }

    public static bn5[] values() {
        return (bn5[]) Z.clone();
    }
}
