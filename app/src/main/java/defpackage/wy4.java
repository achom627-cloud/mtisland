package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wy4 {
    public static final wy4 U;
    public static final /* synthetic */ wy4[] V;

    static {
        wy4 wy4Var = new wy4("Default", 0);
        U = wy4Var;
        V = new wy4[]{wy4Var, new wy4("UserInput", 1), new wy4("PreventUserInput", 2)};
    }

    public static wy4 valueOf(String str) {
        return (wy4) Enum.valueOf(wy4.class, str);
    }

    public static wy4[] values() {
        return (wy4[]) V.clone();
    }
}
