package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x25 {
    public static final x25 U;
    public static final x25 V;
    public static final /* synthetic */ x25[] W;

    static {
        x25 x25Var = new x25("BITS", 0);
        U = x25Var;
        x25 x25Var2 = new x25("BYTES", 1);
        V = x25Var2;
        W = new x25[]{x25Var, x25Var2};
    }

    public static x25 valueOf(String str) {
        return (x25) Enum.valueOf(x25.class, str);
    }

    public static x25[] values() {
        return (x25[]) W.clone();
    }
}
