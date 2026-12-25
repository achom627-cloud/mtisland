package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vr4 {
    public static final vr4 U;
    public static final vr4 V;
    public static final vr4 W;
    public static final /* synthetic */ vr4[] X;
    public static final /* synthetic */ ft2 Y;

    static {
        vr4 vr4Var = new vr4("CENTER", 0);
        U = vr4Var;
        vr4 vr4Var2 = new vr4("LEFT", 1);
        V = vr4Var2;
        vr4 vr4Var3 = new vr4("RIGHT", 2);
        W = vr4Var3;
        vr4[] vr4VarArr = {vr4Var, vr4Var2, vr4Var3};
        X = vr4VarArr;
        Y = new ft2(vr4VarArr);
    }

    public static vr4 valueOf(String str) {
        return (vr4) Enum.valueOf(vr4.class, str);
    }

    public static vr4[] values() {
        return (vr4[]) X.clone();
    }
}
