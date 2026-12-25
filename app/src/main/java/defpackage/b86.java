package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b86 {
    public static final b86 U;
    public static final b86 V;
    public static final /* synthetic */ b86[] W;

    /* JADX INFO: Fake field, exist only in values array */
    b86 EF0;

    static {
        b86 b86Var = new b86("AUTOMATIC", 0);
        b86 b86Var2 = new b86("TRUNCATE", 1);
        U = b86Var2;
        b86 b86Var3 = new b86("WRITE_AHEAD_LOGGING", 2);
        V = b86Var3;
        W = new b86[]{b86Var, b86Var2, b86Var3};
    }

    public static b86 valueOf(String str) {
        return (b86) Enum.valueOf(b86.class, str);
    }

    public static b86[] values() {
        return (b86[]) W.clone();
    }
}
