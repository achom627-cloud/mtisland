package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ai3 {
    public static final ai3 U;
    public static final ai3 V;
    public static final ai3 W;
    public static final /* synthetic */ ai3[] X;

    static {
        ai3 ai3Var = new ai3("Cursor", 0);
        U = ai3Var;
        ai3 ai3Var2 = new ai3("SelectionStart", 1);
        V = ai3Var2;
        ai3 ai3Var3 = new ai3("SelectionEnd", 2);
        W = ai3Var3;
        X = new ai3[]{ai3Var, ai3Var2, ai3Var3};
    }

    public static ai3 valueOf(String str) {
        return (ai3) Enum.valueOf(ai3.class, str);
    }

    public static ai3[] values() {
        return (ai3[]) X.clone();
    }
}
