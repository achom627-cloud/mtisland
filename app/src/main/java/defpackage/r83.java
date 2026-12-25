package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r83 {
    public static final r83 U;
    public static final r83 V;
    public static final r83 W;
    public static final r83 X;
    public static final r83 Y;
    public static final /* synthetic */ r83[] Z;

    static {
        r83 r83Var = new r83("ON_CONFIGURE", 0);
        U = r83Var;
        r83 r83Var2 = new r83("ON_CREATE", 1);
        V = r83Var2;
        r83 r83Var3 = new r83("ON_UPGRADE", 2);
        W = r83Var3;
        r83 r83Var4 = new r83("ON_DOWNGRADE", 3);
        X = r83Var4;
        r83 r83Var5 = new r83("ON_OPEN", 4);
        Y = r83Var5;
        Z = new r83[]{r83Var, r83Var2, r83Var3, r83Var4, r83Var5};
    }

    public static r83 valueOf(String str) {
        return (r83) Enum.valueOf(r83.class, str);
    }

    public static r83[] values() {
        return (r83[]) Z.clone();
    }
}
