package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t82 {
    public static final t82 U;
    public static final t82 V;
    public static final /* synthetic */ t82[] W;

    static {
        t82 t82Var = new t82("WHITESPACE_SEPARATED", 0);
        U = t82Var;
        t82 t82Var2 = new t82("ARRAY_WRAPPED", 1);
        V = t82Var2;
        W = new t82[]{t82Var, t82Var2, new t82("AUTO_DETECT", 2)};
    }

    public static t82 valueOf(String str) {
        return (t82) Enum.valueOf(t82.class, str);
    }

    public static t82[] values() {
        return (t82[]) W.clone();
    }
}
