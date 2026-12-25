package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k33 {
    public static final k33 U;
    public static final /* synthetic */ k33[] V;

    /* JADX INFO: Fake field, exist only in values array */
    k33 EF0;

    static {
        k33 k33Var = new k33("Visible", 0);
        k33 k33Var2 = new k33("Clip", 1);
        U = k33Var2;
        V = new k33[]{k33Var, k33Var2, new k33("ExpandIndicator", 2), new k33("ExpandOrCollapseIndicator", 3)};
    }

    public static k33 valueOf(String str) {
        return (k33) Enum.valueOf(k33.class, str);
    }

    public static k33[] values() {
        return (k33[]) V.clone();
    }
}
