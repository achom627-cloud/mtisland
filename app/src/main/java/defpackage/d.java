package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final d U;
    public static final d V;
    public static final /* synthetic */ d[] W;

    static {
        d dVar = new d("UP", 0);
        U = dVar;
        d dVar2 = new d("DOWN", 1);
        V = dVar2;
        W = new d[]{dVar, dVar2};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) W.clone();
    }
}
