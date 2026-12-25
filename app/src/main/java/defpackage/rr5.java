package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rr5 {
    public static final rr5 U;
    public static final rr5 V;
    public static final /* synthetic */ rr5[] W;

    static {
        rr5 rr5Var = new rr5("EXACT", 0);
        U = rr5Var;
        rr5 rr5Var2 = new rr5("INEXACT", 1);
        V = rr5Var2;
        W = new rr5[]{rr5Var, rr5Var2};
    }

    public static rr5 valueOf(String str) {
        return (rr5) Enum.valueOf(rr5.class, str);
    }

    public static rr5[] values() {
        return (rr5[]) W.clone();
    }
}
