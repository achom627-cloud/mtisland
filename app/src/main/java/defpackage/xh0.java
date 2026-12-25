package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xh0 {
    public static final xh0 U;
    public static final /* synthetic */ xh0[] V;

    static {
        xh0 xh0Var = new xh0("AT_LEAST", 0);
        U = xh0Var;
        V = new xh0[]{xh0Var, new xh0("EXACT", 1)};
    }

    public static xh0 valueOf(String str) {
        return (xh0) Enum.valueOf(xh0.class, str);
    }

    public static xh0[] values() {
        return (xh0[]) V.clone();
    }
}
