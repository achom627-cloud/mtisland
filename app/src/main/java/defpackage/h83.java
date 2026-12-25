package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h83 {
    public final long a;

    public static String a(long j) {
        return j33.n(j, "Frame-");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h83) {
            return this.a == ((h83) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
