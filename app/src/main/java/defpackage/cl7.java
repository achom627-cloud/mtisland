package defpackage;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cl7 implements Serializable {
    public static final cl7 W;
    public static final LinkedHashMap X;
    public final String U;
    public final int V;

    static {
        cl7 cl7Var = new cl7("http", 80);
        W = cl7Var;
        List listL = qz8.l(cl7Var, new cl7("https", 443), new cl7("ws", 80), new cl7("wss", 443), new cl7("socks", 1080));
        int iD = xl4.d(ye1.r(listL, 10));
        if (iD < 16) {
            iD = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
        for (Object obj : listL) {
            linkedHashMap.put(((cl7) obj).U, obj);
        }
        X = linkedHashMap;
    }

    public cl7(String str, int i) {
        this.U = str;
        this.V = i;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.toLowerCase(cCharAt) != cCharAt) {
                ev2.o("All characters should be lower case");
                throw null;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cl7)) {
            return false;
        }
        cl7 cl7Var = (cl7) obj;
        return this.U.equals(cl7Var.U) && this.V == cl7Var.V;
    }

    public final int hashCode() {
        return Integer.hashCode(this.V) + (this.U.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("URLProtocol(name=");
        sb.append(this.U);
        sb.append(", defaultPort=");
        return kq5.p(sb, this.V, ')');
    }
}
