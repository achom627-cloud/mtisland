package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ew extends fc1 {
    public final wv a;

    public ew(wv wvVar) {
        this.a = wvVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fc1)) {
            return false;
        }
        fc1 fc1Var = (fc1) obj;
        Object obj2 = ec1.U;
        if (obj2.equals(obj2)) {
            return this.a.equals(((ew) fc1Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ ((ec1.U.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ClientInfo{clientType=" + ec1.U + ", androidClientInfo=" + this.a + "}";
    }
}
