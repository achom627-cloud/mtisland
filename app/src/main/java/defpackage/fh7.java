package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fh7 {
    public static final fh7 U;
    public static final fh7 V;
    public static final /* synthetic */ fh7[] W;

    static {
        fh7 fh7Var = new fh7("LEFT", 0);
        U = fh7Var;
        fh7 fh7Var2 = new fh7("RIGHT", 1);
        V = fh7Var2;
        W = new fh7[]{fh7Var, fh7Var2};
    }

    public static fh7 valueOf(String str) {
        return (fh7) Enum.valueOf(fh7.class, str);
    }

    public static fh7[] values() {
        return (fh7[]) W.clone();
    }
}
