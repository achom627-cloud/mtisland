package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k56 {
    public static final k56 U;
    public static final k56 V;
    public static final /* synthetic */ k56[] W;

    static {
        k56 k56Var = new k56("Ltr", 0);
        U = k56Var;
        k56 k56Var2 = new k56("Rtl", 1);
        V = k56Var2;
        W = new k56[]{k56Var, k56Var2};
    }

    public static k56 valueOf(String str) {
        return (k56) Enum.valueOf(k56.class, str);
    }

    public static k56[] values() {
        return (k56[]) W.clone();
    }
}
