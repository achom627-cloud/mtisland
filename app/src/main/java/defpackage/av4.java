package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class av4 {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof av4) {
            return this.a == ((av4) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return kq5.m(this.a, "IndirectPointerEventData(packedValue=", ")");
    }
}
