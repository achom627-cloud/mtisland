package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ql {
    public static final ql U;
    public static final ql V;
    public static final /* synthetic */ ql[] W;

    static {
        ql qlVar = new ql("BoundReached", 0);
        U = qlVar;
        ql qlVar2 = new ql("Finished", 1);
        V = qlVar2;
        W = new ql[]{qlVar, qlVar2};
    }

    public static ql valueOf(String str) {
        return (ql) Enum.valueOf(ql.class, str);
    }

    public static ql[] values() {
        return (ql[]) W.clone();
    }
}
