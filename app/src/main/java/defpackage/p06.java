package defpackage;

import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p06 extends jm3 implements gw2 {
    public final t87 b;
    public final z86 c;
    public final Socket d;
    public final Socket e;
    public final ji3 f;
    public final cx5 g;
    public final ic1 h;
    public km3 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ArrayList p;
    public long q;

    public p06(t87 t87Var, zp2 zp2Var, z86 z86Var, Socket socket, Socket socket2, ji3 ji3Var, cx5 cx5Var, ic1 ic1Var) {
        t87Var.getClass();
        zp2Var.getClass();
        z86Var.getClass();
        socket.getClass();
        socket2.getClass();
        cx5Var.getClass();
        ic1Var.getClass();
        this.b = t87Var;
        this.c = z86Var;
        this.d = socket;
        this.e = socket2;
        this.f = ji3Var;
        this.g = cx5Var;
        this.h = ic1Var;
        this.o = 1;
        this.p = new ArrayList();
        this.q = Long.MAX_VALUE;
    }

    public static void d(z95 z95Var, z86 z86Var, IOException iOException) {
        z86Var.getClass();
        iOException.getClass();
        if (z86Var.b.type() != Proxy.Type.DIRECT) {
            m8 m8Var = z86Var.a;
            m8Var.g.connectFailed(m8Var.h.g(), z86Var.b.address(), iOException);
        }
        zm4 zm4Var = z95Var.A;
        synchronized (zm4Var) {
            ((LinkedHashSet) zm4Var.U).add(z86Var);
        }
    }

    @Override // defpackage.jm3
    public final void a(km3 km3Var, ym6 ym6Var) {
        ym6Var.getClass();
        synchronized (this) {
            this.o = (ym6Var.a & 8) != 0 ? ym6Var.b[3] : Integer.MAX_VALUE;
        }
    }

    @Override // defpackage.gw2
    public final void b(o06 o06Var, IOException iOException) {
        synchronized (this) {
            try {
                if (!(iOException instanceof w17)) {
                    if (!(this.i != null) || (iOException instanceof om1)) {
                        this.j = true;
                        if (this.m == 0) {
                            if (iOException != null) {
                                d(o06Var.U, this.c, iOException);
                            }
                            this.l++;
                        }
                    }
                } else if (((w17) iOException).U == pt2.a0) {
                    int i = this.n + 1;
                    this.n = i;
                    if (i > 1) {
                        this.j = true;
                        this.l++;
                    }
                } else if (((w17) iOException).U != pt2.b0 || !o06Var.l0) {
                    this.j = true;
                    this.l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jm3
    public final void c(rm3 rm3Var) {
        rm3Var.c(pt2.a0, null);
    }

    @Override // defpackage.gw2
    public final void cancel() {
        n18.c(this.d);
    }

    public final boolean e(m8 m8Var, List list) {
        op3 op3Var = m8Var.h;
        TimeZone timeZone = n18.a;
        if (this.p.size() < this.o && !this.j) {
            z86 z86Var = this.c;
            m8 m8Var2 = z86Var.a;
            m8 m8Var3 = z86Var.a;
            if (m8Var2.a(m8Var)) {
                String str = op3Var.d;
                String str2 = op3Var.d;
                if (!oz3.d(str, m8Var3.h.d)) {
                    if (this.i != null && list != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            z86 z86Var2 = (z86) it.next();
                            Proxy.Type type = z86Var2.b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && z86Var.b.type() == type2 && oz3.d(z86Var.c, z86Var2.c)) {
                                if (m8Var.d != x95.a) {
                                    break;
                                }
                                TimeZone timeZone2 = n18.a;
                                op3 op3Var2 = m8Var3.h;
                                if (op3Var.e != op3Var2.e) {
                                    break;
                                }
                                boolean zD = oz3.d(str2, op3Var2.d);
                                ji3 ji3Var = this.f;
                                if (!zD) {
                                    if (!this.k && ji3Var != null) {
                                        List listA = ji3Var.a();
                                        if (!listA.isEmpty()) {
                                            Object obj = listA.get(0);
                                            obj.getClass();
                                            if (!x95.c(str2, (X509Certificate) obj)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    b61 b61Var = m8Var.e;
                                    b61Var.getClass();
                                    ji3Var.getClass();
                                    List listA2 = ji3Var.a();
                                    str2.getClass();
                                    listA2.getClass();
                                    Iterator it2 = b61Var.a.iterator();
                                    if (!it2.hasNext()) {
                                        return true;
                                    }
                                    kq5.z(it2.next());
                                    throw null;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.gw2
    public final z86 f() {
        return this.c;
    }

    public final boolean g(boolean z) {
        long j;
        TimeZone timeZone = n18.a;
        long jNanoTime = System.nanoTime();
        if (this.d.isClosed() || this.e.isClosed() || this.e.isInputShutdown() || this.e.isOutputShutdown()) {
            return false;
        }
        km3 km3Var = this.i;
        if (km3Var != null) {
            synchronized (km3Var) {
                if (km3Var.Z) {
                    return false;
                }
                return km3Var.h0 >= km3Var.g0 || jNanoTime < km3Var.i0;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        Socket socket = this.e;
        k06 k06Var = (k06) this.h.W;
        socket.getClass();
        k06Var.getClass();
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !k06Var.J();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    @Override // defpackage.gw2
    public final void h() {
        synchronized (this) {
            this.j = true;
        }
    }

    public final void i() throws SocketException {
        this.q = System.nanoTime();
        cx5 cx5Var = this.g;
        if (cx5Var == cx5.Z || cx5Var == cx5.a0) {
            this.e.setSoTimeout(0);
            wd1 wd1Var = wd1.W;
            v13 v13Var = v13.a;
            kf1 kf1Var = new kf1(this.b);
            ic1 ic1Var = this.h;
            String str = this.c.a.h.d;
            ic1Var.getClass();
            str.getClass();
            kf1Var.W = ic1Var;
            kf1Var.X = n18.b + ' ' + str;
            kf1Var.Y = this;
            kf1Var.Z = v13Var;
            km3 km3Var = new km3(kf1Var);
            this.i = km3Var;
            ym6 ym6Var = km3.t0;
            this.o = (ym6Var.a & 8) != 0 ? ym6Var.b[3] : Integer.MAX_VALUE;
            sm3 sm3Var = km3Var.q0;
            synchronized (sm3Var) {
                try {
                    if (sm3Var.X) {
                        throw new IOException("closed");
                    }
                    Logger logger = sm3.Z;
                    if (logger.isLoggable(Level.FINE)) {
                        logger.fine(n18.d(">> CONNECTION " + em3.a.e(), new Object[0]));
                    }
                    sm3Var.U.f0(em3.a);
                    sm3Var.U.flush();
                } catch (Throwable th) {
                    throw th;
                }
            }
            sm3 sm3Var2 = km3Var.q0;
            ym6 ym6Var2 = km3Var.k0;
            sm3Var2.getClass();
            ym6Var2.getClass();
            synchronized (sm3Var2) {
                try {
                    if (sm3Var2.X) {
                        throw new IOException("closed");
                    }
                    sm3Var2.m(0, Integer.bitCount(ym6Var2.a) * 6, 4, 0);
                    for (int i = 0; i < 10; i++) {
                        boolean z = true;
                        if (((1 << i) & ym6Var2.a) == 0) {
                            z = false;
                        }
                        if (z) {
                            sm3Var2.U.writeShort(i);
                            sm3Var2.U.writeInt(ym6Var2.b[i]);
                        }
                    }
                    sm3Var2.U.flush();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            int iA = km3Var.k0.a();
            if (iA != 65535) {
                km3Var.q0.E(0, iA - 65535);
            }
            s87.c(km3Var.a0.d(), km3Var.W, 0L, km3Var.r0, 6);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        z86 z86Var = this.c;
        sb.append(z86Var.a.h.d);
        sb.append(':');
        sb.append(z86Var.a.h.e);
        sb.append(", proxy=");
        sb.append(z86Var.b);
        sb.append(" hostAddress=");
        sb.append(z86Var.c);
        sb.append(" cipherSuite=");
        ji3 ji3Var = this.f;
        sb.append(ji3Var != null ? ji3Var.b : "none");
        sb.append(" protocol=");
        sb.append(this.g);
        sb.append('}');
        return sb.toString();
    }
}
