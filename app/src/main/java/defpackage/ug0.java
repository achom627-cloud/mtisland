package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ug0 {
    public static final ug0 U;
    public static final ug0 V;
    public static final ug0 W;
    public static final ug0 X;
    public static final ug0 Y;
    public static final ug0 Z;
    public static final ug0 a0;
    public static final /* synthetic */ ug0[] b0;

    static {
        ug0 ug0Var = new ug0("UNKNOWN", 0);
        U = ug0Var;
        ug0 ug0Var2 = new ug0("INACTIVE", 1);
        V = ug0Var2;
        ug0 ug0Var3 = new ug0("SCANNING", 2);
        W = ug0Var3;
        ug0 ug0Var4 = new ug0("PASSIVE_FOCUSED", 3);
        X = ug0Var4;
        ug0 ug0Var5 = new ug0("PASSIVE_NOT_FOCUSED", 4);
        Y = ug0Var5;
        ug0 ug0Var6 = new ug0("LOCKED_FOCUSED", 5);
        Z = ug0Var6;
        ug0 ug0Var7 = new ug0("LOCKED_NOT_FOCUSED", 6);
        a0 = ug0Var7;
        b0 = new ug0[]{ug0Var, ug0Var2, ug0Var3, ug0Var4, ug0Var5, ug0Var6, ug0Var7};
    }

    public static ug0 valueOf(String str) {
        return (ug0) Enum.valueOf(ug0.class, str);
    }

    public static ug0[] values() {
        return (ug0[]) b0.clone();
    }
}
