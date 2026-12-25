package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l47 {
    public static final l47 U;
    public static final l47 V;
    public static final l47 W;
    public static final l47 X;
    public static final l47 Y;
    public static final /* synthetic */ l47[] Z;

    static {
        l47 l47Var = new l47("END", 0);
        U = l47Var;
        l47 l47Var2 = new l47("ROLLBACK", 1);
        V = l47Var2;
        l47 l47Var3 = new l47("BEGIN_EXCLUSIVE", 2);
        W = l47Var3;
        l47 l47Var4 = new l47("BEGIN_IMMEDIATE", 3);
        X = l47Var4;
        l47 l47Var5 = new l47("BEGIN_DEFERRED", 4);
        Y = l47Var5;
        Z = new l47[]{l47Var, l47Var2, l47Var3, l47Var4, l47Var5};
    }

    public static l47 valueOf(String str) {
        return (l47) Enum.valueOf(l47.class, str);
    }

    public static l47[] values() {
        return (l47[]) Z.clone();
    }
}
