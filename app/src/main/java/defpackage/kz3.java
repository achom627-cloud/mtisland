package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kz3 {
    public static final kz3 U;
    public static final kz3 V;
    public static final /* synthetic */ kz3[] W;

    static {
        kz3 kz3Var = new kz3("Width", 0);
        U = kz3Var;
        kz3 kz3Var2 = new kz3("Height", 1);
        V = kz3Var2;
        W = new kz3[]{kz3Var, kz3Var2};
    }

    public static kz3 valueOf(String str) {
        return (kz3) Enum.valueOf(kz3.class, str);
    }

    public static kz3[] values() {
        return (kz3[]) W.clone();
    }
}
