package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pm6 {
    public static final pm6 U;
    public static final pm6 V;
    public static final pm6 W;
    public static final /* synthetic */ pm6[] X;

    static {
        pm6 pm6Var = new pm6("PENDING", 0);
        U = pm6Var;
        pm6 pm6Var2 = new pm6("CREATING", 1);
        V = pm6Var2;
        pm6 pm6Var3 = new pm6("CREATED", 2);
        W = pm6Var3;
        X = new pm6[]{pm6Var, pm6Var2, pm6Var3};
    }

    public static pm6 valueOf(String str) {
        return (pm6) Enum.valueOf(pm6.class, str);
    }

    public static pm6[] values() {
        return (pm6[]) X.clone();
    }
}
