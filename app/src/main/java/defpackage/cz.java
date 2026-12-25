package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cz {
    public static final cz U;
    public static final cz V;
    public static final /* synthetic */ cz[] W;

    static {
        cz czVar = new cz("INVALID", 0);
        U = czVar;
        cz czVar2 = new cz("NEWER_VERSION", 1);
        V = czVar2;
        W = new cz[]{czVar, czVar2};
    }

    public static cz valueOf(String str) {
        return (cz) Enum.valueOf(cz.class, str);
    }

    public static cz[] values() {
        return (cz[]) W.clone();
    }
}
