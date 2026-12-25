package defpackage;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y95 {
    public long A;
    public zm4 B;
    public t87 C;
    public i86 b;
    public b66 e;
    public boolean f;
    public boolean g;
    public sv4 h;
    public boolean i;
    public boolean j;
    public fa6 k;
    public zf2 l;
    public ProxySelector m;
    public sv4 n;
    public SocketFactory o;
    public SSLSocketFactory p;
    public X509TrustManager q;
    public List r;
    public List s;
    public x95 t;
    public b61 u;
    public rv4 v;
    public int w;
    public int x;
    public int y;
    public int z;
    public gh5 a = new gh5(7);
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    public y95() {
        TimeZone timeZone = n18.a;
        this.e = new b66(26);
        this.f = true;
        this.g = true;
        sv4 sv4Var = sv4.V;
        this.h = sv4Var;
        this.i = true;
        this.j = true;
        this.k = fa6.W;
        this.l = cg2.a;
        this.n = sv4Var;
        kb kbVar = xl5.a;
        xl5.a.getClass();
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.o = socketFactory;
        this.r = z95.E;
        this.s = z95.D;
        this.t = x95.a;
        this.u = b61.c;
        this.w = 10000;
        this.x = 10000;
        this.y = 10000;
        this.z = 60000;
        this.A = 1024L;
    }
}
