package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s64 {
    public static final s64 U;
    public static final s64 V;
    public static final s64 W;
    public static final /* synthetic */ s64[] X;

    static {
        s64 s64Var = new s64("InMeasureBlock", 0);
        U = s64Var;
        s64 s64Var2 = new s64("InLayoutBlock", 1);
        V = s64Var2;
        s64 s64Var3 = new s64("NotUsed", 2);
        W = s64Var3;
        X = new s64[]{s64Var, s64Var2, s64Var3};
    }

    public static s64 valueOf(String str) {
        return (s64) Enum.valueOf(s64.class, str);
    }

    public static s64[] values() {
        return (s64[]) X.clone();
    }
}
