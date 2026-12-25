package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vg2 {
    public static final vg2 U;
    public static final vg2 V;
    public static final vg2 W;
    public static final vg2 X;
    public static final /* synthetic */ vg2[] Y;

    static {
        vg2 vg2Var = new vg2("Up", 0);
        U = vg2Var;
        vg2 vg2Var2 = new vg2("Drag", 1);
        V = vg2Var2;
        vg2 vg2Var3 = new vg2("Timeout", 2);
        W = vg2Var3;
        vg2 vg2Var4 = new vg2("Cancel", 3);
        X = vg2Var4;
        Y = new vg2[]{vg2Var, vg2Var2, vg2Var3, vg2Var4};
    }

    public static vg2 valueOf(String str) {
        return (vg2) Enum.valueOf(vg2.class, str);
    }

    public static vg2[] values() {
        return (vg2[]) Y.clone();
    }
}
