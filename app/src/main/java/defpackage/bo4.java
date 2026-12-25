package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bo4 {
    public static final bo4 U;
    public static final bo4 V;
    public static final /* synthetic */ bo4[] W;

    static {
        bo4 bo4Var = new bo4("Width", 0);
        U = bo4Var;
        bo4 bo4Var2 = new bo4("Height", 1);
        V = bo4Var2;
        W = new bo4[]{bo4Var, bo4Var2};
    }

    public static bo4 valueOf(String str) {
        return (bo4) Enum.valueOf(bo4.class, str);
    }

    public static bo4[] values() {
        return (bo4[]) W.clone();
    }
}
