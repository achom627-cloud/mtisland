package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.StrictMode;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z95 {
    public static final List D = n18.j(new cx5[]{cx5.Z, cx5.X});
    public static final List E = n18.j(new qm1[]{qm1.e, qm1.f});
    public final zm4 A;
    public final t87 B;
    public final i86 C;
    public final gh5 a;
    public final List b;
    public final List c;
    public final b66 d;
    public final boolean e;
    public final boolean f;
    public final sv4 g;
    public final boolean h;
    public final boolean i;
    public final fa6 j;
    public final zf2 k;
    public final ProxySelector l;
    public final sv4 m;
    public final SocketFactory n;
    public final SSLSocketFactory o;
    public final X509TrustManager p;
    public final List q;
    public final List r;
    public final x95 s;
    public final b61 t;
    public final rv4 u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final long z;

    public z95(y95 y95Var) throws NoSuchAlgorithmException, KeyStoreException {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        this.a = y95Var.a;
        this.b = n18.i(y95Var.c);
        this.c = n18.i(y95Var.d);
        this.d = y95Var.e;
        this.e = y95Var.f;
        this.f = y95Var.g;
        this.g = y95Var.h;
        this.h = y95Var.i;
        this.i = y95Var.j;
        this.j = y95Var.k;
        this.k = y95Var.l;
        ProxySelector proxySelector = y95Var.m;
        if (proxySelector == null && (proxySelector = ProxySelector.getDefault()) == null) {
            proxySelector = p85.a;
        }
        this.l = proxySelector;
        this.m = y95Var.n;
        this.n = y95Var.o;
        List list = y95Var.r;
        this.q = list;
        this.r = y95Var.s;
        this.s = y95Var.t;
        this.v = y95Var.w;
        this.w = y95Var.x;
        this.x = y95Var.y;
        this.y = y95Var.z;
        this.z = y95Var.A;
        zm4 zm4Var = y95Var.B;
        this.A = zm4Var == null ? new zm4(11) : zm4Var;
        t87 t87Var = y95Var.C;
        this.B = t87Var == null ? t87.l : t87Var;
        i86 i86Var = y95Var.b;
        if (i86Var == null) {
            i86Var = new i86(18);
            y95Var.b = i86Var;
        }
        this.C = i86Var;
        if (list != null && list.isEmpty()) {
            this.o = null;
            this.u = null;
            this.p = null;
            this.t = b61.c;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.o = null;
                this.u = null;
                this.p = null;
                this.t = b61.c;
                break;
            }
            if (((qm1) it.next()).a) {
                SSLSocketFactory sSLSocketFactory = y95Var.p;
                if (sSLSocketFactory != null) {
                    this.o = sSLSocketFactory;
                    rv4 rv4Var = y95Var.v;
                    rv4Var.getClass();
                    this.u = rv4Var;
                    X509TrustManager x509TrustManager = y95Var.q;
                    x509TrustManager.getClass();
                    this.p = x509TrustManager;
                    b61 b61Var = y95Var.u;
                    b61Var.getClass();
                    this.t = oz3.d(b61Var.b, rv4Var) ? b61Var : new b61(b61Var.a, rv4Var);
                    break;
                }
                kb kbVar = xl5.a;
                xl5.a.getClass();
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                trustManagers.getClass();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager x509TrustManager2 = (X509TrustManager) trustManager;
                        this.p = x509TrustManager2;
                        xl5.a.getClass();
                        try {
                            StrictMode.noteSlowCall("newSSLContext");
                            SSLContext sSLContext = SSLContext.getInstance("TLS");
                            sSLContext.getClass();
                            sSLContext.init(null, new TrustManager[]{x509TrustManager2}, null);
                            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
                            socketFactory.getClass();
                            this.o = socketFactory;
                            xl5.a.getClass();
                            try {
                                x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager2);
                            } catch (IllegalArgumentException unused) {
                                x509TrustManagerExtensions = null;
                            }
                            rv4 ccVar = x509TrustManagerExtensions != null ? new cc(x509TrustManager2, x509TrustManagerExtensions) : null;
                            if (ccVar == null) {
                                StrictMode.noteSlowCall("buildTrustRootIndex");
                                X509Certificate[] acceptedIssuers = x509TrustManager2.getAcceptedIssuers();
                                ccVar = new x10(new r20((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length)));
                            }
                            this.u = ccVar;
                            b61 b61Var2 = y95Var.u;
                            b61Var2.getClass();
                            this.t = oz3.d(b61Var2.b, ccVar) ? b61Var2 : new b61(b61Var2.a, ccVar);
                            break;
                        } catch (GeneralSecurityException e) {
                            throw new AssertionError("No System TLS: " + e, e);
                        }
                    }
                }
                String string = Arrays.toString(trustManagers);
                string.getClass();
                e83.f("Unexpected default trust managers: ".concat(string));
                throw null;
            }
        }
        X509TrustManager x509TrustManager3 = this.p;
        rv4 rv4Var2 = this.u;
        SSLSocketFactory sSLSocketFactory2 = this.o;
        List list2 = this.c;
        List list3 = this.b;
        list3.getClass();
        if (list3.contains(null)) {
            e83.t(list3, "Null interceptor: ");
            throw null;
        }
        list2.getClass();
        if (list2.contains(null)) {
            e83.t(list2, "Null network interceptor: ");
            throw null;
        }
        List list4 = this.q;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((qm1) it2.next()).a) {
                    if (sSLSocketFactory2 == null) {
                        ev2.r("sslSocketFactory == null");
                        throw null;
                    }
                    if (rv4Var2 == null) {
                        ev2.r("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManager3 != null) {
                        return;
                    }
                    ev2.r("x509TrustManager == null");
                    throw null;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            ev2.r("Check failed.");
            throw null;
        }
        if (rv4Var2 != null) {
            ev2.r("Check failed.");
            throw null;
        }
        if (x509TrustManager3 != null) {
            ev2.r("Check failed.");
            throw null;
        }
        if (oz3.d(this.t, b61.c)) {
            return;
        }
        ev2.r("Check failed.");
        throw null;
    }
}
