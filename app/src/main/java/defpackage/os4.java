package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class os4 {
    public static final os4 U;
    public static final os4 V;
    public static final os4 W;
    public static final /* synthetic */ os4[] X;

    static {
        os4 os4Var = new os4("AROUND", 0);
        U = os4Var;
        os4 os4Var2 = new os4("ABOVE", 1);
        V = os4Var2;
        os4 os4Var3 = new os4("BELOW", 2);
        W = os4Var3;
        X = new os4[]{os4Var, os4Var2, os4Var3};
    }

    public static os4 valueOf(String str) {
        return (os4) Enum.valueOf(os4.class, str);
    }

    public static os4[] values() {
        return (os4[]) X.clone();
    }
}
