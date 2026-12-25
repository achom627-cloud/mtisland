package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qq5 {
    public static final qq5 U;
    public static final qq5 V;
    public static final qq5 W;
    public static final /* synthetic */ qq5[] X;

    static {
        qq5 qq5Var = new qq5("Unknown", 0);
        U = qq5Var;
        qq5 qq5Var2 = new qq5("Dispatching", 1);
        V = qq5Var2;
        qq5 qq5Var3 = new qq5("NotDispatching", 2);
        W = qq5Var3;
        X = new qq5[]{qq5Var, qq5Var2, qq5Var3};
    }

    public static qq5 valueOf(String str) {
        return (qq5) Enum.valueOf(qq5.class, str);
    }

    public static qq5[] values() {
        return (qq5[]) X.clone();
    }
}
