package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hk6 {
    public static final hk6 U;
    public static final hk6 V;
    public static final hk6 W;
    public static final /* synthetic */ hk6[] X;

    static {
        hk6 hk6Var = new hk6("Left", 0);
        U = hk6Var;
        hk6 hk6Var2 = new hk6("Middle", 1);
        V = hk6Var2;
        hk6 hk6Var3 = new hk6("Right", 2);
        W = hk6Var3;
        X = new hk6[]{hk6Var, hk6Var2, hk6Var3};
    }

    public static hk6 valueOf(String str) {
        return (hk6) Enum.valueOf(hk6.class, str);
    }

    public static hk6[] values() {
        return (hk6[]) X.clone();
    }
}
