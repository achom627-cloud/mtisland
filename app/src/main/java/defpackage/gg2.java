package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gg2 {
    public static final gg2 U;
    public static final /* synthetic */ gg2[] V;

    /* JADX INFO: Fake field, exist only in values array */
    gg2 EF0;

    static {
        gg2 gg2Var = new gg2("Circle", 0);
        gg2 gg2Var2 = new gg2("Square", 1);
        U = gg2Var2;
        V = new gg2[]{gg2Var, gg2Var2};
    }

    public static gg2 valueOf(String str) {
        return (gg2) Enum.valueOf(gg2.class, str);
    }

    public static gg2[] values() {
        return (gg2[]) V.clone();
    }
}
