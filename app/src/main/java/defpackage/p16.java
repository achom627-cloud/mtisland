package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p16 {
    public static final p16 U;
    public static final p16 V;
    public static final p16 W;
    public static final p16 X;
    public static final p16 Y;
    public static final p16 Z;
    public static final /* synthetic */ p16[] a0;

    static {
        p16 p16Var = new p16("ShutDown", 0);
        U = p16Var;
        p16 p16Var2 = new p16("ShuttingDown", 1);
        V = p16Var2;
        p16 p16Var3 = new p16("Inactive", 2);
        W = p16Var3;
        p16 p16Var4 = new p16("InactivePendingWork", 3);
        X = p16Var4;
        p16 p16Var5 = new p16("Idle", 4);
        Y = p16Var5;
        p16 p16Var6 = new p16("PendingWork", 5);
        Z = p16Var6;
        a0 = new p16[]{p16Var, p16Var2, p16Var3, p16Var4, p16Var5, p16Var6};
    }

    public static p16 valueOf(String str) {
        return (p16) Enum.valueOf(p16.class, str);
    }

    public static p16[] values() {
        return (p16[]) a0.clone();
    }
}
