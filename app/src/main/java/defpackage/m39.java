package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m39 {
    public static final m39 U;
    public static final /* synthetic */ m39[] V;

    static {
        m39 m39Var = new m39("DEFAULT", 0);
        U = m39Var;
        V = new m39[]{m39Var, new m39("SIGNED", 1), new m39("FIXED", 2)};
    }

    public static m39[] values() {
        return (m39[]) V.clone();
    }
}
