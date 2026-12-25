package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hs extends o8a {
    public static volatile hs c;
    public static final gs d = new gs(0);
    public final ra2 b = new ra2();

    public static hs d() {
        if (c != null) {
            return c;
        }
        synchronized (hs.class) {
            try {
                if (c == null) {
                    c = new hs();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }
}
