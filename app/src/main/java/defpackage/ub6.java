package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ub6 {
    public static final ub6 U;
    public static final ub6 V;
    public static final ub6 W;
    public static final /* synthetic */ ub6[] X;

    static {
        ub6 ub6Var = new ub6("NETWORK_UNMETERED", 0);
        U = ub6Var;
        ub6 ub6Var2 = new ub6("DEVICE_IDLE", 1);
        V = ub6Var2;
        ub6 ub6Var3 = new ub6("DEVICE_CHARGING", 2);
        W = ub6Var3;
        X = new ub6[]{ub6Var, ub6Var2, ub6Var3};
    }

    public static ub6 valueOf(String str) {
        return (ub6) Enum.valueOf(ub6.class, str);
    }

    public static ub6[] values() {
        return (ub6[]) X.clone();
    }
}
