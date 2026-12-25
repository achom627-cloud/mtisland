package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class me2 {
    public static final me2 U;
    public static final me2 V;
    public static final me2 W;
    public static final /* synthetic */ me2[] X;

    static {
        me2 me2Var = new me2("Vertical", 0);
        U = me2Var;
        me2 me2Var2 = new me2("Horizontal", 1);
        V = me2Var2;
        me2 me2Var3 = new me2("Both", 2);
        W = me2Var3;
        X = new me2[]{me2Var, me2Var2, me2Var3};
    }

    public static me2 valueOf(String str) {
        return (me2) Enum.valueOf(me2.class, str);
    }

    public static me2[] values() {
        return (me2[]) X.clone();
    }
}
