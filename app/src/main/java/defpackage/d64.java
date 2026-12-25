package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d64 {
    public static final d64 U;
    public static final d64 V;
    public static final /* synthetic */ d64[] W;

    static {
        d64 d64Var = new d64("Ltr", 0);
        U = d64Var;
        d64 d64Var2 = new d64("Rtl", 1);
        V = d64Var2;
        W = new d64[]{d64Var, d64Var2};
    }

    public static d64 valueOf(String str) {
        return (d64) Enum.valueOf(d64.class, str);
    }

    public static d64[] values() {
        return (d64[]) W.clone();
    }
}
