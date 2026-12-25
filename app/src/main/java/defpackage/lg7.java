package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lg7 {
    public static final lg7 U;
    public static final lg7 V;
    public static final lg7 W;
    public static final /* synthetic */ lg7[] X;

    static {
        lg7 lg7Var = new lg7("Uninitialized", 0);
        U = lg7Var;
        lg7 lg7Var2 = new lg7("Detached", 1);
        V = lg7Var2;
        lg7 lg7Var3 = new lg7("Attached", 2);
        W = lg7Var3;
        X = new lg7[]{lg7Var, lg7Var2, lg7Var3};
    }

    public static lg7 valueOf(String str) {
        return (lg7) Enum.valueOf(lg7.class, str);
    }

    public static lg7[] values() {
        return (lg7[]) X.clone();
    }
}
