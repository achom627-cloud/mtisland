package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rc3 {
    public static final rc3 U;
    public static final rc3 V;
    public static final rc3 W;
    public static final rc3 X;
    public static final rc3 Y;
    public static final rc3 Z;
    public static final /* synthetic */ rc3[] a0;

    static {
        rc3 rc3Var = new rc3("PLAY_PAUSE", 0);
        U = rc3Var;
        rc3 rc3Var2 = new rc3("PREV", 1);
        V = rc3Var2;
        rc3 rc3Var3 = new rc3("NEXT", 2);
        W = rc3Var3;
        rc3 rc3Var4 = new rc3("VOLUME_UP", 3);
        X = rc3Var4;
        rc3 rc3Var5 = new rc3("VOLUME_DOWN", 4);
        Y = rc3Var5;
        rc3 rc3Var6 = new rc3("OPEN_APP", 5);
        Z = rc3Var6;
        a0 = new rc3[]{rc3Var, rc3Var2, rc3Var3, rc3Var4, rc3Var5, rc3Var6};
    }

    public static rc3 valueOf(String str) {
        return (rc3) Enum.valueOf(rc3.class, str);
    }

    public static rc3[] values() {
        return (rc3[]) a0.clone();
    }
}
