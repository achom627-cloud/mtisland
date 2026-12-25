package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class um5 {
    public static final um5 U;
    public static final um5 V;
    public static final um5 W;
    public static final /* synthetic */ um5[] X;

    static {
        um5 um5Var = new um5("NONE", 0);
        U = um5Var;
        um5 um5Var2 = new um5("SMALL_ICON", 1);
        V = um5Var2;
        um5 um5Var3 = new um5("APP_NAME", 2);
        W = um5Var3;
        X = new um5[]{um5Var, um5Var2, um5Var3};
    }

    public static um5 valueOf(String str) {
        return (um5) Enum.valueOf(um5.class, str);
    }

    public static um5[] values() {
        return (um5[]) X.clone();
    }
}
