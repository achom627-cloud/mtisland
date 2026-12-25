package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zn1 {
    public static final zn1 U;
    public static final zn1 V;
    public static final /* synthetic */ zn1[] W;

    static {
        zn1 zn1Var = new zn1("VIEW_APPEAR", 0);
        U = zn1Var;
        zn1 zn1Var2 = new zn1("VIEW_DISAPPEAR", 1);
        V = zn1Var2;
        W = new zn1[]{zn1Var, zn1Var2};
    }

    public static zn1 valueOf(String str) {
        return (zn1) Enum.valueOf(zn1.class, str);
    }

    public static zn1[] values() {
        return (zn1[]) W.clone();
    }
}
