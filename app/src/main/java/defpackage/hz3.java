package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hz3 {
    public static final hz3 U;
    public static final hz3 V;
    public static final /* synthetic */ hz3[] W;

    static {
        hz3 hz3Var = new hz3("Min", 0);
        U = hz3Var;
        hz3 hz3Var2 = new hz3("Max", 1);
        V = hz3Var2;
        W = new hz3[]{hz3Var, hz3Var2};
    }

    public static hz3 valueOf(String str) {
        return (hz3) Enum.valueOf(hz3.class, str);
    }

    public static hz3[] values() {
        return (hz3[]) W.clone();
    }
}
