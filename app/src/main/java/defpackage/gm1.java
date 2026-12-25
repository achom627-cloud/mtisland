package defpackage;

import android.net.ssl.EchConfigList;
import android.os.Build;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gm1 implements b96, gw2 {
    public final t87 a;
    public final zp2 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final o06 h;
    public final d16 i;
    public final z86 j;
    public final List k;
    public final l46 l;
    public final int m;
    public final boolean n;
    public final om2 o;
    public volatile boolean p;
    public Socket q;
    public Socket r;
    public ji3 s;
    public cx5 t;
    public ic1 u;
    public p06 v;

    public gm1(t87 t87Var, zp2 zp2Var, int i, int i2, int i3, int i4, boolean z, o06 o06Var, d16 d16Var, z86 z86Var, List list, l46 l46Var, int i5, boolean z2, om2 om2Var) {
        t87Var.getClass();
        zp2Var.getClass();
        z86Var.getClass();
        this.a = t87Var;
        this.b = zp2Var;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = z;
        this.h = o06Var;
        this.i = d16Var;
        this.j = z86Var;
        this.k = list;
        this.l = l46Var;
        this.m = i5;
        this.n = z2;
        this.o = om2Var;
    }

    public static gm1 l(gm1 gm1Var, z86 z86Var, int i, boolean z, om2 om2Var, int i2) {
        return new gm1(gm1Var.a, gm1Var.b, gm1Var.c, gm1Var.d, gm1Var.e, gm1Var.f, gm1Var.g, gm1Var.h, gm1Var.i, (i2 & 1) != 0 ? gm1Var.j : z86Var, gm1Var.k, gm1Var.l, (i2 & 8) != 0 ? gm1Var.m : i, (i2 & 16) != 0 ? gm1Var.n : z, (i2 & 32) != 0 ? gm1Var.o : om2Var);
    }

    @Override // defpackage.b96
    public final b96 a() {
        return new gm1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
    }

    @Override // defpackage.b96
    public final a96 c() throws Throwable {
        Socket socket = this.q;
        if (socket == null) {
            ev2.o("TCP not connected");
            return null;
        }
        if (e()) {
            ev2.r("already connected");
            return null;
        }
        List list = this.j.a.j;
        this.h.n0.add(this);
        boolean z = false;
        try {
            try {
                if (this.l != null) {
                    a96 a96VarK = k();
                    if (a96VarK.c != null) {
                        this.h.n0.remove(this);
                        Socket socket2 = this.r;
                        if (socket2 != null) {
                            n18.c(socket2);
                        }
                        n18.c(socket);
                        return a96VarK;
                    }
                }
                m8 m8Var = this.j.a;
                if (m8Var.c != null) {
                    ic1 ic1Var = this.u;
                    if (ic1Var == null) {
                        oz3.i("socket");
                        throw null;
                    }
                    if (((k06) ic1Var.W).V.J()) {
                        ic1 ic1Var2 = this.u;
                        if (ic1Var2 == null) {
                            oz3.i("socket");
                            throw null;
                        }
                        if (((i06) ic1Var2.X).V.J()) {
                            this.h.Y.getClass();
                            m8 m8Var2 = this.j.a;
                            SSLSocketFactory sSLSocketFactory = m8Var2.c;
                            op3 op3Var = m8Var2.h;
                            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, op3Var.d, op3Var.e, true);
                            socketCreateSocket.getClass();
                            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
                            gm1 gm1VarO = o(list, sSLSocket);
                            qm1 qm1Var = (qm1) list.get(gm1VarO.m);
                            qm1Var.a(sSLSocket, gm1VarO.n);
                            try {
                                j(sSLSocket, qm1Var);
                                this.h.Y.getClass();
                            } catch (SSLException e) {
                                gm1VarO.n(list, sSLSocket, e);
                                throw e;
                            }
                        }
                    }
                    throw new IOException("TLS tunnel buffered too many bytes!");
                }
                this.r = socket;
                List list2 = m8Var.i;
                cx5 cx5Var = cx5.a0;
                if (!list2.contains(cx5Var)) {
                    cx5Var = cx5.X;
                }
                this.t = cx5Var;
                t87 t87Var = this.a;
                zp2 zp2Var = this.b;
                z86 z86Var = this.j;
                Socket socket3 = this.r;
                socket3.getClass();
                ji3 ji3Var = this.s;
                cx5 cx5Var2 = this.t;
                cx5Var2.getClass();
                ic1 ic1Var3 = this.u;
                if (ic1Var3 == null) {
                    oz3.i("socket");
                    throw null;
                }
                this.b.getClass();
                p06 p06Var = new p06(t87Var, zp2Var, z86Var, socket, socket3, ji3Var, cx5Var2, ic1Var3);
                this.v = p06Var;
                p06Var.i();
                fv2 fv2Var = this.h.Y;
                z86 z86Var2 = this.j;
                InetSocketAddress inetSocketAddress = z86Var2.c;
                Proxy proxy = z86Var2.b;
                fv2Var.getClass();
                inetSocketAddress.getClass();
                proxy.getClass();
                try {
                    a96 a96Var = new a96(this, (Throwable) null, 6);
                    this.h.n0.remove(this);
                    return a96Var;
                } catch (IOException e2) {
                    e = e2;
                    z = true;
                    fv2 fv2Var2 = this.h.Y;
                    z86 z86Var3 = this.j;
                    InetSocketAddress inetSocketAddress2 = z86Var3.c;
                    Proxy proxy2 = z86Var3.b;
                    fv2Var2.getClass();
                    inetSocketAddress2.getClass();
                    proxy2.getClass();
                    this.b.getClass();
                    this.j.getClass();
                    a96 a96Var2 = new a96(this, (gm1) null, e);
                    this.h.n0.remove(this);
                    if (!z) {
                        Socket socket4 = this.r;
                        if (socket4 != null) {
                            n18.c(socket4);
                        }
                        n18.c(socket);
                    }
                    return a96Var2;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    this.h.n0.remove(this);
                    if (!z) {
                        Socket socket5 = this.r;
                        if (socket5 != null) {
                            n18.c(socket5);
                        }
                        n18.c(socket);
                    }
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // defpackage.b96
    public final void cancel() {
        this.p = true;
        Socket socket = this.q;
        if (socket != null) {
            n18.c(socket);
        }
    }

    @Override // defpackage.b96
    public final p06 d() {
        zm4 zm4Var = this.h.U.A;
        z86 z86Var = this.j;
        synchronized (zm4Var) {
            z86Var.getClass();
            ((LinkedHashSet) zm4Var.U).remove(z86Var);
        }
        p06 p06Var = this.v;
        p06Var.getClass();
        this.j.getClass();
        w66 w66VarD = this.i.d(this, this.k);
        if (w66VarD != null) {
            return w66VarD.a;
        }
        synchronized (p06Var) {
            zp2 zp2Var = this.b;
            zp2Var.getClass();
            TimeZone timeZone = n18.a;
            ((ConcurrentLinkedQueue) zp2Var.d).add(p06Var);
            ((s87) zp2Var.b).d((q06) zp2Var.c, 0L);
            this.h.b(p06Var);
        }
        this.h.Y.getClass();
        return p06Var;
    }

    @Override // defpackage.b96
    public final boolean e() {
        return this.t != null;
    }

    @Override // defpackage.gw2
    public final z86 f() {
        return this.j;
    }

    @Override // defpackage.b96
    public final a96 g() {
        Socket socket;
        Socket socket2;
        if (this.q != null) {
            ev2.r("TCP already connected");
            return null;
        }
        this.h.n0.add(this);
        boolean z = false;
        try {
            try {
                fv2 fv2Var = this.h.Y;
                z86 z86Var = this.j;
                InetSocketAddress inetSocketAddress = z86Var.c;
                Proxy proxy = z86Var.b;
                fv2Var.getClass();
                inetSocketAddress.getClass();
                proxy.getClass();
                this.b.getClass();
                this.j.getClass();
                i();
                z = true;
                a96 a96Var = new a96(this, (Throwable) null, 6);
                this.h.n0.remove(this);
                return a96Var;
            } catch (IOException e) {
                z86 z86Var2 = this.j;
                z86Var2.a.getClass();
                if (z86Var2.b.type() != Proxy.Type.DIRECT) {
                    m8 m8Var = this.j.a;
                    m8Var.g.connectFailed(m8Var.h.g(), this.j.b.address(), e);
                }
                fv2 fv2Var2 = this.h.Y;
                z86 z86Var3 = this.j;
                InetSocketAddress inetSocketAddress2 = z86Var3.c;
                Proxy proxy2 = z86Var3.b;
                fv2Var2.getClass();
                inetSocketAddress2.getClass();
                proxy2.getClass();
                this.b.getClass();
                this.j.getClass();
                a96 a96Var2 = new a96(this, e, 2);
                this.h.n0.remove(this);
                if (!z && (socket = this.q) != null) {
                    n18.c(socket);
                }
                return a96Var2;
            }
        } catch (Throwable th) {
            this.h.n0.remove(this);
            if (!z && (socket2 = this.q) != null) {
                n18.c(socket2);
            }
            throw th;
        }
    }

    public final void i() throws IOException {
        Socket socketCreateSocket;
        Proxy.Type type = this.j.b.type();
        int i = type == null ? -1 : fm1.a[type.ordinal()];
        if (i == 1 || i == 2) {
            socketCreateSocket = this.j.a.b.createSocket();
            socketCreateSocket.getClass();
        } else {
            socketCreateSocket = new Socket(this.j.b);
        }
        this.q = socketCreateSocket;
        if (this.p) {
            e83.i("canceled");
            return;
        }
        socketCreateSocket.setSoTimeout(this.f);
        try {
            kb kbVar = xl5.a;
            kb kbVar2 = xl5.a;
            InetSocketAddress inetSocketAddress = this.j.c;
            int i2 = this.e;
            kbVar2.getClass();
            inetSocketAddress.getClass();
            socketCreateSocket.connect(inetSocketAddress, i2);
            try {
                this.u = new ic1(new gh5(socketCreateSocket));
            } catch (NullPointerException e) {
                if (oz3.d(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.j.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void j(SSLSocket sSLSocket, qm1 qm1Var) {
        cx5 cx5VarE;
        Object obj;
        Object obj2;
        m8 m8Var = this.j.a;
        try {
            int i = 0;
            String strA = null;
            if (qm1Var.b) {
                kb kbVar = xl5.a;
                kb kbVar2 = xl5.a;
                String str = m8Var.h.d;
                List list = m8Var.i;
                ic0 ic0Var = this.j.d;
                kbVar2.getClass();
                list.getClass();
                ArrayList arrayList = kbVar2.c;
                int size = arrayList.size();
                int i2 = 0;
                do {
                    if (i2 >= size) {
                        obj2 = null;
                        break;
                    } else {
                        obj2 = arrayList.get(i2);
                        i2++;
                    }
                } while (!((zw6) obj2).b(sSLSocket));
                zw6 zw6Var = (zw6) obj2;
                if (zw6Var != null) {
                    zw6Var.c(sSLSocket, str, list, ic0Var);
                }
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            session.getClass();
            ji3 ji3VarB = t2a.b(session);
            HostnameVerifier hostnameVerifier = m8Var.d;
            hostnameVerifier.getClass();
            if (!hostnameVerifier.verify(m8Var.h.d, session)) {
                List listA = ji3VarB.a();
                if (listA.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + m8Var.h.d + " not verified (no certificates)");
                }
                Object obj3 = listA.get(0);
                obj3.getClass();
                X509Certificate x509Certificate = (X509Certificate) obj3;
                StringBuilder sb = new StringBuilder();
                sb.append("\n            |Hostname ");
                sb.append(m8Var.h.d);
                sb.append(" not verified:\n            |    certificate: ");
                b61 b61Var = b61.c;
                ic0 ic0Var2 = ic0.X;
                byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                encoded.getClass();
                sb.append("sha256/".concat(cn2.w(encoded).c("SHA-256").a()));
                sb.append("\n            |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n            |    subjectAltNames: ");
                sb.append(df1.U(x95.a(x509Certificate, 7), x95.a(x509Certificate, 2)));
                sb.append("\n            ");
                throw new SSLPeerUnverifiedException(s27.h(sb.toString()));
            }
            b61 b61Var2 = m8Var.e;
            b61Var2.getClass();
            this.s = new ji3(ji3VarB.a, ji3VarB.b, ji3VarB.c, new e5(13, b61Var2, ji3VarB, m8Var));
            m8Var.h.d.getClass();
            Iterator it = b61Var2.a.iterator();
            if (it.hasNext()) {
                kq5.z(it.next());
                throw null;
            }
            if (qm1Var.b) {
                kb kbVar3 = xl5.a;
                kb kbVar4 = xl5.a;
                kbVar4.getClass();
                ArrayList arrayList2 = kbVar4.c;
                int size2 = arrayList2.size();
                do {
                    if (i >= size2) {
                        obj = null;
                        break;
                    } else {
                        obj = arrayList2.get(i);
                        i++;
                    }
                } while (!((zw6) obj).b(sSLSocket));
                zw6 zw6Var2 = (zw6) obj;
                if (zw6Var2 != null) {
                    strA = zw6Var2.a(sSLSocket);
                }
            }
            this.r = sSLSocket;
            this.u = new ic1(new gh5(sSLSocket));
            if (strA != null) {
                cx5.V.getClass();
                cx5VarE = lo8.e(strA);
            } else {
                cx5VarE = cx5.X;
            }
            this.t = cx5VarE;
            kb kbVar5 = xl5.a;
            xl5.a.getClass();
        } catch (Throwable th) {
            kb kbVar6 = xl5.a;
            xl5.a.getClass();
            n18.c(sSLSocket);
            throw th;
        }
    }

    public final a96 k() throws IOException {
        l46 l46Var = this.l;
        l46Var.getClass();
        z86 z86Var = this.j;
        String str = "CONNECT " + n18.h(z86Var.a.h, true) + " HTTP/1.1";
        ic1 ic1Var = this.u;
        if (ic1Var == null) {
            oz3.i("socket");
            throw null;
        }
        dm3 dm3Var = new dm3(null, this, ic1Var);
        ic1 ic1Var2 = this.u;
        if (ic1Var2 == null) {
            oz3.i("socket");
            throw null;
        }
        cf7 cf7VarJ = ((k06) ic1Var2.W).U.j();
        long j = this.c;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        cf7VarJ.g(j, timeUnit);
        ic1 ic1Var3 = this.u;
        if (ic1Var3 == null) {
            oz3.i("socket");
            throw null;
        }
        ((i06) ic1Var3.X).U.j().g(this.d, timeUnit);
        dm3Var.l(l46Var.c, str);
        dm3Var.c();
        v56 v56VarJ = dm3Var.j(false);
        v56VarJ.getClass();
        v56VarJ.a = l46Var;
        w56 w56VarA = v56VarJ.a();
        int i = w56VarA.X;
        long jE = n18.e(w56VarA);
        if (jE != -1) {
            bm3 bm3VarK = dm3Var.k(w56VarA.U.a, jE);
            n18.f(bm3VarK, Integer.MAX_VALUE);
            bm3VarK.close();
        }
        if (i == 200) {
            return new a96(this, (Throwable) null, 6);
        }
        if (i != 407) {
            e83.i(kq5.n("Unexpected response code for CONNECT: ", i));
            return null;
        }
        z86Var.a.f.getClass();
        e83.i("Failed to authenticate with proxy");
        return null;
    }

    public final gm1 m(List list, SSLSocket sSLSocket) {
        String[] strArr;
        String[] strArr2;
        int i = this.m;
        int size = list.size();
        for (int i2 = i + 1; i2 < size; i2++) {
            qm1 qm1Var = (qm1) list.get(i2);
            qm1Var.getClass();
            if (qm1Var.a && (((strArr = qm1Var.d) == null || l18.f(strArr, sSLSocket.getEnabledProtocols(), rz4.b)) && ((strArr2 = qm1Var.c) == null || l18.f(strArr2, sSLSocket.getEnabledCipherSuites(), gb1.c)))) {
                return l(this, null, i2, i != -1, null, 39);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    public final gm1 n(List list, SSLSocket sSLSocket, SSLException sSLException) throws pm2 {
        om2 om2Var;
        String publicHostname;
        ic0 ic0VarW;
        byte[] bytes;
        list.getClass();
        if (this.o == null) {
            kb kbVar = xl5.a;
            xl5.a.getClass();
            if (Build.VERSION.SDK_INT < 37 || !jb.f(sSLException) || (publicHostname = jb.c(sSLException).getPublicHostname()) == null) {
                om2Var = null;
            } else {
                p26 p26Var = om2.c;
                EchConfigList retryConfigList = jb.c(sSLException).getRetryConfigList();
                if (retryConfigList == null || (bytes = retryConfigList.toBytes()) == null) {
                    ic0VarW = null;
                } else {
                    ic0 ic0Var = ic0.X;
                    ic0VarW = cn2.w(bytes);
                }
                String strB = j18.b(publicHostname);
                if (strB == null || j18.a.c(strB) || om2.c.c(strB)) {
                    om2Var = null;
                } else {
                    om2Var = new om2(ic0VarW, publicHostname);
                }
            }
            if (om2Var != null) {
                HostnameVerifier hostnameVerifier = this.j.a.d;
                hostnameVerifier.getClass();
                if (!hostnameVerifier.verify(om2Var.a, sSLSocket.getSession())) {
                    throw new pm2(kq5.q(new StringBuilder("public_name '"), om2Var.a, "' not verified"), sSLException);
                }
                z86 z86Var = this.j;
                return l(this, new z86(z86Var.a, z86Var.b, z86Var.c, om2Var.b), 0, false, om2Var, 30);
            }
            if (this.g && ((!(sSLException instanceof SSLHandshakeException) || !(sSLException.getCause() instanceof CertificateException)) && !(sSLException instanceof SSLPeerUnverifiedException))) {
                return m(list, sSLSocket);
            }
        }
        return null;
    }

    public final gm1 o(List list, SSLSocket sSLSocket) throws UnknownServiceException {
        list.getClass();
        if (this.m != -1) {
            return this;
        }
        gm1 gm1VarM = m(list, sSLSocket);
        if (gm1VarM != null) {
            return gm1VarM;
        }
        StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb.append(this.n);
        sb.append(", modes=");
        sb.append(list);
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        enabledProtocols.getClass();
        String string = Arrays.toString(enabledProtocols);
        string.getClass();
        sb.append(", supported protocols=");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    @Override // defpackage.gw2
    public final void b(o06 o06Var, IOException iOException) {
    }

    @Override // defpackage.gw2
    public final void h() {
    }
}
