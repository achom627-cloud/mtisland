package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zi5 {
    public static final zi5 U;
    public static final /* synthetic */ zi5[] V;

    static {
        zi5 zi5Var = new zi5("CounterClockwise", 0);
        U = zi5Var;
        V = new zi5[]{zi5Var, new zi5("Clockwise", 1)};
    }

    public static zi5 valueOf(String str) {
        return (zi5) Enum.valueOf(zi5.class, str);
    }

    public static zi5[] values() {
        return (zi5[]) V.clone();
    }
}
