package defpackage;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rj8 implements hc8 {
    public ni8 A;
    public final ic8 a;
    public final String b;
    public final pk8 c;
    public final th8 d;
    public final ScheduledExecutorService e;
    public final bc8 f;
    public final gh5 g;
    public final sd8 h;
    public final qa8 i;
    public final boolean j;
    public final List k;
    public final we8 l;
    public final y30 m;
    public volatile List n;
    public final lv8 o;
    public i58 p;
    public i58 q;
    public fl8 r;
    public nj8 u;
    public volatile nj8 v;
    public pe8 x;
    public final wn8 y;
    public final String z;
    public final ArrayList s = new ArrayList();
    public final ij8 t = new ij8(this, 0);
    public volatile eb8 w = eb8.a(db8.X);

    public rj8(uu4 uu4Var, String str, fh8 fh8Var, ScheduledExecutorService scheduledExecutorService, nv8 nv8Var, we8 we8Var, pk8 pk8Var, bc8 bc8Var, gh5 gh5Var, ic8 ic8Var, qa8 qa8Var, ArrayList arrayList, String str2, zw7 zw7Var) {
        Object obj;
        List list = (List) uu4Var.V;
        c89.e("addressGroups is empty", !list.isEmpty());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c89.n(it.next(), "addressGroups contains null entry");
        }
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.n = listUnmodifiableList;
        y30 y30Var = new y30();
        y30Var.W = listUnmodifiableList;
        this.m = y30Var;
        this.b = str;
        this.d = fh8Var;
        this.e = scheduledExecutorService;
        this.o = (lv8) nv8Var.zza();
        this.l = we8Var;
        this.h = zw7Var;
        this.c = pk8Var;
        this.f = bc8Var;
        this.g = gh5Var;
        this.a = ic8Var;
        this.i = qa8Var;
        this.k = arrayList;
        ha8 ha8Var = wc8.c;
        int i = 0;
        while (true) {
            Object[][] objArr = (Object[][]) uu4Var.X;
            if (i >= objArr.length) {
                obj = Boolean.FALSE;
                break;
            }
            Object[] objArr2 = objArr[i];
            if (ha8Var == objArr2[0]) {
                obj = objArr2[1];
                break;
            }
            i++;
        }
        this.j = ((Boolean) obj).booleanValue();
        this.z = str2;
        this.y = new wn8(zw7Var);
    }

    public static final String g(pe8 pe8Var) {
        StringBuilder sb = new StringBuilder();
        me8 me8Var = pe8Var.a;
        Throwable th = pe8Var.c;
        sb.append(me8Var);
        String str = pe8Var.b;
        if (str != null) {
            sb.append('(');
            sb.append(str);
            sb.append(')');
        }
        if (th != null) {
            sb.append('[');
            sb.append(th);
            sb.append(']');
        }
        return sb.toString();
    }

    @Override // defpackage.hc8
    public final ic8 a() {
        return this.a;
    }

    public final void f(eb8 eb8Var) {
        this.l.c();
        if (this.w.a != eb8Var.a) {
            c89.l(eb8Var.a, "Cannot transition out of SHUTDOWN to %s", this.w.a != db8.Y);
            if (this.j && eb8Var.a == db8.W) {
                this.w = eb8.a(db8.X);
            } else {
                this.w = eb8Var;
            }
            this.c.a.a(eb8Var);
        }
    }

    public final void h() {
        xb8 xb8Var;
        we8 we8Var = this.l;
        we8Var.c();
        c89.k("Should have no reconnectTask scheduled", this.p == null);
        y30 y30Var = this.m;
        if (y30Var.U == 0 && y30Var.V == 0) {
            lv8 lv8Var = this.o;
            lv8Var.a = false;
            lv8Var.a();
        }
        SocketAddress socketAddress = (SocketAddress) ((rb8) ((List) y30Var.W).get(y30Var.U)).a.get(y30Var.V);
        if (socketAddress instanceof xb8) {
            xb8 xb8Var2 = (xb8) socketAddress;
            xb8Var = xb8Var2;
            socketAddress = xb8Var2.V;
        } else {
            xb8Var = null;
        }
        fa8 fa8VarT = y30Var.t();
        String str = (String) fa8VarT.a.get(rb8.d);
        sh8 sh8Var = new sh8();
        if (str == null) {
            str = this.b;
        }
        c89.n(str, "authority");
        sh8Var.a = str;
        sh8Var.b = fa8VarT;
        c89.n(this.h, "metricRecorder");
        sh8Var.c = xb8Var;
        qj8 qj8Var = new qj8();
        qj8Var.a = this.a;
        nj8 nj8Var = new nj8(this.d.O(socketAddress, sh8Var, qj8Var), this.g);
        qj8Var.a = nj8Var.a();
        this.u = nj8Var;
        this.s.add(nj8Var);
        we8Var.b(nj8Var.c(new x8a(this, nj8Var)));
        this.i.b(2, "Started transport {0}", qj8Var.a);
    }

    public final /* synthetic */ void i(db8 db8Var) {
        this.l.c();
        f(eb8.a(db8Var));
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.m(this.a.c, "logId");
        j30VarC.i(this.n, "addressGroups");
        return j30VarC.toString();
    }
}
