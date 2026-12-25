package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kj7 {
    public static final kj7 U;
    public static final kj7 V;
    public static final kj7 W;
    public static final kj7 X;
    public static final /* synthetic */ kj7[] Y;

    static {
        kj7 kj7Var = new kj7("SUCCESSFUL", 0);
        U = kj7Var;
        kj7 kj7Var2 = new kj7("REREGISTER", 1);
        V = kj7Var2;
        kj7 kj7Var3 = new kj7("CANCELLED", 2);
        W = kj7Var3;
        kj7 kj7Var4 = new kj7("ALREADY_SELECTED", 3);
        X = kj7Var4;
        Y = new kj7[]{kj7Var, kj7Var2, kj7Var3, kj7Var4};
    }

    public static kj7 valueOf(String str) {
        return (kj7) Enum.valueOf(kj7.class, str);
    }

    public static kj7[] values() {
        return (kj7[]) Y.clone();
    }
}
