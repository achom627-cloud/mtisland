package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vg0 {
    public static final vg0 U;
    public static final vg0 V;
    public static final vg0 W;
    public static final vg0 X;
    public static final vg0 Y;
    public static final /* synthetic */ vg0[] Z;

    static {
        vg0 vg0Var = new vg0("UNKNOWN", 0);
        U = vg0Var;
        vg0 vg0Var2 = new vg0("INACTIVE", 1);
        V = vg0Var2;
        vg0 vg0Var3 = new vg0("METERING", 2);
        W = vg0Var3;
        vg0 vg0Var4 = new vg0("CONVERGED", 3);
        X = vg0Var4;
        vg0 vg0Var5 = new vg0("LOCKED", 4);
        Y = vg0Var5;
        Z = new vg0[]{vg0Var, vg0Var2, vg0Var3, vg0Var4, vg0Var5};
    }

    public static vg0 valueOf(String str) {
        return (vg0) Enum.valueOf(vg0.class, str);
    }

    public static vg0[] values() {
        return (vg0[]) Z.clone();
    }
}
