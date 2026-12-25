package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r67 {
    public static final r67 U;
    public static final r67 V;
    public static final /* synthetic */ r67[] W;

    static {
        r67 r67Var = new r67("TEXT", 0);
        U = r67Var;
        r67 r67Var2 = new r67("ICON", 1);
        V = r67Var2;
        W = new r67[]{r67Var, r67Var2};
    }

    public static r67 valueOf(String str) {
        return (r67) Enum.valueOf(r67.class, str);
    }

    public static r67[] values() {
        return (r67[]) W.clone();
    }
}
