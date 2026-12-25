package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tg0 {
    public static final tg0 U;
    public static final tg0 V;
    public static final tg0 W;
    public static final tg0 X;
    public static final tg0 Y;
    public static final tg0 Z;
    public static final /* synthetic */ tg0[] a0;

    static {
        tg0 tg0Var = new tg0("UNKNOWN", 0);
        U = tg0Var;
        tg0 tg0Var2 = new tg0("INACTIVE", 1);
        V = tg0Var2;
        tg0 tg0Var3 = new tg0("SEARCHING", 2);
        W = tg0Var3;
        tg0 tg0Var4 = new tg0("FLASH_REQUIRED", 3);
        X = tg0Var4;
        tg0 tg0Var5 = new tg0("CONVERGED", 4);
        Y = tg0Var5;
        tg0 tg0Var6 = new tg0("LOCKED", 5);
        Z = tg0Var6;
        a0 = new tg0[]{tg0Var, tg0Var2, tg0Var3, tg0Var4, tg0Var5, tg0Var6};
    }

    public static tg0 valueOf(String str) {
        return (tg0) Enum.valueOf(tg0.class, str);
    }

    public static tg0[] values() {
        return (tg0[]) a0.clone();
    }
}
