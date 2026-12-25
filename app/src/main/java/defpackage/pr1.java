package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pr1 {
    public static final pr1 U;
    public static final pr1 V;
    public static final pr1 W;
    public static final pr1 X;
    public static final pr1 Y;
    public static final /* synthetic */ pr1[] Z;
    public static final /* synthetic */ ft2 a0;

    static {
        pr1 pr1Var = new pr1("NO_COVER", 0);
        U = pr1Var;
        pr1 pr1Var2 = new pr1("STYLE_0", 1);
        V = pr1Var2;
        pr1 pr1Var3 = new pr1("STYLE_1", 2);
        W = pr1Var3;
        pr1 pr1Var4 = new pr1("STYLE_2", 3);
        X = pr1Var4;
        pr1 pr1Var5 = new pr1("STYLE_3", 4);
        Y = pr1Var5;
        pr1[] pr1VarArr = {pr1Var, pr1Var2, pr1Var3, pr1Var4, pr1Var5};
        Z = pr1VarArr;
        a0 = new ft2(pr1VarArr);
    }

    public static pr1 valueOf(String str) {
        return (pr1) Enum.valueOf(pr1.class, str);
    }

    public static pr1[] values() {
        return (pr1[]) Z.clone();
    }
}
