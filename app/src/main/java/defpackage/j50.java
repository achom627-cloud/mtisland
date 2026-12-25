package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j50 {
    public static final pu a;
    public static final pu b;
    public static final ic1 c;

    static {
        sj7 sj7VarC;
        pb1 pb1VarA = m26.a(iw5.class);
        sj7 sj7VarC2 = null;
        try {
            sj7VarC = m26.c(iw5.class);
        } catch (Throwable unused) {
            sj7VarC = null;
        }
        a = new pu("UploadProgressListenerAttributeKey", new pj7(pb1VarA, false, sj7VarC));
        pb1 pb1VarA2 = m26.a(iw5.class);
        try {
            sj7VarC2 = m26.c(iw5.class);
        } catch (Throwable unused2) {
        }
        b = new pu("DownloadProgressListenerAttributeKey", new pj7(pb1VarA2, false, sj7VarC2));
        c = new ic1("BodyProgress", new gg1(2), new zl(15));
    }
}
