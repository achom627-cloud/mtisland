package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fh4 {
    public static final fh4 U;
    public static final fh4 V;
    public static final fh4 W;
    public static final /* synthetic */ fh4[] X;

    static {
        fh4 fh4Var = new fh4("IsPlacedInLookahead", 0);
        U = fh4Var;
        fh4 fh4Var2 = new fh4("IsPlacedInApproach", 1);
        V = fh4Var2;
        fh4 fh4Var3 = new fh4("IsNotPlaced", 2);
        W = fh4Var3;
        X = new fh4[]{fh4Var, fh4Var2, fh4Var3};
    }

    public static fh4 valueOf(String str) {
        return (fh4) Enum.valueOf(fh4.class, str);
    }

    public static fh4[] values() {
        return (fh4[]) X.clone();
    }
}
