package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ys8 {
    public static final ys8 c;
    public static final ys8 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (kt8.Z) {
            d = null;
            c = null;
        } else {
            d = new ys8(null, false);
            c = new ys8(null, true);
        }
    }

    public ys8(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
