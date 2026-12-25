package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xo5 {
    public static final xo5 U;
    public static final xo5 V;
    public static final /* synthetic */ xo5[] W;
    public static final /* synthetic */ ft2 X;

    static {
        xo5 xo5Var = new xo5("COMPACT", 0);
        U = xo5Var;
        xo5 xo5Var2 = new xo5("FULL", 1);
        V = xo5Var2;
        xo5[] xo5VarArr = {xo5Var, xo5Var2};
        W = xo5VarArr;
        X = new ft2(xo5VarArr);
    }

    public static xo5 valueOf(String str) {
        return (xo5) Enum.valueOf(xo5.class, str);
    }

    public static xo5[] values() {
        return (xo5[]) W.clone();
    }
}
