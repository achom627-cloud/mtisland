package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nv1 {
    public static final nv1 U;
    public static final nv1 V;
    public static final nv1 W;
    public static final nv1 X;
    public static final /* synthetic */ nv1[] Y;

    static {
        nv1 nv1Var = new nv1("MEMORY_CACHE", 0);
        U = nv1Var;
        nv1 nv1Var2 = new nv1("MEMORY", 1);
        V = nv1Var2;
        nv1 nv1Var3 = new nv1("DISK", 2);
        W = nv1Var3;
        nv1 nv1Var4 = new nv1("NETWORK", 3);
        X = nv1Var4;
        Y = new nv1[]{nv1Var, nv1Var2, nv1Var3, nv1Var4};
    }

    public static nv1 valueOf(String str) {
        return (nv1) Enum.valueOf(nv1.class, str);
    }

    public static nv1[] values() {
        return (nv1[]) Y.clone();
    }
}
