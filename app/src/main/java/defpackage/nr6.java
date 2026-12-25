package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nr6 {
    public static final nr6 U;
    public static final nr6 V;
    public static final nr6 W;
    public static final /* synthetic */ nr6[] X;

    static {
        nr6 nr6Var = new nr6("APPLICATION", 0);
        U = nr6Var;
        nr6 nr6Var2 = new nr6("CONTACT", 1);
        V = nr6Var2;
        nr6 nr6Var3 = new nr6("APPLICATION_INTENT", 2);
        W = nr6Var3;
        X = new nr6[]{nr6Var, nr6Var2, nr6Var3};
    }

    public static nr6 valueOf(String str) {
        return (nr6) Enum.valueOf(nr6.class, str);
    }

    public static nr6[] values() {
        return (nr6[]) X.clone();
    }
}
