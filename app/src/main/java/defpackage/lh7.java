package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lh7 {
    public static final lh7 U;
    public static final lh7 V;
    public static final /* synthetic */ lh7[] W;

    static {
        lh7 lh7Var = new lh7("DEFERRED", 0);
        U = lh7Var;
        lh7 lh7Var2 = new lh7("IMMEDIATE", 1);
        V = lh7Var2;
        W = new lh7[]{lh7Var, lh7Var2, new lh7("EXCLUSIVE", 2)};
    }

    public static lh7 valueOf(String str) {
        return (lh7) Enum.valueOf(lh7.class, str);
    }

    public static lh7[] values() {
        return (lh7[]) W.clone();
    }
}
