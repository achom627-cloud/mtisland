package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nm4 {
    public static final nm4 U;
    public static final /* synthetic */ nm4[] V;

    /* JADX INFO: Fake field, exist only in values array */
    nm4 EF0;

    static {
        nm4 nm4Var = new nm4("NONE", 0);
        nm4 nm4Var2 = new nm4("START", 1);
        nm4 nm4Var3 = new nm4("END", 2);
        nm4 nm4Var4 = new nm4("BOTH", 3);
        U = nm4Var4;
        V = new nm4[]{nm4Var, nm4Var2, nm4Var3, nm4Var4};
    }

    public static nm4 valueOf(String str) {
        return (nm4) Enum.valueOf(nm4.class, str);
    }

    public static nm4[] values() {
        return (nm4[]) V.clone();
    }
}
