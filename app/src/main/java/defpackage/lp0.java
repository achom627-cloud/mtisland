package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lp0 {
    public static final lp0 U;
    public static final lp0 V;
    public static final lp0 W;
    public static final /* synthetic */ lp0[] X;

    static {
        lp0 lp0Var = new lp0("CARD", 0);
        U = lp0Var;
        lp0 lp0Var2 = new lp0("OUTLINE", 1);
        V = lp0Var2;
        lp0 lp0Var3 = new lp0("RIPPLE", 2);
        W = lp0Var3;
        X = new lp0[]{lp0Var, lp0Var2, lp0Var3};
    }

    public static lp0 valueOf(String str) {
        return (lp0) Enum.valueOf(lp0.class, str);
    }

    public static lp0[] values() {
        return (lp0[]) X.clone();
    }
}
