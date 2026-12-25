package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s47 {
    public static final s47 U;
    public static final s47 V;
    public static final s47 W;
    public static final /* synthetic */ s47[] X;

    static {
        s47 s47Var = new s47("WITHOUT_FEATURE_COMBO", 0);
        U = s47Var;
        s47 s47Var2 = new s47("WITH_FEATURE_COMBO", 1);
        V = s47Var2;
        s47 s47Var3 = new s47("WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT", 2);
        W = s47Var3;
        X = new s47[]{s47Var, s47Var2, s47Var3};
    }

    public static s47 valueOf(String str) {
        return (s47) Enum.valueOf(s47.class, str);
    }

    public static s47[] values() {
        return (s47[]) X.clone();
    }
}
