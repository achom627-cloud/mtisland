package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bx2 {
    public static final bx2 U;
    public static final bx2 V;
    public static final /* synthetic */ bx2[] W;
    public static final /* synthetic */ ft2 X;

    static {
        bx2 bx2Var = new bx2("FULL_WIDTH", 0);
        U = bx2Var;
        bx2 bx2Var2 = new bx2("CONTENT_WIDTH", 1);
        V = bx2Var2;
        bx2[] bx2VarArr = {bx2Var, bx2Var2};
        W = bx2VarArr;
        X = new ft2(bx2VarArr);
    }

    public static bx2 valueOf(String str) {
        return (bx2) Enum.valueOf(bx2.class, str);
    }

    public static bx2[] values() {
        return (bx2[]) W.clone();
    }
}
