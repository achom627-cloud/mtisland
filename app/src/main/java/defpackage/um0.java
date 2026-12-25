package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class um0 {
    public static final um0 U;
    public static final um0 V;
    public static final /* synthetic */ um0[] W;

    static {
        um0 um0Var = new um0("FULL_COLLAPSE_STATE", 0);
        U = um0Var;
        um0 um0Var2 = new um0("UPDATE_STATE", 1);
        V = um0Var2;
        W = new um0[]{um0Var, um0Var2};
    }

    public static um0 valueOf(String str) {
        return (um0) Enum.valueOf(um0.class, str);
    }

    public static um0[] values() {
        return (um0[]) W.clone();
    }
}
