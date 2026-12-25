package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i28 {
    public final String a;

    public i28(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        Long l = 393665979846L;
        if (obj == this) {
            return true;
        }
        return (obj instanceof i28) && this.a.equals(((i28) obj).a) && l.equals(l);
    }

    public final int hashCode() {
        Long l = 393665979846L;
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ l.hashCode();
    }

    public final String toString() {
        return "IntegrityTokenRequest{nonce=" + this.a + ", cloudProjectNumber=" + ((Object) 393665979846L) + "}";
    }
}
