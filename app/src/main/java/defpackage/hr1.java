package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hr1 {
    public static final hr1 U;
    public static final hr1 V;
    public static final hr1 W;
    public static final /* synthetic */ hr1[] X;

    static {
        hr1 hr1Var = new hr1("COROUTINE_SUSPENDED", 0);
        U = hr1Var;
        hr1 hr1Var2 = new hr1("UNDECIDED", 1);
        V = hr1Var2;
        hr1 hr1Var3 = new hr1("RESUMED", 2);
        W = hr1Var3;
        X = new hr1[]{hr1Var, hr1Var2, hr1Var3};
    }

    public static hr1 valueOf(String str) {
        return (hr1) Enum.valueOf(hr1.class, str);
    }

    public static hr1[] values() {
        return (hr1[]) X.clone();
    }
}
