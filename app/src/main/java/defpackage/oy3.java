package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oy3 {
    public static final oy3 U;
    public static final oy3 V;
    public static final oy3 W;
    public static final /* synthetic */ oy3[] X;

    static {
        oy3 oy3Var = new oy3("UNKNOWN", 0);
        U = oy3Var;
        oy3 oy3Var2 = new oy3("VALID", 1);
        V = oy3Var2;
        oy3 oy3Var3 = new oy3("INVALID", 2);
        W = oy3Var3;
        X = new oy3[]{oy3Var, oy3Var2, oy3Var3};
    }

    public static oy3 valueOf(String str) {
        return (oy3) Enum.valueOf(oy3.class, str);
    }

    public static oy3[] values() {
        return (oy3[]) X.clone();
    }
}
