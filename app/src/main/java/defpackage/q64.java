package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q64 {
    public static final q64 U;
    public static final q64 V;
    public static final q64 W;
    public static final q64 X;
    public static final q64 Y;
    public static final /* synthetic */ q64[] Z;

    static {
        q64 q64Var = new q64("Measuring", 0);
        U = q64Var;
        q64 q64Var2 = new q64("LookaheadMeasuring", 1);
        V = q64Var2;
        q64 q64Var3 = new q64("LayingOut", 2);
        W = q64Var3;
        q64 q64Var4 = new q64("LookaheadLayingOut", 3);
        X = q64Var4;
        q64 q64Var5 = new q64("Idle", 4);
        Y = q64Var5;
        Z = new q64[]{q64Var, q64Var2, q64Var3, q64Var4, q64Var5};
    }

    public static q64 valueOf(String str) {
        return (q64) Enum.valueOf(q64.class, str);
    }

    public static q64[] values() {
        return (q64[]) Z.clone();
    }
}
