package defpackage;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z86 {
    public final m8 a;
    public final Proxy b;
    public final InetSocketAddress c;
    public final ic0 d;

    public z86(m8 m8Var, Proxy proxy, InetSocketAddress inetSocketAddress, ic0 ic0Var) {
        m8Var.getClass();
        proxy.getClass();
        inetSocketAddress.getClass();
        this.a = m8Var;
        this.b = proxy;
        this.c = inetSocketAddress;
        this.d = ic0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z86)) {
            return false;
        }
        z86 z86Var = (z86) obj;
        return oz3.d(z86Var.a, this.a) && oz3.d(z86Var.b, this.b) && oz3.d(z86Var.c, this.c) && oz3.d(z86Var.d, this.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + 527) * 31)) * 31)) * 31;
        ic0 ic0Var = this.d;
        return iHashCode + (ic0Var != null ? ic0Var.hashCode() : 0);
    }

    public final String toString() {
        String hostAddress;
        StringBuilder sb = new StringBuilder();
        m8 m8Var = this.a;
        op3 op3Var = m8Var.h;
        op3 op3Var2 = m8Var.h;
        String str = op3Var.d;
        InetSocketAddress inetSocketAddress = this.c;
        InetAddress address = inetSocketAddress.getAddress();
        String strB = (address == null || (hostAddress = address.getHostAddress()) == null) ? null : j18.b(hostAddress);
        if (r27.x(str, ':')) {
            sb.append("[");
            sb.append(str);
            sb.append("]");
        } else {
            sb.append(str);
        }
        if (op3Var2.e != inetSocketAddress.getPort() || str.equals(strB)) {
            sb.append(":");
            sb.append(op3Var2.e);
        }
        if (!str.equals(strB)) {
            if (oz3.d(this.b, Proxy.NO_PROXY)) {
                sb.append(" at ");
            } else {
                sb.append(" via proxy ");
            }
            if (strB == null) {
                sb.append("<unresolved>");
            } else if (r27.x(strB, ':')) {
                sb.append("[");
                sb.append(strB);
                sb.append("]");
            } else {
                sb.append(strB);
            }
            sb.append(":");
            sb.append(inetSocketAddress.getPort());
        }
        if (this.d != null) {
            sb.append(" with ECH");
        }
        return sb.toString();
    }
}
