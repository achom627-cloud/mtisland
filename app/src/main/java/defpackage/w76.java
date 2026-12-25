package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w76 {
    public static final w76 U;
    public static final w76 V;
    public static final w76 W;
    public static final w76 X;
    public static final w76 Y;
    public static final /* synthetic */ w76[] Z;

    static {
        w76 w76Var = new w76("GRADIENT", 0);
        U = w76Var;
        w76 w76Var2 = new w76("SPRINKLES", 1);
        V = w76Var2;
        w76 w76Var3 = new w76("RING", 2);
        W = w76Var3;
        w76 w76Var4 = new w76("PRISM", 3);
        X = w76Var4;
        w76 w76Var5 = new w76("DISTORTION", 4);
        Y = w76Var5;
        Z = new w76[]{w76Var, w76Var2, w76Var3, w76Var4, w76Var5};
    }

    public static w76 valueOf(String str) {
        return (w76) Enum.valueOf(w76.class, str);
    }

    public static w76[] values() {
        return (w76[]) Z.clone();
    }
}
