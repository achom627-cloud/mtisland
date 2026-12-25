package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eq5 {
    public static final eq5 U;
    public static final eq5 V;
    public static final eq5 W;
    public static final /* synthetic */ eq5[] X;

    static {
        eq5 eq5Var = new eq5("Initial", 0);
        U = eq5Var;
        eq5 eq5Var2 = new eq5("Main", 1);
        V = eq5Var2;
        eq5 eq5Var3 = new eq5("Final", 2);
        W = eq5Var3;
        X = new eq5[]{eq5Var, eq5Var2, eq5Var3};
    }

    public static eq5 valueOf(String str) {
        return (eq5) Enum.valueOf(eq5.class, str);
    }

    public static eq5[] values() {
        return (eq5[]) X.clone();
    }
}
