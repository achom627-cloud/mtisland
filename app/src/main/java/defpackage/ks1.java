package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ks1 {
    public static final ks1 U;
    public static final ks1 V;
    public static final ks1 W;
    public static final /* synthetic */ ks1[] X;

    static {
        ks1 ks1Var = new ks1("CROSSED", 0);
        U = ks1Var;
        ks1 ks1Var2 = new ks1("NOT_CROSSED", 1);
        V = ks1Var2;
        ks1 ks1Var3 = new ks1("COLLAPSED", 2);
        W = ks1Var3;
        X = new ks1[]{ks1Var, ks1Var2, ks1Var3};
    }

    public static ks1 valueOf(String str) {
        return (ks1) Enum.valueOf(ks1.class, str);
    }

    public static ks1[] values() {
        return (ks1[]) X.clone();
    }
}
