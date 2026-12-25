package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zt6 {
    public static final zt6 U;
    public static final zt6 V;
    public static final /* synthetic */ zt6[] W;

    static {
        zt6 zt6Var = new zt6("THUMB", 0);
        U = zt6Var;
        zt6 zt6Var2 = new zt6("TRACK", 1);
        V = zt6Var2;
        W = new zt6[]{zt6Var, zt6Var2};
    }

    public static zt6 valueOf(String str) {
        return (zt6) Enum.valueOf(zt6.class, str);
    }

    public static zt6[] values() {
        return (zt6[]) W.clone();
    }
}
