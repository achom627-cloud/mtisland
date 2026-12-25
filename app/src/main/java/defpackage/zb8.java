package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zb8 {
    public static final zb8 U;
    public static final /* synthetic */ zb8[] V;

    /* JADX INFO: Fake field, exist only in values array */
    zb8 EF0;

    static {
        zb8 zb8Var = new zb8("CT_UNKNOWN", 0);
        zb8 zb8Var2 = new zb8("CT_INFO", 1);
        U = zb8Var2;
        V = new zb8[]{zb8Var, zb8Var2, new zb8("CT_WARNING", 2), new zb8("CT_ERROR", 3)};
    }

    public static zb8[] values() {
        return (zb8[]) V.clone();
    }
}
