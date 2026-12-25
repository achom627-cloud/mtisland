package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ob1 {
    public static final ob1 U;
    public static final ob1 V;
    public static final ob1 W;
    public static final /* synthetic */ ob1[] X;

    static {
        ob1 ob1Var = new ob1("NONE", 0);
        U = ob1Var;
        ob1 ob1Var2 = new ob1("ALL_JSON_OBJECTS", 1);
        V = ob1Var2;
        ob1 ob1Var3 = new ob1("POLYMORPHIC", 2);
        W = ob1Var3;
        X = new ob1[]{ob1Var, ob1Var2, ob1Var3};
    }

    public static ob1 valueOf(String str) {
        return (ob1) Enum.valueOf(ob1.class, str);
    }

    public static ob1[] values() {
        return (ob1[]) X.clone();
    }
}
