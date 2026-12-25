package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kh2 {
    public static final kh2 U;
    public static final kh2 V;
    public static final kh2 W;
    public static final /* synthetic */ kh2[] X;

    static {
        kh2 kh2Var = new kh2("Yes", 0);
        U = kh2Var;
        kh2 kh2Var2 = new kh2("No", 1);
        V = kh2Var2;
        kh2 kh2Var3 = new kh2("NotInitialized", 2);
        W = kh2Var3;
        X = new kh2[]{kh2Var, kh2Var2, kh2Var3};
    }

    public static kh2 valueOf(String str) {
        return (kh2) Enum.valueOf(kh2.class, str);
    }

    public static kh2[] values() {
        return (kh2[]) X.clone();
    }
}
