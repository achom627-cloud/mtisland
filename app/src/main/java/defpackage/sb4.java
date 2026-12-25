package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sb4 {
    public static final sb4 U;
    public static final sb4 V;
    public static final sb4 W;
    public static final sb4 X;
    public static final sb4 Y;
    public static final /* synthetic */ sb4[] Z;

    static {
        sb4 sb4Var = new sb4("DESTROYED", 0);
        U = sb4Var;
        sb4 sb4Var2 = new sb4("INITIALIZED", 1);
        V = sb4Var2;
        sb4 sb4Var3 = new sb4("CREATED", 2);
        W = sb4Var3;
        sb4 sb4Var4 = new sb4("STARTED", 3);
        X = sb4Var4;
        sb4 sb4Var5 = new sb4("RESUMED", 4);
        Y = sb4Var5;
        Z = new sb4[]{sb4Var, sb4Var2, sb4Var3, sb4Var4, sb4Var5};
    }

    public static sb4 valueOf(String str) {
        return (sb4) Enum.valueOf(sb4.class, str);
    }

    public static sb4[] values() {
        return (sb4[]) Z.clone();
    }
}
