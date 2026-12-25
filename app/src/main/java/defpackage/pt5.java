package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pt5 {
    public static final pt5 U;
    public static final pt5 V;
    public static final pt5 W;
    public static final /* synthetic */ pt5[] X;

    static {
        pt5 pt5Var = new pt5("NORMAL", 0);
        U = pt5Var;
        pt5 pt5Var2 = new pt5("BEAM", 1);
        V = pt5Var2;
        pt5 pt5Var3 = new pt5("VERTICAL", 2);
        W = pt5Var3;
        X = new pt5[]{pt5Var, pt5Var2, pt5Var3};
    }

    public static pt5 valueOf(String str) {
        return (pt5) Enum.valueOf(pt5.class, str);
    }

    public static pt5[] values() {
        return (pt5[]) X.clone();
    }
}
