package defpackage;

import android.security.NetworkSecurityPolicy;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d16 {
    public final t87 a;
    public final zp2 b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final boolean g;
    public final boolean h;
    public final m8 i;
    public final zm4 j;
    public final o06 k;
    public final boolean l;
    public ts8 m;
    public a16 n;
    public z86 o;
    public final rs p;

    public d16(t87 t87Var, zp2 zp2Var, int i, int i2, int i3, int i4, boolean z, boolean z2, m8 m8Var, zm4 zm4Var, o06 o06Var, l46 l46Var) {
        t87Var.getClass();
        zp2Var.getClass();
        zm4Var.getClass();
        this.a = t87Var;
        this.b = zp2Var;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = z;
        this.h = z2;
        this.i = m8Var;
        this.j = zm4Var;
        this.k = o06Var;
        this.l = !oz3.d(l46Var.b, "GET");
        this.p = new rs();
    }

    public final boolean a(p06 p06Var) {
        a16 a16Var;
        z86 z86Var;
        if (this.p.isEmpty() && this.o == null) {
            if (p06Var != null) {
                synchronized (p06Var) {
                    z86Var = null;
                    if (p06Var.l == 0 && p06Var.j && n18.a(p06Var.c.a.h, this.i.h)) {
                        z86Var = p06Var.c;
                    }
                }
                if (z86Var != null) {
                    this.o = z86Var;
                    return true;
                }
            }
            ts8 ts8Var = this.m;
            if ((ts8Var == null || ts8Var.b >= ((ArrayList) ts8Var.c).size()) && (a16Var = this.n) != null) {
                return a16Var.a();
            }
        }
        return true;
    }

    public final b96 b() {
        Socket socketJ;
        w66 w66Var;
        gm1 gm1VarC;
        String hostAddress;
        int port;
        List<z86> listF;
        boolean zContains;
        p06 p06Var = this.k.d0;
        if (p06Var == null) {
            w66Var = null;
        } else {
            boolean zG = p06Var.g(this.l);
            synchronized (p06Var) {
                boolean z = p06Var.j;
                try {
                    if (!zG) {
                        p06Var.j = true;
                        socketJ = this.k.j();
                    } else if (!z) {
                        op3 op3Var = p06Var.c.a.h;
                        op3Var.getClass();
                        op3 op3Var2 = this.i.h;
                        socketJ = !(op3Var.e == op3Var2.e && oz3.d(op3Var.d, op3Var2.d)) ? this.k.j() : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.k.d0 == null) {
                if (socketJ != null) {
                    n18.c(socketJ);
                }
                this.k.Y.getClass();
                w66Var = null;
            } else {
                if (socketJ != null) {
                    ev2.r("Check failed.");
                    return null;
                }
                w66Var = new w66(p06Var);
            }
        }
        if (w66Var != null) {
            return w66Var;
        }
        w66 w66VarD = d(null, null);
        if (w66VarD != null) {
            return w66VarD;
        }
        if (!this.p.isEmpty()) {
            return (b96) this.p.removeFirst();
        }
        z86 z86Var = this.o;
        if (z86Var != null) {
            this.o = null;
            gm1VarC = c(z86Var, null);
        } else {
            ts8 ts8Var = this.m;
            if (ts8Var == null || ts8Var.b >= ((ArrayList) ts8Var.c).size()) {
                a16 a16Var = this.n;
                if (a16Var == null) {
                    a16Var = new a16(this.i, this.j, this.k, this.h);
                    this.n = a16Var;
                }
                if (!a16Var.a()) {
                    e83.i("exhausted all routes");
                    return null;
                }
                if (!a16Var.a()) {
                    e83.b();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                while (a16Var.W < ((List) a16Var.V).size()) {
                    if (a16Var.W >= ((List) a16Var.V).size()) {
                        throw new SocketException("No route to " + ((m8) a16Var.X).h.d + "; exhausted proxy configurations: " + ((List) a16Var.V));
                    }
                    List list = (List) a16Var.V;
                    int i = a16Var.W;
                    a16Var.W = i + 1;
                    Proxy proxy = (Proxy) list.get(i);
                    if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                        op3 op3Var3 = ((m8) a16Var.X).h;
                        hostAddress = op3Var3.d;
                        port = op3Var3.e;
                    } else {
                        SocketAddress socketAddressAddress = proxy.address();
                        if (!(socketAddressAddress instanceof InetSocketAddress)) {
                            e83.v(socketAddressAddress.getClass(), "Proxy.address() is not an InetSocketAddress: ");
                            return null;
                        }
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                        InetAddress address = inetSocketAddress.getAddress();
                        if (address == null) {
                            hostAddress = inetSocketAddress.getHostName();
                            hostAddress.getClass();
                        } else {
                            hostAddress = address.getHostAddress();
                            hostAddress.getClass();
                        }
                        port = inetSocketAddress.getPort();
                    }
                    if (1 > port || port >= 65536) {
                        throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                    }
                    if (proxy.type() == Proxy.Type.SOCKS) {
                        m8 m8Var = (m8) a16Var.X;
                        InetSocketAddress inetSocketAddressCreateUnresolved = InetSocketAddress.createUnresolved(hostAddress, port);
                        inetSocketAddressCreateUnresolved.getClass();
                        listF = qz8.k(new z86(m8Var, proxy, inetSocketAddressCreateUnresolved, null));
                    } else {
                        p26 p26Var = j18.a;
                        hostAddress.getClass();
                        if (j18.a.c(hostAddress)) {
                            listF = qz8.k(new z86((m8) a16Var.X, proxy, new InetSocketAddress(InetAddress.getByName(hostAddress), port), null));
                        } else {
                            ((o06) a16Var.Z).Y.getClass();
                            ((m8) a16Var.X).a.b(new bg2(hostAddress, (oz3.d(((m8) a16Var.X).h.a, "https") || port != 80) ? port : -1));
                            List listA = ((m8) a16Var.X).a.a(hostAddress);
                            ArrayList arrayList2 = new ArrayList(ye1.r(listA, 10));
                            Iterator it = listA.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(new z86((m8) a16Var.X, proxy, new InetSocketAddress((InetAddress) it.next(), port), null));
                            }
                            if (arrayList2.isEmpty()) {
                                throw new UnknownHostException(((m8) a16Var.X).a + " returned no addresses for " + hostAddress);
                            }
                            fv2 fv2Var = ((o06) a16Var.Z).Y;
                            ArrayList arrayList3 = new ArrayList(ye1.r(arrayList2, 10));
                            int size = arrayList2.size();
                            int i2 = 0;
                            while (i2 < size) {
                                Object obj = arrayList2.get(i2);
                                i2++;
                                arrayList3.add(((z86) obj).c.getAddress());
                            }
                            fv2Var.getClass();
                            ArrayList arrayList4 = new ArrayList();
                            int size2 = arrayList2.size();
                            int i3 = 0;
                            while (i3 < size2) {
                                Object obj2 = arrayList2.get(i3);
                                i3++;
                                if (((z86) obj2).d != null) {
                                    arrayList4.add(obj2);
                                }
                            }
                            boolean zIsEmpty = arrayList4.isEmpty();
                            ArrayList arrayList5 = arrayList4;
                            if (zIsEmpty) {
                                arrayList5 = arrayList2;
                            }
                            listF = arrayList5;
                            if (a16Var.U) {
                                int size3 = arrayList5.size();
                                listF = arrayList5;
                                if (size3 >= 2) {
                                    ArrayList arrayList6 = new ArrayList();
                                    ArrayList arrayList7 = new ArrayList();
                                    int size4 = arrayList5.size();
                                    int i4 = 0;
                                    while (i4 < size4) {
                                        Object obj3 = arrayList5.get(i4);
                                        i4++;
                                        if (((z86) obj3).c.getAddress() instanceof Inet6Address) {
                                            arrayList6.add(obj3);
                                        } else {
                                            arrayList7.add(obj3);
                                        }
                                    }
                                    listF = arrayList5;
                                    if (!arrayList6.isEmpty()) {
                                        listF = arrayList5;
                                        if (!arrayList7.isEmpty()) {
                                            byte[] bArr = l18.a;
                                            Iterator it2 = arrayList6.iterator();
                                            Iterator it3 = arrayList7.iterator();
                                            pd4 pd4VarG = qz8.g();
                                            while (true) {
                                                if (!it2.hasNext() && !it3.hasNext()) {
                                                    break;
                                                }
                                                if (it2.hasNext()) {
                                                    pd4VarG.add(it2.next());
                                                }
                                                if (it3.hasNext()) {
                                                    pd4VarG.add(it3.next());
                                                }
                                            }
                                            listF = qz8.f(pd4VarG);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    for (z86 z86Var2 : listF) {
                        zm4 zm4Var = (zm4) a16Var.Y;
                        synchronized (zm4Var) {
                            z86Var2.getClass();
                            zContains = ((LinkedHashSet) zm4Var.U).contains(z86Var2);
                        }
                        if (zContains) {
                            ((ArrayList) a16Var.a0).add(z86Var2);
                        } else {
                            arrayList.add(z86Var2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        break;
                    }
                }
                if (arrayList.isEmpty()) {
                    df1.w(arrayList, (ArrayList) a16Var.a0);
                    ((ArrayList) a16Var.a0).clear();
                }
                ts8 ts8Var2 = new ts8(12, arrayList);
                this.m = ts8Var2;
                if (this.k.l0) {
                    e83.i("Canceled");
                    return null;
                }
                if (ts8Var2.b >= arrayList.size()) {
                    e83.b();
                    return null;
                }
                int i5 = ts8Var2.b;
                ts8Var2.b = i5 + 1;
                gm1VarC = c((z86) arrayList.get(i5), arrayList);
            } else {
                int i6 = ts8Var.b;
                ArrayList arrayList8 = (ArrayList) ts8Var.c;
                if (i6 >= arrayList8.size()) {
                    e83.b();
                    return null;
                }
                int i7 = ts8Var.b;
                ts8Var.b = i7 + 1;
                gm1VarC = c((z86) arrayList8.get(i7), null);
            }
        }
        w66 w66VarD2 = d(gm1VarC, gm1VarC.k);
        return w66VarD2 != null ? w66VarD2 : gm1VarC;
    }

    public final gm1 c(z86 z86Var, ArrayList arrayList) throws UnknownServiceException {
        cx5 cx5Var = cx5.a0;
        z86Var.getClass();
        m8 m8Var = z86Var.a;
        if (m8Var.c == null) {
            if (!m8Var.j.contains(qm1.f)) {
                throw new UnknownServiceException("CLEARTEXT communication not enabled for client");
            }
            String str = z86Var.a.h.d;
            kb kbVar = xl5.a;
            xl5.a.getClass();
            str.getClass();
            if (!NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str)) {
                throw new UnknownServiceException(kq5.o("CLEARTEXT communication to ", str, " not permitted by network security policy"));
            }
        } else if (m8Var.i.contains(cx5Var)) {
            throw new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS");
        }
        l46 l46Var = null;
        if (z86Var.b.type() == Proxy.Type.HTTP) {
            m8 m8Var2 = z86Var.a;
            if (m8Var2.c != null || m8Var2.i.contains(cx5Var)) {
                kf1 kf1Var = new kf1(12);
                op3 op3Var = z86Var.a.h;
                op3Var.getClass();
                kf1Var.V = op3Var;
                kf1Var.H("CONNECT", null);
                m8 m8Var3 = z86Var.a;
                kf1Var.F("Host", n18.h(m8Var3.h, true));
                kf1Var.F("Proxy-Connection", "Keep-Alive");
                kf1Var.F("User-Agent", "okhttp/5.5.0");
                l46Var = new l46(kf1Var);
                y56 y56Var = z56.U;
                ArrayList arrayList2 = new ArrayList(20);
                a69.f("Proxy-Authenticate");
                a69.g("OkHttp-Preemptive", "Proxy-Authenticate");
                int i = 0;
                while (i < arrayList2.size()) {
                    if ("Proxy-Authenticate".equalsIgnoreCase((String) arrayList2.get(i))) {
                        arrayList2.remove(i);
                        arrayList2.remove(i);
                        i -= 2;
                    }
                    i += 2;
                }
                arrayList2.add("Proxy-Authenticate");
                arrayList2.add(r27.Z("OkHttp-Preemptive").toString());
                new gj3((String[]) arrayList2.toArray(new String[0]));
                y56Var.getClass();
                m8Var3.f.getClass();
            }
        }
        return new gm1(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.k, this, z86Var, arrayList, l46Var, -1, false, null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x0036, B:22:0x0043, B:25:0x004a), top: B:51:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x0036, B:22:0x0043, B:25:0x004a), top: B:51:0x0036 }] */
    public final w66 d(gm1 gm1Var, List list) {
        p06 p06Var;
        boolean z;
        Socket socketJ;
        zp2 zp2Var = this.b;
        boolean z2 = this.l;
        m8 m8Var = this.i;
        o06 o06Var = this.k;
        boolean z3 = gm1Var != null && gm1Var.e();
        zp2Var.getClass();
        Iterator it = ((ConcurrentLinkedQueue) zp2Var.d).iterator();
        it.getClass();
        while (true) {
            if (!it.hasNext()) {
                p06Var = null;
                break;
            }
            p06Var = (p06) it.next();
            p06Var.getClass();
            synchronized (p06Var) {
                if (z3) {
                    try {
                        if (!(p06Var.i != null)) {
                            z = false;
                        } else if (p06Var.e(m8Var, list)) {
                            o06Var.b(p06Var);
                            z = true;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (p06Var.e(m8Var, list)) {
                    z = false;
                } else {
                    o06Var.b(p06Var);
                    z = true;
                }
            }
            if (z) {
                if (p06Var.g(z2)) {
                    break;
                }
                synchronized (p06Var) {
                    p06Var.j = true;
                    socketJ = o06Var.j();
                }
                if (socketJ != null) {
                    n18.c(socketJ);
                }
            }
        }
        if (p06Var == null) {
            return null;
        }
        if (gm1Var != null) {
            this.o = gm1Var.j;
            Socket socket = gm1Var.r;
            if (socket != null) {
                n18.c(socket);
            }
        }
        this.k.Y.getClass();
        return new w66(p06Var);
    }
}
