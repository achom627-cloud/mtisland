package defpackage;

import java.net.ProxySelector;
import java.util.ArrayList;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z06 {
    public final o06 a;
    public final ArrayList b;
    public final int c;
    public final fw2 d;
    public final l46 e;
    public final int f;
    public final int g;
    public final int h;
    public final sv4 i;
    public final b61 j;
    public final i86 k;
    public final fa6 l;
    public final cg2 m;
    public final HostnameVerifier n;
    public final sv4 o;
    public final ProxySelector p;
    public final boolean q;
    public final SocketFactory r;
    public final SSLSocketFactory s;
    public final X509TrustManager t;
    public final rv4 u;
    public int v;

    public z06(o06 o06Var, ArrayList arrayList, int i, fw2 fw2Var, l46 l46Var, int i2, int i3, int i4, sv4 sv4Var, b61 b61Var, i86 i86Var, fa6 fa6Var, cg2 cg2Var, HostnameVerifier hostnameVerifier, sv4 sv4Var2, ProxySelector proxySelector, boolean z, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager, rv4 rv4Var) {
        l46Var.getClass();
        sv4Var.getClass();
        b61Var.getClass();
        i86Var.getClass();
        fa6Var.getClass();
        cg2Var.getClass();
        hostnameVerifier.getClass();
        sv4Var2.getClass();
        proxySelector.getClass();
        socketFactory.getClass();
        this.a = o06Var;
        this.b = arrayList;
        this.c = i;
        this.d = fw2Var;
        this.e = l46Var;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = sv4Var;
        this.j = b61Var;
        this.k = i86Var;
        this.l = fa6Var;
        this.m = cg2Var;
        this.n = hostnameVerifier;
        this.o = sv4Var2;
        this.p = proxySelector;
        this.q = z;
        this.r = socketFactory;
        this.s = sSLSocketFactory;
        this.t = x509TrustManager;
        this.u = rv4Var;
    }

    public static z06 a(z06 z06Var, int i, fw2 fw2Var, l46 l46Var, int i2) {
        int i3 = (i2 & 1) != 0 ? z06Var.c : i;
        fw2 fw2Var2 = (i2 & 2) != 0 ? z06Var.d : fw2Var;
        l46 l46Var2 = (i2 & 4) != 0 ? z06Var.e : l46Var;
        int i4 = z06Var.f;
        int i5 = z06Var.g;
        int i6 = z06Var.h;
        sv4 sv4Var = z06Var.i;
        b61 b61Var = z06Var.j;
        i86 i86Var = z06Var.k;
        fa6 fa6Var = z06Var.l;
        cg2 cg2Var = z06Var.m;
        HostnameVerifier hostnameVerifier = z06Var.n;
        sv4 sv4Var2 = z06Var.o;
        ProxySelector proxySelector = z06Var.p;
        boolean z = z06Var.q;
        SocketFactory socketFactory = z06Var.r;
        SSLSocketFactory sSLSocketFactory = z06Var.s;
        X509TrustManager x509TrustManager = z06Var.t;
        rv4 rv4Var = z06Var.u;
        l46Var2.getClass();
        sv4Var.getClass();
        b61Var.getClass();
        i86Var.getClass();
        fa6Var.getClass();
        cg2Var.getClass();
        hostnameVerifier.getClass();
        sv4Var2.getClass();
        proxySelector.getClass();
        socketFactory.getClass();
        return new z06(z06Var.a, z06Var.b, i3, fw2Var2, l46Var2, i4, i5, i6, sv4Var, b61Var, i86Var, fa6Var, cg2Var, hostnameVerifier, sv4Var2, proxySelector, z, socketFactory, sSLSocketFactory, x509TrustManager, rv4Var);
    }

    public final w56 b(l46 l46Var) {
        l46Var.getClass();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = this.c;
        if (i >= size) {
            ev2.r("Check failed.");
            return null;
        }
        this.v++;
        fw2 fw2Var = this.d;
        if (fw2Var != null) {
            d16 d16VarH = fw2Var.b.h();
            op3 op3Var = l46Var.a;
            d16VarH.getClass();
            op3Var.getClass();
            op3 op3Var2 = d16VarH.i.h;
            if (op3Var.e != op3Var2.e || !oz3.d(op3Var.d, op3Var2.d)) {
                ev2.p("network interceptor ", arrayList.get(i - 1), " must retain the same host and port");
                return null;
            }
            if (this.v != 1) {
                ev2.p("network interceptor ", arrayList.get(i - 1), " must call proceed() exactly once");
                return null;
            }
        }
        int i2 = i + 1;
        z06 z06VarA = a(this, i2, null, l46Var, 2097146);
        xd0 xd0Var = (xd0) arrayList.get(i);
        w56 w56VarB = xd0Var.b(z06VarA);
        if (w56VarB == null) {
            throw new NullPointerException("interceptor " + xd0Var + " returned null");
        }
        if (fw2Var == null || i2 >= arrayList.size() || z06VarA.v == 1) {
            return w56VarB;
        }
        ev2.p("network interceptor ", xd0Var, " must call proceed() exactly once");
        return null;
    }
}
