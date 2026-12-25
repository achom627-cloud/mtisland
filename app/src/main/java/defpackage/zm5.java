package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zm5 {
    public static final zm5 U;
    public static final zm5 V;
    public static final zm5 W;
    public static final zm5 X;
    public static final zm5 Y;
    public static final zm5 Z;
    public static final zm5 a0;
    public static final zm5 b0;
    public static final zm5 c0;
    public static final /* synthetic */ zm5[] d0;
    public static final /* synthetic */ ft2 e0;

    static {
        zm5 zm5Var = new zm5("NONE", 0);
        U = zm5Var;
        zm5 zm5Var2 = new zm5("COVER", 1);
        V = zm5Var2;
        zm5 zm5Var3 = new zm5("COVER_2", 2);
        W = zm5Var3;
        zm5 zm5Var4 = new zm5("COVER_3", 3);
        X = zm5Var4;
        zm5 zm5Var5 = new zm5("COVER_4", 4);
        Y = zm5Var5;
        zm5 zm5Var6 = new zm5("WAVES", 5);
        Z = zm5Var6;
        zm5 zm5Var7 = new zm5("GRADIENT", 6);
        a0 = zm5Var7;
        zm5 zm5Var8 = new zm5("GRADIENT_DOTS", 7);
        b0 = zm5Var8;
        zm5 zm5Var9 = new zm5("RAIN", 8);
        c0 = zm5Var9;
        zm5[] zm5VarArr = {zm5Var, zm5Var2, zm5Var3, zm5Var4, zm5Var5, zm5Var6, zm5Var7, zm5Var8, zm5Var9};
        d0 = zm5VarArr;
        e0 = new ft2(zm5VarArr);
    }

    public static zm5 valueOf(String str) {
        return (zm5) Enum.valueOf(zm5.class, str);
    }

    public static zm5[] values() {
        return (zm5[]) d0.clone();
    }
}
