package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lt0 {
    public static final lt0 U;
    public static final lt0 V;
    public static final lt0 W;
    public static final /* synthetic */ lt0[] X;

    static {
        lt0 lt0Var = new lt0("CENTER", 0);
        U = lt0Var;
        lt0 lt0Var2 = new lt0("TOP", 1);
        V = lt0Var2;
        lt0 lt0Var3 = new lt0("BOTTOM", 2);
        W = lt0Var3;
        X = new lt0[]{lt0Var, lt0Var2, lt0Var3};
    }

    public static lt0 valueOf(String str) {
        return (lt0) Enum.valueOf(lt0.class, str);
    }

    public static lt0[] values() {
        return (lt0[]) X.clone();
    }
}
