package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class as2 {
    public final String a;

    public as2(String str) {
        if (str != null) {
            this.a = str;
        } else {
            b66.d("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof as2)) {
            return false;
        }
        return this.a.equals(((as2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return kq5.q(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
