package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ur0 {
    public static final ur0 U;
    public static final ur0 V;
    public static final ur0 W;
    public static final ur0 X;
    public static final /* synthetic */ ur0[] Y;
    public static final /* synthetic */ ft2 Z;

    static {
        ur0 ur0Var = new ur0("LEFT", 0);
        U = ur0Var;
        ur0 ur0Var2 = new ur0("RIGHT", 1);
        V = ur0Var2;
        ur0 ur0Var3 = new ur0("CUSTOM", 2);
        W = ur0Var3;
        ur0 ur0Var4 = new ur0("ICON", 3);
        X = ur0Var4;
        ur0[] ur0VarArr = {ur0Var, ur0Var2, ur0Var3, ur0Var4};
        Y = ur0VarArr;
        Z = new ft2(ur0VarArr);
    }

    public static ur0 valueOf(String str) {
        return (ur0) Enum.valueOf(ur0.class, str);
    }

    public static ur0[] values() {
        return (ur0[]) Y.clone();
    }
}
