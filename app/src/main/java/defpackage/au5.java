package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class au5 {
    public static final au5 U;
    public static final au5 V;
    public static final /* synthetic */ au5[] W;

    static {
        au5 au5Var = new au5("IDLE", 0);
        U = au5Var;
        au5 au5Var2 = new au5("STREAMING", 1);
        V = au5Var2;
        W = new au5[]{au5Var, au5Var2};
    }

    public static au5 valueOf(String str) {
        return (au5) Enum.valueOf(au5.class, str);
    }

    public static au5[] values() {
        return (au5[]) W.clone();
    }
}
