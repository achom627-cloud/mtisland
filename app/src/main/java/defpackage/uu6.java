package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uu6 {
    public static final uu6 U;
    public static final uu6 V;
    public static final /* synthetic */ uu6[] W;
    public static final /* synthetic */ ft2 X;

    static {
        uu6 uu6Var = new uu6("HORIZONTAL", 0);
        U = uu6Var;
        uu6 uu6Var2 = new uu6("VERTICAL", 1);
        V = uu6Var2;
        uu6[] uu6VarArr = {uu6Var, uu6Var2};
        W = uu6VarArr;
        X = new ft2(uu6VarArr);
    }

    public static uu6 valueOf(String str) {
        return (uu6) Enum.valueOf(uu6.class, str);
    }

    public static uu6[] values() {
        return (uu6[]) W.clone();
    }
}
