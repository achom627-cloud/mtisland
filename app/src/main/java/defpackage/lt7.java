package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lt7 {
    public static final k6a U;
    public static final lt7 V;
    public static final lt7 W;
    public static final lt7 X;
    public static final lt7 Y;
    public static final /* synthetic */ lt7[] Z;

    static {
        lt7 lt7Var = new lt7("UNSPECIFIED", 0);
        V = lt7Var;
        lt7 lt7Var2 = new lt7("OFF", 1);
        W = lt7Var2;
        lt7 lt7Var3 = new lt7("ON", 2);
        X = lt7Var3;
        lt7 lt7Var4 = new lt7("PREVIEW", 3);
        Y = lt7Var4;
        Z = new lt7[]{lt7Var, lt7Var2, lt7Var3, lt7Var4};
        U = new k6a(25);
    }

    public static lt7 valueOf(String str) {
        return (lt7) Enum.valueOf(lt7.class, str);
    }

    public static lt7[] values() {
        return (lt7[]) Z.clone();
    }
}
