package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ow5 {
    public static final g68 U;
    public static final ow5 V;
    public static final ow5 W;
    public static final ow5 X;
    public static final ow5 Y;
    public static final /* synthetic */ ow5[] Z;
    public static final /* synthetic */ ft2 a0;

    static {
        ow5 ow5Var = new ow5("LINE", 0);
        V = ow5Var;
        ow5 ow5Var2 = new ow5("WAVE", 1);
        W = ow5Var2;
        ow5 ow5Var3 = new ow5("GLOW", 2);
        X = ow5Var3;
        ow5 ow5Var4 = new ow5("SEGMENTS", 3);
        Y = ow5Var4;
        ow5[] ow5VarArr = {ow5Var, ow5Var2, ow5Var3, ow5Var4};
        Z = ow5VarArr;
        a0 = new ft2(ow5VarArr);
        U = new g68(21);
    }

    public static ow5 valueOf(String str) {
        return (ow5) Enum.valueOf(ow5.class, str);
    }

    public static ow5[] values() {
        return (ow5[]) Z.clone();
    }
}
