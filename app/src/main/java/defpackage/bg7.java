package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bg7 {
    public static final bg7 U;
    public static final bg7 V;
    public static final bg7 W;
    public static final /* synthetic */ bg7[] X;

    static {
        bg7 bg7Var = new bg7("On", 0);
        U = bg7Var;
        bg7 bg7Var2 = new bg7("Off", 1);
        V = bg7Var2;
        bg7 bg7Var3 = new bg7("Indeterminate", 2);
        W = bg7Var3;
        X = new bg7[]{bg7Var, bg7Var2, bg7Var3};
    }

    public static bg7 valueOf(String str) {
        return (bg7) Enum.valueOf(bg7.class, str);
    }

    public static bg7[] values() {
        return (bg7[]) X.clone();
    }
}
