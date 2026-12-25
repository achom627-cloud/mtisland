package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ec1 {
    public static final ec1 U;
    public static final /* synthetic */ ec1[] V;

    /* JADX INFO: Fake field, exist only in values array */
    ec1 EF0;

    static {
        ec1 ec1Var = new ec1("UNKNOWN", 0);
        ec1 ec1Var2 = new ec1("ANDROID_FIREBASE", 1);
        U = ec1Var2;
        V = new ec1[]{ec1Var, ec1Var2};
    }

    public static ec1 valueOf(String str) {
        return (ec1) Enum.valueOf(ec1.class, str);
    }

    public static ec1[] values() {
        return (ec1[]) V.clone();
    }
}
