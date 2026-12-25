package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ps7 {
    public static final ps7 U;
    public static final ps7 V;
    public static final /* synthetic */ ps7[] W;

    static {
        ps7 ps7Var = new ps7("Lsq2", 0);
        U = ps7Var;
        ps7 ps7Var2 = new ps7("Impulse", 1);
        V = ps7Var2;
        W = new ps7[]{ps7Var, ps7Var2};
    }

    public static ps7 valueOf(String str) {
        return (ps7) Enum.valueOf(ps7.class, str);
    }

    public static ps7[] values() {
        return (ps7[]) W.clone();
    }
}
