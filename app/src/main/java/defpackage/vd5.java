package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vd5 {
    public static final vd5 U;
    public static final vd5 V;
    public static final /* synthetic */ vd5[] W;

    static {
        vd5 vd5Var = new vd5("Vertical", 0);
        U = vd5Var;
        vd5 vd5Var2 = new vd5("Horizontal", 1);
        V = vd5Var2;
        W = new vd5[]{vd5Var, vd5Var2};
    }

    public static vd5 valueOf(String str) {
        return (vd5) Enum.valueOf(vd5.class, str);
    }

    public static vd5[] values() {
        return (vd5[]) W.clone();
    }
}
