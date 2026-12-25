package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ni0 {
    public static final ni0 U;
    public static final ni0 V;
    public static final ni0 W;
    public static final ni0 X;
    public static final ni0 Y;
    public static final ni0 Z;
    public static final ni0 a0;
    public static final /* synthetic */ ni0[] b0;

    static {
        ni0 ni0Var = new ni0("RELEASED", 0);
        U = ni0Var;
        ni0 ni0Var2 = new ni0("RELEASING", 1);
        V = ni0Var2;
        ni0 ni0Var3 = new ni0("CLOSED", 2);
        W = ni0Var3;
        ni0 ni0Var4 = new ni0("PENDING_OPEN", 3);
        X = ni0Var4;
        ni0 ni0Var5 = new ni0("CLOSING", 4);
        Y = ni0Var5;
        ni0 ni0Var6 = new ni0("OPENING", 5);
        Z = ni0Var6;
        ni0 ni0Var7 = new ni0("OPEN", 6);
        a0 = ni0Var7;
        b0 = new ni0[]{ni0Var, ni0Var2, ni0Var3, ni0Var4, ni0Var5, ni0Var6, ni0Var7, new ni0("CONFIGURED", 7)};
    }

    public static ni0 valueOf(String str) {
        return (ni0) Enum.valueOf(ni0.class, str);
    }

    public static ni0[] values() {
        return (ni0[]) b0.clone();
    }
}
