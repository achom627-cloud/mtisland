package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vy4 {
    public static final vy4 U;
    public static final vy4 V;
    public static final vy4 W;
    public static final /* synthetic */ vy4[] X;

    static {
        vy4 vy4Var = new vy4("Default", 0);
        U = vy4Var;
        vy4 vy4Var2 = new vy4("UserInput", 1);
        V = vy4Var2;
        vy4 vy4Var3 = new vy4("PreventUserInput", 2);
        W = vy4Var3;
        X = new vy4[]{vy4Var, vy4Var2, vy4Var3};
    }

    public static vy4 valueOf(String str) {
        return (vy4) Enum.valueOf(vy4.class, str);
    }

    public static vy4[] values() {
        return (vy4[]) X.clone();
    }
}
