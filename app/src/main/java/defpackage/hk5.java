package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hk5 {
    public static final hk5 U;
    public static final hk5 V;
    public static final hk5 W;
    public static final hk5 X;
    public static final hk5 Y;
    public static final hk5 Z;
    public static final hk5 a0;
    public static final /* synthetic */ hk5[] b0;

    static {
        hk5 hk5Var = new hk5("Invalid", 0);
        U = hk5Var;
        hk5 hk5Var2 = new hk5("Cancelled", 1);
        V = hk5Var2;
        hk5 hk5Var3 = new hk5("InitialPending", 2);
        W = hk5Var3;
        hk5 hk5Var4 = new hk5("RecomposePending", 3);
        X = hk5Var4;
        hk5 hk5Var5 = new hk5("Recomposing", 4);
        Y = hk5Var5;
        hk5 hk5Var6 = new hk5("ApplyPending", 5);
        Z = hk5Var6;
        hk5 hk5Var7 = new hk5("Applied", 6);
        a0 = hk5Var7;
        b0 = new hk5[]{hk5Var, hk5Var2, hk5Var3, hk5Var4, hk5Var5, hk5Var6, hk5Var7};
    }

    public static hk5 valueOf(String str) {
        return (hk5) Enum.valueOf(hk5.class, str);
    }

    public static hk5[] values() {
        return (hk5[]) b0.clone();
    }
}
