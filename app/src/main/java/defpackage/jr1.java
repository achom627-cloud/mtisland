package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jr1 {
    public static final jr1 U;
    public static final jr1 V;
    public static final jr1 W;
    public static final jr1 X;
    public static final /* synthetic */ jr1[] Y;

    static {
        jr1 jr1Var = new jr1("DEFAULT", 0);
        U = jr1Var;
        jr1 jr1Var2 = new jr1("LAZY", 1);
        V = jr1Var2;
        jr1 jr1Var3 = new jr1("ATOMIC", 2);
        W = jr1Var3;
        jr1 jr1Var4 = new jr1("UNDISPATCHED", 3);
        X = jr1Var4;
        Y = new jr1[]{jr1Var, jr1Var2, jr1Var3, jr1Var4};
    }

    public static jr1 valueOf(String str) {
        return (jr1) Enum.valueOf(jr1.class, str);
    }

    public static jr1[] values() {
        return (jr1[]) Y.clone();
    }
}
