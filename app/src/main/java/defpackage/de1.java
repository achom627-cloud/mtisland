package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class de1 {
    public static final de1 U;
    public static final de1 V;
    public static final de1 W;
    public static final de1 X;
    public static final de1 Y;
    public static final de1 Z;
    public static final /* synthetic */ de1[] a0;

    static {
        de1 de1Var = new de1("APP_CLOSED", 0);
        U = de1Var;
        de1 de1Var2 = new de1("APP_DISCONNECTED", 1);
        V = de1Var2;
        de1 de1Var3 = new de1("CAMERA2_CLOSED", 2);
        W = de1Var3;
        de1 de1Var4 = new de1("CAMERA2_DISCONNECTED", 3);
        X = de1Var4;
        de1 de1Var5 = new de1("CAMERA2_ERROR", 4);
        Y = de1Var5;
        de1 de1Var6 = new de1("CAMERA2_EXCEPTION", 5);
        Z = de1Var6;
        a0 = new de1[]{de1Var, de1Var2, de1Var3, de1Var4, de1Var5, de1Var6};
    }

    public static de1 valueOf(String str) {
        return (de1) Enum.valueOf(de1.class, str);
    }

    public static de1[] values() {
        return (de1[]) a0.clone();
    }
}
