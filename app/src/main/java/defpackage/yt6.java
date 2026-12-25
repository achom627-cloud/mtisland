package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yt6 {
    public static final yt6 U;
    public static final yt6 V;
    public static final /* synthetic */ yt6[] W;

    static {
        yt6 yt6Var = new yt6("THUMB", 0);
        U = yt6Var;
        yt6 yt6Var2 = new yt6("TRACK", 1);
        V = yt6Var2;
        W = new yt6[]{yt6Var, yt6Var2};
    }

    public static yt6 valueOf(String str) {
        return (yt6) Enum.valueOf(yt6.class, str);
    }

    public static yt6[] values() {
        return (yt6[]) W.clone();
    }
}
