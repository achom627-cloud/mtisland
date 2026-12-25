package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fj0 {
    public static final fj0 U;
    public static final fj0 V;
    public static final fj0 W;
    public static final /* synthetic */ fj0[] X;

    static {
        fj0 fj0Var = new fj0("CAMERA", 0);
        U = fj0Var;
        fj0 fj0Var2 = new fj0("SCOPE", 1);
        V = fj0Var2;
        fj0 fj0Var3 = new fj0("THREAD", 2);
        W = fj0Var3;
        X = new fj0[]{fj0Var, fj0Var2, fj0Var3};
    }

    public static fj0 valueOf(String str) {
        return (fj0) Enum.valueOf(fj0.class, str);
    }

    public static fj0[] values() {
        return (fj0[]) X.clone();
    }
}
