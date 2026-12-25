package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ao4 {
    public static final ao4 U;
    public static final ao4 V;
    public static final /* synthetic */ ao4[] W;

    static {
        ao4 ao4Var = new ao4("Min", 0);
        U = ao4Var;
        ao4 ao4Var2 = new ao4("Max", 1);
        V = ao4Var2;
        W = new ao4[]{ao4Var, ao4Var2};
    }

    public static ao4 valueOf(String str) {
        return (ao4) Enum.valueOf(ao4.class, str);
    }

    public static ao4[] values() {
        return (ao4[]) W.clone();
    }
}
