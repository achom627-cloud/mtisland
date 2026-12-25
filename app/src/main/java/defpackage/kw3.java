package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kw3 {
    public static final kw3 U;
    public static final kw3 V;
    public static final kw3 W;
    public static final /* synthetic */ kw3[] X;

    static {
        kw3 kw3Var = new kw3("Focused", 0);
        U = kw3Var;
        kw3 kw3Var2 = new kw3("UnfocusedEmpty", 1);
        V = kw3Var2;
        kw3 kw3Var3 = new kw3("UnfocusedNotEmpty", 2);
        W = kw3Var3;
        X = new kw3[]{kw3Var, kw3Var2, kw3Var3};
    }

    public static kw3 valueOf(String str) {
        return (kw3) Enum.valueOf(kw3.class, str);
    }

    public static kw3[] values() {
        return (kw3[]) X.clone();
    }
}
