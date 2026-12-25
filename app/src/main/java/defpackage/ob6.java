package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ob6 {
    public static final ob6 U;
    public static final ob6 V;
    public static final ob6 W;
    public static final ob6 X;
    public static final ob6 Y;
    public static final /* synthetic */ ob6[] Z;

    static {
        ob6 ob6Var = new ob6("START", 0);
        U = ob6Var;
        ob6 ob6Var2 = new ob6("END", 1);
        V = ob6Var2;
        ob6 ob6Var3 = new ob6("CENTER", 2);
        W = ob6Var3;
        ob6 ob6Var4 = new ob6("TOP", 3);
        X = ob6Var4;
        ob6 ob6Var5 = new ob6("BOTTOM", 4);
        Y = ob6Var5;
        Z = new ob6[]{ob6Var, ob6Var2, ob6Var3, ob6Var4, ob6Var5};
    }

    public static ob6 valueOf(String str) {
        return (ob6) Enum.valueOf(ob6.class, str);
    }

    public static ob6[] values() {
        return (ob6[]) Z.clone();
    }
}
