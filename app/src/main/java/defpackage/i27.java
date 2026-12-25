package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i27 implements jm {
    public final String a;

    public final boolean equals(Object obj) {
        if (obj instanceof i27) {
            return this.a.equals(((i27) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return kq5.o("StringAnnotation(value=", this.a, ")");
    }
}
