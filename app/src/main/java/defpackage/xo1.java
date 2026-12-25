package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xo1 {
    public static final xo1 U;
    public static final /* synthetic */ xo1[] V;
    public static final /* synthetic */ ft2 W;

    static {
        xo1 xo1Var = new xo1("KEEP", 0);
        U = xo1Var;
        xo1[] xo1VarArr = {xo1Var, new xo1("ICON", 1), new xo1("TEXT", 2)};
        V = xo1VarArr;
        W = new ft2(xo1VarArr);
    }

    public static xo1 valueOf(String str) {
        return (xo1) Enum.valueOf(xo1.class, str);
    }

    public static xo1[] values() {
        return (xo1[]) V.clone();
    }
}
