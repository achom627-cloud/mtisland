package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b04 {
    public static final b04 U;
    public static final b04 V;
    public static final b04 W;
    public static final b04 X;
    public static final /* synthetic */ b04[] Y;

    static {
        b04 b04Var = new b04("LookaheadMeasurement", 0);
        U = b04Var;
        b04 b04Var2 = new b04("LookaheadPlacement", 1);
        V = b04Var2;
        b04 b04Var3 = new b04("Measurement", 2);
        W = b04Var3;
        b04 b04Var4 = new b04("Placement", 3);
        X = b04Var4;
        Y = new b04[]{b04Var, b04Var2, b04Var3, b04Var4};
    }

    public static b04 valueOf(String str) {
        return (b04) Enum.valueOf(b04.class, str);
    }

    public static b04[] values() {
        return (b04[]) Y.clone();
    }
}
