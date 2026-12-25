package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y47 {
    public static final y47 U;
    public static final y47 V;
    public static final y47 W;
    public static final y47 X;
    public static final y47 Y;
    public static final /* synthetic */ y47[] Z;

    static {
        y47 y47Var = new y47("PRIV", 0);
        U = y47Var;
        y47 y47Var2 = new y47("YUV", 1);
        V = y47Var2;
        y47 y47Var3 = new y47("JPEG", 2);
        W = y47Var3;
        y47 y47Var4 = new y47("JPEG_R", 3);
        X = y47Var4;
        y47 y47Var5 = new y47("RAW", 4);
        Y = y47Var5;
        Z = new y47[]{y47Var, y47Var2, y47Var3, y47Var4, y47Var5};
    }

    public static y47 valueOf(String str) {
        return (y47) Enum.valueOf(y47.class, str);
    }

    public static y47[] values() {
        return (y47[]) Z.clone();
    }
}
