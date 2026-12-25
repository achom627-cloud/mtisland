package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jq3 {
    public static final jq3 U;
    public static final jq3 V;
    public static final jq3 W;
    public static final jq3 X;
    public static final /* synthetic */ jq3[] Y;

    static {
        jq3 jq3Var = new jq3("DEFAULT", 0);
        U = jq3Var;
        jq3 jq3Var2 = new jq3("STATIC", 1);
        V = jq3Var2;
        jq3 jq3Var3 = new jq3("ANIMATED", 2);
        W = jq3Var3;
        jq3 jq3Var4 = new jq3("CROSSED", 3);
        X = jq3Var4;
        Y = new jq3[]{jq3Var, jq3Var2, jq3Var3, jq3Var4};
    }

    public static jq3 valueOf(String str) {
        return (jq3) Enum.valueOf(jq3.class, str);
    }

    public static jq3[] values() {
        return (jq3[]) Y.clone();
    }
}
