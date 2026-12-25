package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ba1 {
    public static final ba1 U;
    public static final ba1 V;
    public static final ba1 W;
    public static final ba1 X;
    public static final ba1 Y;
    public static final /* synthetic */ ba1[] Z;

    static {
        ba1 ba1Var = new ba1("NOT_CHARGING", 0);
        U = ba1Var;
        ba1 ba1Var2 = new ba1("AC_CHARGING", 1);
        V = ba1Var2;
        ba1 ba1Var3 = new ba1("USB_CHARGING", 2);
        W = ba1Var3;
        ba1 ba1Var4 = new ba1("WIRELESS_CHARGING", 3);
        X = ba1Var4;
        ba1 ba1Var5 = new ba1("FULL", 4);
        Y = ba1Var5;
        Z = new ba1[]{ba1Var, ba1Var2, ba1Var3, ba1Var4, ba1Var5};
    }

    public static ba1 valueOf(String str) {
        return (ba1) Enum.valueOf(ba1.class, str);
    }

    public static ba1[] values() {
        return (ba1[]) Z.clone();
    }
}
