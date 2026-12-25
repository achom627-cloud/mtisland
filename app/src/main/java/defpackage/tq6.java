package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tq6 {
    public static final tq6 U;
    public static final tq6 V;
    public static final tq6 W;
    public static final /* synthetic */ tq6[] X;

    static {
        tq6 tq6Var = new tq6("Hidden", 0);
        U = tq6Var;
        tq6 tq6Var2 = new tq6("Expanded", 1);
        V = tq6Var2;
        tq6 tq6Var3 = new tq6("PartiallyExpanded", 2);
        W = tq6Var3;
        X = new tq6[]{tq6Var, tq6Var2, tq6Var3};
    }

    public static tq6 valueOf(String str) {
        return (tq6) Enum.valueOf(tq6.class, str);
    }

    public static tq6[] values() {
        return (tq6[]) X.clone();
    }
}
