package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mf6 {
    public static final mf6 U;
    public static final mf6 V;
    public static final /* synthetic */ mf6[] W;

    static {
        mf6 mf6Var = new mf6("BACKWARD", 0);
        U = mf6Var;
        mf6 mf6Var2 = new mf6("FORWARD", 1);
        V = mf6Var2;
        W = new mf6[]{mf6Var, mf6Var2};
    }

    public static mf6 valueOf(String str) {
        return (mf6) Enum.valueOf(mf6.class, str);
    }

    public static mf6[] values() {
        return (mf6[]) W.clone();
    }
}
