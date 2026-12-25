package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d45 {
    public static final d45 U;
    public static final d45 V;
    public static final /* synthetic */ d45[] W;

    static {
        d45 d45Var = new d45("Width", 0);
        U = d45Var;
        d45 d45Var2 = new d45("Height", 1);
        V = d45Var2;
        W = new d45[]{d45Var, d45Var2};
    }

    public static d45 valueOf(String str) {
        return (d45) Enum.valueOf(d45.class, str);
    }

    public static d45[] values() {
        return (d45[]) W.clone();
    }
}
