package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jd {
    public static final jd U;
    public static final jd V;
    public static final /* synthetic */ jd[] W;

    static {
        jd jdVar = new jd("SHOW_ORIGINAL", 0);
        U = jdVar;
        jd jdVar2 = new jd("SHOW_TRANSLATED", 1);
        V = jdVar2;
        W = new jd[]{jdVar, jdVar2};
    }

    public static jd valueOf(String str) {
        return (jd) Enum.valueOf(jd.class, str);
    }

    public static jd[] values() {
        return (jd[]) W.clone();
    }
}
