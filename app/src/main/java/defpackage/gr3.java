package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gr3 {
    public static final gr3 U;
    public static final gr3 V;
    public static final gr3 W;
    public static final /* synthetic */ gr3[] X;
    public static final /* synthetic */ ft2 Y;

    static {
        gr3 gr3Var = new gr3("FILLED", 0);
        U = gr3Var;
        gr3 gr3Var2 = new gr3("TONAL", 1);
        V = gr3Var2;
        gr3 gr3Var3 = new gr3("PLAIN", 2);
        W = gr3Var3;
        gr3[] gr3VarArr = {gr3Var, gr3Var2, gr3Var3};
        X = gr3VarArr;
        Y = new ft2(gr3VarArr);
    }

    public static gr3 valueOf(String str) {
        return (gr3) Enum.valueOf(gr3.class, str);
    }

    public static gr3[] values() {
        return (gr3[]) X.clone();
    }
}
