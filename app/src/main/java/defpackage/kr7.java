package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kr7 {
    public static final kr7 U;
    public static final kr7 V;
    public static final kr7 W;
    public static final kr7 X;
    public static final kr7 Y;
    public static final /* synthetic */ kr7[] Z;

    static {
        kr7 kr7Var = new kr7("INT", 0);
        U = kr7Var;
        kr7 kr7Var2 = new kr7("LONG", 1);
        V = kr7Var2;
        kr7 kr7Var3 = new kr7("DOUBLE", 2);
        W = kr7Var3;
        kr7 kr7Var4 = new kr7("BOOLEAN", 3);
        X = kr7Var4;
        kr7 kr7Var5 = new kr7("STRING", 4);
        Y = kr7Var5;
        Z = new kr7[]{kr7Var, kr7Var2, kr7Var3, kr7Var4, kr7Var5};
    }

    public static kr7 valueOf(String str) {
        return (kr7) Enum.valueOf(kr7.class, str);
    }

    public static kr7[] values() {
        return (kr7[]) Z.clone();
    }
}
