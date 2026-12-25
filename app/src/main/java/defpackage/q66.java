package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q66 {
    public static final q66 d = new q66(false, 0, false);
    public static final q66 e = new q66(true, 500, false);
    public static final q66 f;
    public final long a;
    public final boolean b;
    public final boolean c;

    static {
        new q66(true, 100L, false);
        f = new q66(false, 0L, true);
    }

    public q66(boolean z, long j, boolean z2) {
        this.b = z;
        this.a = j;
        if (z2) {
            bj9.b("shouldRetry must be false when completeWithoutFailure is set to true", !z);
        }
        this.c = z2;
    }
}
