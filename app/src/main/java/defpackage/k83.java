package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k83 {
    public static final k83 U;
    public static final k83 V;
    public static final k83 W;
    public static final k83 X;
    public static final /* synthetic */ k83[] Y;

    static {
        k83 k83Var = new k83("STARTED", 0);
        U = k83Var;
        k83 k83Var2 = new k83("FRAME_INFO_COMPLETE", 1);
        V = k83Var2;
        k83 k83Var3 = new k83("STREAM_RESULTS_COMPLETE", 2);
        W = k83Var3;
        k83 k83Var4 = new k83("COMPLETE", 3);
        X = k83Var4;
        Y = new k83[]{k83Var, k83Var2, k83Var3, k83Var4};
    }

    public static k83 valueOf(String str) {
        return (k83) Enum.valueOf(k83.class, str);
    }

    public static k83[] values() {
        return (k83[]) Y.clone();
    }
}
