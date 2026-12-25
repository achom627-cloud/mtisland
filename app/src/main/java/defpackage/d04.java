package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d04 {
    public static final d04 U;
    public static final d04 V;
    public static final d04 W;
    public static final d04 X;
    public static final /* synthetic */ d04[] Y;

    static {
        d04 d04Var = new d04("IGNORED", 0);
        U = d04Var;
        d04 d04Var2 = new d04("SCHEDULED", 1);
        V = d04Var2;
        d04 d04Var3 = new d04("DEFERRED", 2);
        W = d04Var3;
        d04 d04Var4 = new d04("IMMINENT", 3);
        X = d04Var4;
        Y = new d04[]{d04Var, d04Var2, d04Var3, d04Var4};
    }

    public static d04 valueOf(String str) {
        return (d04) Enum.valueOf(d04.class, str);
    }

    public static d04[] values() {
        return (d04[]) Y.clone();
    }
}
