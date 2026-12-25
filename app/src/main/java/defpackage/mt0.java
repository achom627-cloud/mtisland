package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mt0 {
    public static final mt0 U;
    public static final mt0 V;
    public static final mt0 W;
    public static final /* synthetic */ mt0[] X;
    public static final /* synthetic */ ft2 Y;

    static {
        mt0 mt0Var = new mt0("MODE_0", 0);
        U = mt0Var;
        mt0 mt0Var2 = new mt0("MODE_1", 1);
        V = mt0Var2;
        mt0 mt0Var3 = new mt0("MODE_2", 2);
        W = mt0Var3;
        mt0[] mt0VarArr = {mt0Var, mt0Var2, mt0Var3};
        X = mt0VarArr;
        Y = new ft2(mt0VarArr);
    }

    public static mt0 valueOf(String str) {
        return (mt0) Enum.valueOf(mt0.class, str);
    }

    public static mt0[] values() {
        return (mt0[]) X.clone();
    }
}
