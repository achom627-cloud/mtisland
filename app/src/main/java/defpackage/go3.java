package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class go3 {
    public static final go3 d = new go3(3, 0, "HTTP");
    public static final go3 e = new go3(2, 0, "HTTP");
    public static final go3 f = new go3(1, 1, "HTTP");
    public static final go3 g = new go3(1, 0, "HTTP");
    public static final go3 h = new go3(3, 0, "SPDY");
    public static final go3 i = new go3(1, 0, "QUIC");
    public final String a;
    public final int b;
    public final int c;

    public go3(int i2, int i3, String str) {
        this.a = str;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof go3)) {
            return false;
        }
        go3 go3Var = (go3) obj;
        return this.a.equals(go3Var.a) && this.b == go3Var.b && this.c == go3Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + hi0.x(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return this.a + '/' + this.b + '.' + this.c;
    }
}
