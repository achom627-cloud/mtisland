package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vz8 {
    public static final vz8 c;
    public static final vz8 d;
    public final boolean a;
    public final Throwable b;

    static {
        if (h09.Z) {
            d = null;
            c = null;
        } else {
            d = new vz8(null, false);
            c = new vz8(null, true);
        }
    }

    public vz8(Throwable th, boolean z) {
        this.a = z;
        this.b = th;
    }
}
