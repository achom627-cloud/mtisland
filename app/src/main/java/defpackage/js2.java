package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class js2 {
    public static final js2 U;
    public static final js2 V;
    public static final js2 W;
    public static final /* synthetic */ js2[] X;

    static {
        js2 js2Var = new js2("PreEnter", 0);
        U = js2Var;
        js2 js2Var2 = new js2("Visible", 1);
        V = js2Var2;
        js2 js2Var3 = new js2("PostExit", 2);
        W = js2Var3;
        X = new js2[]{js2Var, js2Var2, js2Var3};
    }

    public static js2 valueOf(String str) {
        return (js2) Enum.valueOf(js2.class, str);
    }

    public static js2[] values() {
        return (js2[]) X.clone();
    }
}
