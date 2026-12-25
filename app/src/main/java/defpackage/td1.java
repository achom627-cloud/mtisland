package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class td1 {
    public static final td1 U;
    public static final td1 V;
    public static final /* synthetic */ td1[] W;

    static {
        td1 td1Var = new td1("STOPWATCH", 0);
        U = td1Var;
        td1 td1Var2 = new td1("TIMER", 1);
        V = td1Var2;
        W = new td1[]{td1Var, td1Var2};
    }

    public static td1 valueOf(String str) {
        return (td1) Enum.valueOf(td1.class, str);
    }

    public static td1[] values() {
        return (td1[]) W.clone();
    }
}
