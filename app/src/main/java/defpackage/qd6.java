package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qd6 {
    public static final qd6 U;
    public static final qd6 V;
    public static final /* synthetic */ qd6[] W;

    static {
        qd6 qd6Var = new qd6("PORTRAIT", 0);
        U = qd6Var;
        qd6 qd6Var2 = new qd6("LANDSCAPE", 1);
        V = qd6Var2;
        W = new qd6[]{qd6Var, qd6Var2};
    }

    public static qd6 valueOf(String str) {
        return (qd6) Enum.valueOf(qd6.class, str);
    }

    public static qd6[] values() {
        return (qd6[]) W.clone();
    }
}
