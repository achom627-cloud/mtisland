package defpackage;

import java.net.InetAddress;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ag2 {
    public final InetAddress a;
    public final String b;

    public ag2(String str, InetAddress inetAddress) {
        str.getClass();
        inetAddress.getClass();
        this.a = inetAddress;
        String strB = j18.b(str);
        if (strB != null) {
            this.b = strB;
        } else {
            ev2.o("unexpected hostname: ".concat(str));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ag2)) {
            return false;
        }
        ag2 ag2Var = (ag2) obj;
        return oz3.d(ag2Var.b, this.b) && oz3.d(ag2Var.a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return this.b + '/' + this.a.getHostAddress();
    }
}
