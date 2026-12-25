package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fp5 {
    public static final fp5 U;
    public static final fp5 V;
    public static final /* synthetic */ fp5[] W;
    public static final /* synthetic */ ft2 X;

    static {
        fp5 fp5Var = new fp5("INLINE", 0);
        U = fp5Var;
        fp5 fp5Var2 = new fp5("STACKED", 1);
        V = fp5Var2;
        fp5[] fp5VarArr = {fp5Var, fp5Var2};
        W = fp5VarArr;
        X = new ft2(fp5VarArr);
    }

    public static fp5 valueOf(String str) {
        return (fp5) Enum.valueOf(fp5.class, str);
    }

    public static fp5[] values() {
        return (fp5[]) W.clone();
    }
}
