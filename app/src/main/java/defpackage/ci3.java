package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ci3 {
    public static final ci3 U;
    public static final ci3 V;
    public static final ci3 W;
    public static final /* synthetic */ ci3[] X;

    static {
        ci3 ci3Var = new ci3("None", 0);
        U = ci3Var;
        ci3 ci3Var2 = new ci3("Selection", 1);
        V = ci3Var2;
        ci3 ci3Var3 = new ci3("Cursor", 2);
        W = ci3Var3;
        X = new ci3[]{ci3Var, ci3Var2, ci3Var3};
    }

    public static ci3 valueOf(String str) {
        return (ci3) Enum.valueOf(ci3.class, str);
    }

    public static ci3[] values() {
        return (ci3[]) X.clone();
    }
}
