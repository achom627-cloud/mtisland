package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k07 {
    public static final k07 U;
    public static final k07 V;
    public static final k07 W;
    public static final /* synthetic */ k07[] X;

    /* JADX INFO: Fake field, exist only in values array */
    k07 EF0;

    static {
        k07 k07Var = new k07("Unknown", 0);
        k07 k07Var2 = new k07("Fixed", 1);
        U = k07Var2;
        k07 k07Var3 = new k07("NotApplicable", 2);
        V = k07Var3;
        k07 k07Var4 = new k07("NotFixed", 3);
        W = k07Var4;
        X = new k07[]{k07Var, k07Var2, k07Var3, k07Var4};
    }

    public static k07 valueOf(String str) {
        return (k07) Enum.valueOf(k07.class, str);
    }

    public static k07[] values() {
        return (k07[]) X.clone();
    }
}
