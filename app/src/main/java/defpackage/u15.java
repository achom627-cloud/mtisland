package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u15 {
    public static final u15 U;
    public static final u15 V;
    public static final u15 W;
    public static final /* synthetic */ u15[] X;

    static {
        u15 u15Var = new u15("LEFT_TOP", 0);
        U = u15Var;
        u15 u15Var2 = new u15("RIGHT_TOP", 1);
        V = u15Var2;
        u15 u15Var3 = new u15("NONE", 2);
        W = u15Var3;
        X = new u15[]{u15Var, u15Var2, u15Var3};
    }

    public static u15 valueOf(String str) {
        return (u15) Enum.valueOf(u15.class, str);
    }

    public static u15[] values() {
        return (u15[]) X.clone();
    }
}
