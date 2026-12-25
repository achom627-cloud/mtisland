package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fg implements iq5 {
    public final int b;

    public fg(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!fg.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return this.b == ((fg) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return j33.m(this.b, "AndroidPointerIcon(type=", ")");
    }
}
