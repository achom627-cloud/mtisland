package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oe2 {
    public static final oe2 U;
    public static final oe2 V;
    public static final oe2 W;
    public static final oe2 X;
    public static final oe2 Y;
    public static final /* synthetic */ oe2[] Z;

    static {
        oe2 oe2Var = new oe2("NEVER", 0);
        U = oe2Var;
        oe2 oe2Var2 = new oe2("IMMEDIETLY", 1);
        V = oe2Var2;
        oe2 oe2Var3 = new oe2("HALF_MINUTE", 2);
        W = oe2Var3;
        oe2 oe2Var4 = new oe2("MINUTE", 3);
        X = oe2Var4;
        oe2 oe2Var5 = new oe2("FIVE_MINUTES", 4);
        Y = oe2Var5;
        Z = new oe2[]{oe2Var, oe2Var2, oe2Var3, oe2Var4, oe2Var5};
    }

    public static oe2 valueOf(String str) {
        return (oe2) Enum.valueOf(oe2.class, str);
    }

    public static oe2[] values() {
        return (oe2[]) Z.clone();
    }
}
