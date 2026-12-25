package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yj0 {
    public static final yj0 U;
    public static final yj0 V;
    public static final yj0 W;
    public static final /* synthetic */ yj0[] X;

    static {
        yj0 yj0Var = new yj0("TOP", 0);
        U = yj0Var;
        yj0 yj0Var2 = new yj0("LEFT", 1);
        V = yj0Var2;
        yj0 yj0Var3 = new yj0("RIGHT", 2);
        W = yj0Var3;
        X = new yj0[]{yj0Var, yj0Var2, yj0Var3};
    }

    public static yj0 valueOf(String str) {
        return (yj0) Enum.valueOf(yj0.class, str);
    }

    public static yj0[] values() {
        return (yj0[]) X.clone();
    }
}
