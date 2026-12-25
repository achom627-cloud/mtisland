package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jr3 {
    public static final jr3 U;
    public static final jr3 V;
    public static final /* synthetic */ jr3[] W;

    static {
        jr3 jr3Var = new jr3("ICON", 0);
        U = jr3Var;
        jr3 jr3Var2 = new jr3("THEMED_ICON", 1);
        V = jr3Var2;
        W = new jr3[]{jr3Var, jr3Var2};
    }

    public static jr3 valueOf(String str) {
        return (jr3) Enum.valueOf(jr3.class, str);
    }

    public static jr3[] values() {
        return (jr3[]) W.clone();
    }
}
