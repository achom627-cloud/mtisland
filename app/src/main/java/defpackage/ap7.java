package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ap7 {
    public static final ap7 U;
    public static final ap7 V;
    public static final ap7 W;
    public static final /* synthetic */ ap7[] X;
    public static final /* synthetic */ ft2 Y;

    static {
        ap7 ap7Var = new ap7("SESSION_CONFIG", 0);
        U = ap7Var;
        ap7 ap7Var2 = new ap7("DEFAULT", 1);
        V = ap7Var2;
        ap7 ap7Var3 = new ap7("CAMERA2_CAMERA_CONTROL", 2);
        W = ap7Var3;
        ap7[] ap7VarArr = {ap7Var, ap7Var2, ap7Var3};
        X = ap7VarArr;
        Y = new ft2(ap7VarArr);
    }

    public static ap7 valueOf(String str) {
        return (ap7) Enum.valueOf(ap7.class, str);
    }

    public static ap7[] values() {
        return (ap7[]) X.clone();
    }
}
