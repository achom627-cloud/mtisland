package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class c85 {
    public static final c85 U;
    public static final /* synthetic */ c85[] V;
    public static final /* synthetic */ ft2 W;

    static {
        c85 c85Var = new c85("MODE_0", 0);
        U = c85Var;
        c85[] c85VarArr = {c85Var, new c85("MODE_1", 1)};
        V = c85VarArr;
        W = new ft2(c85VarArr);
    }

    public static c85 valueOf(String str) {
        return (c85) Enum.valueOf(c85.class, str);
    }

    public static c85[] values() {
        return (c85[]) V.clone();
    }
}
