package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c45 {
    public static final c45 U;
    public static final c45 V;
    public static final /* synthetic */ c45[] W;

    static {
        c45 c45Var = new c45("Min", 0);
        U = c45Var;
        c45 c45Var2 = new c45("Max", 1);
        V = c45Var2;
        W = new c45[]{c45Var, c45Var2};
    }

    public static c45 valueOf(String str) {
        return (c45) Enum.valueOf(c45.class, str);
    }

    public static c45[] values() {
        return (c45[]) W.clone();
    }
}
