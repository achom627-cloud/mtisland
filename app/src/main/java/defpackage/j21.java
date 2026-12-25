package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j21 {
    public static final j21 U;
    public static final j21 V;
    public static final j21 W;
    public static final j21 X;
    public static final j21 Y;
    public static final j21 Z;
    public static final /* synthetic */ j21[] a0;
    public static final /* synthetic */ ft2 b0;

    static {
        j21 j21Var = new j21("TAP", 0);
        U = j21Var;
        j21 j21Var2 = new j21("LONG_PRESS", 1);
        V = j21Var2;
        j21 j21Var3 = new j21("DOUBLE_TAP", 2);
        W = j21Var3;
        j21 j21Var4 = new j21("NONE", 3);
        X = j21Var4;
        j21 j21Var5 = new j21("SWIPE_LEFT", 4);
        Y = j21Var5;
        j21 j21Var6 = new j21("SWIPE_RIGHT", 5);
        Z = j21Var6;
        j21[] j21VarArr = {j21Var, j21Var2, j21Var3, j21Var4, j21Var5, j21Var6};
        a0 = j21VarArr;
        b0 = new ft2(j21VarArr);
    }

    public static j21 valueOf(String str) {
        return (j21) Enum.valueOf(j21.class, str);
    }

    public static j21[] values() {
        return (j21[]) a0.clone();
    }
}
