package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yl1 {
    public static final yl1 U;
    public static final yl1 V;
    public static final yl1 W;
    public static final yl1 X;
    public static final /* synthetic */ yl1[] Y;

    static {
        yl1 yl1Var = new yl1("ALWAYS_OVERRIDE", 0);
        U = yl1Var;
        yl1 yl1Var2 = new yl1("HIGH_PRIORITY_REQUIRED", 1);
        V = yl1Var2;
        yl1 yl1Var3 = new yl1("REQUIRED", 2);
        W = yl1Var3;
        yl1 yl1Var4 = new yl1("OPTIONAL", 3);
        X = yl1Var4;
        Y = new yl1[]{yl1Var, yl1Var2, yl1Var3, yl1Var4};
    }

    public static yl1 valueOf(String str) {
        return (yl1) Enum.valueOf(yl1.class, str);
    }

    public static yl1[] values() {
        return (yl1[]) Y.clone();
    }
}
