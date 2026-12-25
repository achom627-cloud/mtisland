package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class er1 {
    public static final er1 U;
    public static final er1 V;
    public static final er1 W;
    public static final er1 X;
    public static final er1 Y;
    public static final /* synthetic */ er1[] Z;

    static {
        er1 er1Var = new er1("CPU_ACQUIRED", 0);
        U = er1Var;
        er1 er1Var2 = new er1("BLOCKING", 1);
        V = er1Var2;
        er1 er1Var3 = new er1("PARKING", 2);
        W = er1Var3;
        er1 er1Var4 = new er1("DORMANT", 3);
        X = er1Var4;
        er1 er1Var5 = new er1("TERMINATED", 4);
        Y = er1Var5;
        Z = new er1[]{er1Var, er1Var2, er1Var3, er1Var4, er1Var5};
    }

    public static er1 valueOf(String str) {
        return (er1) Enum.valueOf(er1.class, str);
    }

    public static er1[] values() {
        return (er1[]) Z.clone();
    }
}
