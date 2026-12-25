package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j74 {
    public static final j74 U;
    public static final /* synthetic */ j74[] V;

    static {
        j74 j74Var = new j74("Horizontal", 0);
        U = j74Var;
        V = new j74[]{j74Var, new j74("Vertical", 1)};
    }

    public static j74 valueOf(String str) {
        return (j74) Enum.valueOf(j74.class, str);
    }

    public static j74[] values() {
        return (j74[]) V.clone();
    }
}
