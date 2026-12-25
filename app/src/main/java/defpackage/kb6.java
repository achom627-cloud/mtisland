package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kb6 {
    public static final kb6 U;
    public static final kb6 V;
    public static final /* synthetic */ kb6[] W;

    static {
        kb6 kb6Var = new kb6("FILL", 0);
        U = kb6Var;
        kb6 kb6Var2 = new kb6("FIT", 1);
        V = kb6Var2;
        W = new kb6[]{kb6Var, kb6Var2};
    }

    public static kb6 valueOf(String str) {
        return (kb6) Enum.valueOf(kb6.class, str);
    }

    public static kb6[] values() {
        return (kb6[]) W.clone();
    }
}
