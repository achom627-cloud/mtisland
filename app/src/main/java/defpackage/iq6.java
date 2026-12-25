package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iq6 {
    public static final iq6 U;
    public static final iq6 V;
    public static final iq6 W;
    public static final /* synthetic */ iq6[] X;

    static {
        iq6 iq6Var = new iq6("START", 0);
        U = iq6Var;
        iq6 iq6Var2 = new iq6("STOP", 1);
        V = iq6Var2;
        iq6 iq6Var3 = new iq6("STOP_AND_RESET_REPLAY_CACHE", 2);
        W = iq6Var3;
        X = new iq6[]{iq6Var, iq6Var2, iq6Var3};
    }

    public static iq6 valueOf(String str) {
        return (iq6) Enum.valueOf(iq6.class, str);
    }

    public static iq6[] values() {
        return (iq6[]) X.clone();
    }
}
