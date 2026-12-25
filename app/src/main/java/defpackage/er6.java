package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class er6 {
    public static final er6 U;
    public static final er6 V;
    public static final er6 W;
    public static final er6 X;
    public static final /* synthetic */ er6[] Y;

    static {
        er6 er6Var = new er6("NOT_INSTALLED", 0);
        U = er6Var;
        er6 er6Var2 = new er6("NOT_RUNNING", 1);
        V = er6Var2;
        er6 er6Var3 = new er6("NO_PERMISSION", 2);
        W = er6Var3;
        er6 er6Var4 = new er6("GRANTED", 3);
        X = er6Var4;
        Y = new er6[]{er6Var, er6Var2, er6Var3, er6Var4};
    }

    public static er6 valueOf(String str) {
        return (er6) Enum.valueOf(er6.class, str);
    }

    public static er6[] values() {
        return (er6[]) Y.clone();
    }
}
