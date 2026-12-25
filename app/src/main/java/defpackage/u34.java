package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u34 {
    public static final u34 U;
    public static final /* synthetic */ u34[] V;

    static {
        u34 u34Var = new u34("INVARIANT", 0);
        U = u34Var;
        V = new u34[]{u34Var, new u34("IN", 1), new u34("OUT", 2)};
    }

    public static u34 valueOf(String str) {
        return (u34) Enum.valueOf(u34.class, str);
    }

    public static u34[] values() {
        return (u34[]) V.clone();
    }
}
