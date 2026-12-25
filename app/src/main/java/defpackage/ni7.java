package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ni7 {
    public static final ni7 U;
    public static final ni7 V;
    public static final ni7 W;
    public static final /* synthetic */ ni7[] X;

    static {
        ni7 ni7Var = new ni7("ContinueTraversal", 0);
        U = ni7Var;
        ni7 ni7Var2 = new ni7("SkipSubtreeAndContinueTraversal", 1);
        V = ni7Var2;
        ni7 ni7Var3 = new ni7("CancelTraversal", 2);
        W = ni7Var3;
        X = new ni7[]{ni7Var, ni7Var2, ni7Var3};
    }

    public static ni7 valueOf(String str) {
        return (ni7) Enum.valueOf(ni7.class, str);
    }

    public static ni7[] values() {
        return (ni7[]) X.clone();
    }
}
