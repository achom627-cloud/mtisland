package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dt1 {
    public static final dt1 U;
    public static final dt1 V;
    public static final dt1 W;
    public static final /* synthetic */ dt1[] X;

    static {
        dt1 dt1Var = new dt1("None", 0);
        U = dt1Var;
        dt1 dt1Var2 = new dt1("Cancelled", 1);
        V = dt1Var2;
        dt1 dt1Var3 = new dt1("Redirected", 2);
        W = dt1Var3;
        X = new dt1[]{dt1Var, dt1Var2, dt1Var3, new dt1("RedirectCancelled", 3)};
    }

    public static dt1 valueOf(String str) {
        return (dt1) Enum.valueOf(dt1.class, str);
    }

    public static dt1[] values() {
        return (dt1[]) X.clone();
    }
}
