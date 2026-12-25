package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g76 {
    public final long a = ef1.j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g76) {
            return ef1.d(this.a, ((g76) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.a) * 961;
    }

    public final String toString() {
        return kq5.o("RippleConfiguration(color=", ef1.j(this.a), ", focus=null, rippleAlpha=null)");
    }
}
