package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hu {
    public static final hu U;
    public static final hu V;
    public static final /* synthetic */ hu[] W;

    static {
        hu huVar = new hu("AUTOMATIC", 0);
        U = huVar;
        hu huVar2 = new hu("ENABLED", 1);
        V = huVar2;
        W = new hu[]{huVar, huVar2, new hu("DISABLED", 2)};
    }

    public static hu valueOf(String str) {
        return (hu) Enum.valueOf(hu.class, str);
    }

    public static hu[] values() {
        return (hu[]) W.clone();
    }
}
