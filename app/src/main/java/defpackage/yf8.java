package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yf8 {
    public static final yf8 U;
    public static final yf8 V;
    public static final yf8 W;
    public static final yf8 X;
    public static final yf8 Y;
    public static final yf8 Z;
    public static final /* synthetic */ yf8[] a0;

    static {
        yf8 yf8Var = new yf8("UNINITIALIZED", 0);
        U = yf8Var;
        yf8 yf8Var2 = new yf8("INITIALIZED", 1);
        V = yf8Var2;
        yf8 yf8Var3 = new yf8("PREFIX_DELIVERED", 2);
        W = yf8Var3;
        yf8 yf8Var4 = new yf8("ALL_MESSAGES_DELIVERED", 3);
        X = yf8Var4;
        yf8 yf8Var5 = new yf8("SUFFIX_DELIVERED", 4);
        Y = yf8Var5;
        yf8 yf8Var6 = new yf8("CLOSED", 5);
        Z = yf8Var6;
        a0 = new yf8[]{yf8Var, yf8Var2, yf8Var3, yf8Var4, yf8Var5, yf8Var6};
    }

    public static yf8[] values() {
        return (yf8[]) a0.clone();
    }
}
