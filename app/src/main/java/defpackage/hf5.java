package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hf5 {
    public static final hf5 U;
    public static final hf5 V;
    public static final hf5 W;
    public static final hf5 X;
    public static final /* synthetic */ hf5[] Y;
    public static final /* synthetic */ ft2 Z;

    static {
        hf5 hf5Var = new hf5("NORMAL", 0);
        U = hf5Var;
        hf5 hf5Var2 = new hf5("CAPSULE_EDITING", 1);
        V = hf5Var2;
        hf5 hf5Var3 = new hf5("SCREEN_RADIUS_EDITING", 2);
        W = hf5Var3;
        hf5 hf5Var4 = new hf5("DEBUGGING_MODE", 3);
        X = hf5Var4;
        hf5[] hf5VarArr = {hf5Var, hf5Var2, hf5Var3, hf5Var4};
        Y = hf5VarArr;
        Z = new ft2(hf5VarArr);
    }

    public static hf5 valueOf(String str) {
        return (hf5) Enum.valueOf(hf5.class, str);
    }

    public static hf5[] values() {
        return (hf5[]) Y.clone();
    }
}
