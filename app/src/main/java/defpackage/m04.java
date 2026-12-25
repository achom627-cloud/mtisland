package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m04 {
    public static final m04 U;
    public static final m04 V;
    public static final m04 W;
    public static final m04 X;
    public static final /* synthetic */ m04[] Y;

    static {
        m04 m04Var = new m04("TOP", 0);
        U = m04Var;
        m04 m04Var2 = new m04("MIDDLE", 1);
        V = m04Var2;
        m04 m04Var3 = new m04("BOTTOM", 2);
        W = m04Var3;
        m04 m04Var4 = new m04("SINGLE", 3);
        X = m04Var4;
        Y = new m04[]{m04Var, m04Var2, m04Var3, m04Var4};
    }

    public static m04 valueOf(String str) {
        return (m04) Enum.valueOf(m04.class, str);
    }

    public static m04[] values() {
        return (m04[]) Y.clone();
    }
}
