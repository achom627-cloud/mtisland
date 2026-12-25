package defpackage;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m8 {
    public final cg2 a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final b61 e;
    public final sv4 f;
    public final ProxySelector g;
    public final op3 h;
    public final List i;
    public final List j;

    public m8(String str, int i, cg2 cg2Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, b61 b61Var, sv4 sv4Var, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        cg2Var.getClass();
        socketFactory.getClass();
        sv4Var.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.a = cg2Var;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = b61Var;
        this.f = sv4Var;
        this.g = proxySelector;
        np3 np3Var = new np3();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            np3Var.a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                ev2.o("unexpected scheme: ".concat(str2));
                throw null;
            }
            np3Var.a = "https";
        }
        String strB = j18.b(kw9.e(0, 0, 7, str));
        if (strB == null) {
            ev2.o("unexpected host: ".concat(str));
            throw null;
        }
        np3Var.d = strB;
        if (1 > i || i >= 65536) {
            ev2.g(kq5.n("unexpected port: ", i));
            throw null;
        }
        np3Var.e = i;
        this.h = np3Var.a();
        this.i = n18.i(list);
        this.j = n18.i(list2);
    }

    public final boolean a(m8 m8Var) {
        m8Var.getClass();
        return oz3.d(this.a, m8Var.a) && oz3.d(this.f, m8Var.f) && oz3.d(this.i, m8Var.i) && oz3.d(this.j, m8Var.j) && oz3.d(this.g, m8Var.g) && oz3.d(this.c, m8Var.c) && oz3.d(this.d, m8Var.d) && oz3.d(this.e, m8Var.e) && this.h.e == m8Var.h.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m8)) {
            return false;
        }
        m8 m8Var = (m8) obj;
        return oz3.d(this.h, m8Var.h) && a(m8Var);
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((this.g.hashCode() + uq1.d(this.j, uq1.d(this.i, (this.f.hashCode() + ((this.a.hashCode() + kq5.f(527, 31, this.h.h)) * 31)) * 31, 31), 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        op3 op3Var = this.h;
        sb.append(op3Var.d);
        sb.append(':');
        sb.append(op3Var.e);
        sb.append(", ");
        sb.append("proxySelector=" + this.g);
        sb.append('}');
        return sb.toString();
    }
}
