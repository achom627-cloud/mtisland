package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d77 {
    public static final d77 U;
    public static final d77 V;
    public static final d77 W;
    public static final /* synthetic */ d77[] X;

    static {
        d77 d77Var = new d77("FORCE_NONE", 0);
        U = d77Var;
        d77 d77Var2 = new d77("FORCE_SQUARE", 1);
        V = d77Var2;
        d77 d77Var3 = new d77("FORCE_RECTANGLE", 2);
        W = d77Var3;
        X = new d77[]{d77Var, d77Var2, d77Var3};
    }

    public static d77 valueOf(String str) {
        return (d77) Enum.valueOf(d77.class, str);
    }

    public static d77[] values() {
        return (d77[]) X.clone();
    }
}
