package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uw5 {
    public static final uw5 U;
    public static final /* synthetic */ uw5[] V;

    static {
        uw5 uw5Var = new uw5("DEFAULT", 0);
        U = uw5Var;
        V = new uw5[]{uw5Var, new uw5("SIGNED", 1), new uw5("FIXED", 2)};
    }

    public static uw5 valueOf(String str) {
        return (uw5) Enum.valueOf(uw5.class, str);
    }

    public static uw5[] values() {
        return (uw5[]) V.clone();
    }
}
