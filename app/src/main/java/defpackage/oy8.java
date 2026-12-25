package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oy8 {
    public static final oy8 U;
    public static final /* synthetic */ oy8[] V;

    static {
        oy8 oy8Var = new oy8("DEFAULT", 0);
        U = oy8Var;
        V = new oy8[]{oy8Var, new oy8("SIGNED", 1), new oy8("FIXED", 2)};
    }

    public static oy8[] values() {
        return (oy8[]) V.clone();
    }
}
