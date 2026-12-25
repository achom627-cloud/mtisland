package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hs1 {
    public static final hs1 U;
    public static final hs1 V;
    public static final /* synthetic */ hs1[] W;

    /* JADX INFO: Fake field, exist only in values array */
    hs1 EF0;

    static {
        hs1 hs1Var = new hs1("NONE", 0);
        hs1 hs1Var2 = new hs1("TOP", 1);
        U = hs1Var2;
        hs1 hs1Var3 = new hs1("BOTTOM", 2);
        hs1 hs1Var4 = new hs1("BOTH", 3);
        V = hs1Var4;
        W = new hs1[]{hs1Var, hs1Var2, hs1Var3, hs1Var4};
    }

    public static hs1 valueOf(String str) {
        return (hs1) Enum.valueOf(hs1.class, str);
    }

    public static hs1[] values() {
        return (hs1[]) W.clone();
    }
}
