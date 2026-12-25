package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gz3 {
    public static final gz3 U;
    public static final gz3 V;
    public static final /* synthetic */ gz3[] W;

    static {
        gz3 gz3Var = new gz3("Min", 0);
        U = gz3Var;
        gz3 gz3Var2 = new gz3("Max", 1);
        V = gz3Var2;
        W = new gz3[]{gz3Var, gz3Var2};
    }

    public static gz3 valueOf(String str) {
        return (gz3) Enum.valueOf(gz3.class, str);
    }

    public static gz3[] values() {
        return (gz3[]) W.clone();
    }
}
