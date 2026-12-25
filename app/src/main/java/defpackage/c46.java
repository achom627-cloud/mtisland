package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c46 {
    public static final c46 U;
    public static final c46 V;
    public static final /* synthetic */ c46[] W;

    static {
        c46 c46Var = new c46("Restart", 0);
        U = c46Var;
        c46 c46Var2 = new c46("Reverse", 1);
        V = c46Var2;
        W = new c46[]{c46Var, c46Var2};
    }

    public static c46 valueOf(String str) {
        return (c46) Enum.valueOf(c46.class, str);
    }

    public static c46[] values() {
        return (c46[]) W.clone();
    }
}
