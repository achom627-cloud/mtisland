package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j11 {
    public static final j11 U;
    public static final j11 V;
    public static final j11 W;
    public static final j11 X;
    public static final j11 Y;
    public static final /* synthetic */ j11[] Z;

    static {
        j11 j11Var = new j11("PENDING", 0);
        U = j11Var;
        j11 j11Var2 = new j11("CREATING", 1);
        V = j11Var2;
        j11 j11Var3 = new j11("CREATED", 2);
        W = j11Var3;
        j11 j11Var4 = new j11("CLOSING", 3);
        X = j11Var4;
        j11 j11Var5 = new j11("CLOSED", 4);
        Y = j11Var5;
        Z = new j11[]{j11Var, j11Var2, j11Var3, j11Var4, j11Var5};
    }

    public static j11 valueOf(String str) {
        return (j11) Enum.valueOf(j11.class, str);
    }

    public static j11[] values() {
        return (j11[]) Z.clone();
    }
}
