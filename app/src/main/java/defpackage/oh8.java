package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oh8 {
    public static final oh8 U;
    public static final oh8 V;
    public static final oh8 W;
    public static final oh8 X;
    public static final /* synthetic */ oh8[] Y;

    static {
        oh8 oh8Var = new oh8("PROCESSED", 0);
        U = oh8Var;
        oh8 oh8Var2 = new oh8("REFUSED", 1);
        V = oh8Var2;
        oh8 oh8Var3 = new oh8("DROPPED", 2);
        W = oh8Var3;
        oh8 oh8Var4 = new oh8("MISCARRIED", 3);
        X = oh8Var4;
        Y = new oh8[]{oh8Var, oh8Var2, oh8Var3, oh8Var4};
    }

    public static oh8[] values() {
        return (oh8[]) Y.clone();
    }
}
