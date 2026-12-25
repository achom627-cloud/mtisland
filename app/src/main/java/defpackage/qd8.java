package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qd8 {
    public static final qd8 U;
    public static final qd8 V;
    public static final qd8 W;
    public static final qd8 X;
    public static final /* synthetic */ qd8[] Y;

    static {
        qd8 qd8Var = new qd8("UNARY", 0);
        U = qd8Var;
        qd8 qd8Var2 = new qd8("CLIENT_STREAMING", 1);
        V = qd8Var2;
        qd8 qd8Var3 = new qd8("SERVER_STREAMING", 2);
        W = qd8Var3;
        qd8 qd8Var4 = new qd8("BIDI_STREAMING", 3);
        X = qd8Var4;
        Y = new qd8[]{qd8Var, qd8Var2, qd8Var3, qd8Var4, new qd8("UNKNOWN", 4)};
    }

    public static qd8[] values() {
        return (qd8[]) Y.clone();
    }
}
