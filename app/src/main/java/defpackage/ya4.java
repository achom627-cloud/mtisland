package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ya4 {
    public static final ya4 U;
    public static final ya4 V;
    public static final /* synthetic */ ya4[] W;

    /* JADX INFO: Fake field, exist only in values array */
    ya4 EF0;

    static {
        ya4 ya4Var = new ya4("SYNCHRONIZED", 0);
        ya4 ya4Var2 = new ya4("PUBLICATION", 1);
        U = ya4Var2;
        ya4 ya4Var3 = new ya4("NONE", 2);
        V = ya4Var3;
        W = new ya4[]{ya4Var, ya4Var2, ya4Var3};
    }

    public static ya4 valueOf(String str) {
        return (ya4) Enum.valueOf(ya4.class, str);
    }

    public static ya4[] values() {
        return (ya4[]) W.clone();
    }
}
