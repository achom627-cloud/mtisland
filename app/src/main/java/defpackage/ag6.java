package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ag6 {
    public static final ag6 U;
    public static final ag6 V;
    public static final /* synthetic */ ag6[] W;

    static {
        ag6 ag6Var = new ag6("Inherit", 0);
        U = ag6Var;
        ag6 ag6Var2 = new ag6("SecureOn", 1);
        V = ag6Var2;
        W = new ag6[]{ag6Var, ag6Var2, new ag6("SecureOff", 2)};
    }

    public static ag6 valueOf(String str) {
        return (ag6) Enum.valueOf(ag6.class, str);
    }

    public static ag6[] values() {
        return (ag6[]) W.clone();
    }
}
