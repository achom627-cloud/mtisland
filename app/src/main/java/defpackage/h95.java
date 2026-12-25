package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h95 {
    public static final h95 U;
    public static final h95 V;
    public static final h95 W;
    public static final /* synthetic */ h95[] X;

    static {
        h95 h95Var = new h95("NO_OP", 0);
        U = h95Var;
        h95 h95Var2 = new h95("ADD", 1);
        V = h95Var2;
        h95 h95Var3 = new h95("REMOVE", 2);
        W = h95Var3;
        X = new h95[]{h95Var, h95Var2, h95Var3};
    }

    public static h95 valueOf(String str) {
        return (h95) Enum.valueOf(h95.class, str);
    }

    public static h95[] values() {
        return (h95[]) X.clone();
    }
}
