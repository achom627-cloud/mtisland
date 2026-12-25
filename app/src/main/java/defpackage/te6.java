package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class te6 {
    public static final te6 U;
    public static final /* synthetic */ te6[] V;

    static {
        te6 te6Var = new te6("SWAP", 0);
        U = te6Var;
        V = new te6[]{te6Var, new te6("INSERT", 1)};
    }

    public static te6 valueOf(String str) {
        return (te6) Enum.valueOf(te6.class, str);
    }

    public static te6[] values() {
        return (te6[]) V.clone();
    }
}
