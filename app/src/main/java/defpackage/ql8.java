package defpackage;

import java.net.SocketAddress;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ql8 extends wc8 {
    public static final Logger s = Logger.getLogger(ql8.class.getName());
    public static final boolean t;
    public final boolean f;
    public final nc8 g;
    public final HashMap h;
    public final f i;
    public int j;
    public boolean k;
    public i58 l;
    public db8 m;
    public db8 n;
    public boolean o;
    public i58 p;
    public final boolean q;
    public ni8 r;

    static {
        Logger logger = dj8.a;
        t = sb8.a("GRPC_EXPERIMENTAL_PF_WEIGHTED_SHUFFLING", true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public ql8(nc8 nc8Var) {
        boolean z;
        Logger logger = dj8.a;
        if (sb8.a("GRPC_SERIALIZE_RETRIES", false)) {
            z = false;
        } else {
            boolean z2 = ul8.b;
            if (sb8.a("GRPC_PF_USE_HAPPY_EYEBALLS", false)) {
                z = true;
            } else {
                z = false;
            }
        }
        this.f = z;
        this.h = new HashMap();
        int i = nw8.Z;
        jx8 jx8Var = jx8.c0;
        f fVar = new f();
        fVar.b = 0;
        fVar.a = z;
        fVar.k(jx8Var);
        this.i = fVar;
        this.j = 0;
        this.k = true;
        this.l = null;
        db8 db8Var = db8.X;
        this.m = db8Var;
        this.n = db8Var;
        this.o = true;
        this.p = null;
        this.q = sb8.a("GRPC_SERIALIZE_RETRIES", false);
        this.g = nc8Var;
    }

    public static AbstractList d(List list, Random random) {
        if (!t) {
            ArrayList arrayList = new ArrayList(list);
            Collections.shuffle(arrayList, random);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rb8 rb8Var = (rb8) it.next();
            Long l = (Long) rb8Var.b.a.get(rb8.g);
            if (l == null) {
                l = 1L;
            }
            arrayList2.add(new pl8(rb8Var, Math.pow(random.nextDouble(), 1.0d / l.longValue())));
        }
        Collections.sort(arrayList2, Collections.reverseOrder());
        return new fx8(arrayList2, ll8.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public static final SocketAddress k(tc8 tc8Var) {
        boolean z;
        qk8 qk8Var = (qk8) tc8Var;
        qk8Var.i.o.c();
        c89.k("not started", qk8Var.f);
        List list = qk8Var.d;
        if (list != null) {
            z = list.size() == 1;
        }
        c89.l(list, "%s does not have exactly one group", z);
        return (SocketAddress) ((rb8) list.get(0)).a.get(0);
    }

    @Override // defpackage.wc8
    public final pe8 a(sc8 sc8Var) {
        if (this.m == db8.Y) {
            return pe8.k.e("Already shut down");
        }
        fa8 fa8Var = sc8Var.b;
        List<rb8> list = sc8Var.a;
        Boolean bool = (Boolean) fa8Var.a.get(wc8.e);
        this.o = bool == null || !bool.booleanValue();
        if (list.isEmpty()) {
            pe8 pe8Var = pe8.n;
            String strValueOf = String.valueOf(list);
            String string = fa8Var.a.toString();
            pe8 pe8VarE = pe8Var.e(hi0.m(new StringBuilder(strValueOf.length() + 55 + string.length()), "NameResolver returned no usable address. addrs=", strValueOf, ", attrs=", string));
            b(pe8VarE);
            return pe8VarE;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((rb8) it.next()) == null) {
                pe8 pe8Var2 = pe8.n;
                String strValueOf2 = String.valueOf(list);
                String string2 = fa8Var.a.toString();
                pe8 pe8VarE2 = pe8Var2.e(hi0.m(new StringBuilder(strValueOf2.length() + 69 + string2.length()), "NameResolver returned address list with null endpoint. addrs=", strValueOf2, ", attrs=", string2));
                b(pe8VarE2);
                return pe8VarE2;
            }
        }
        this.k = true;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (rb8 rb8Var : list) {
            ArrayList arrayList2 = new ArrayList();
            for (SocketAddress socketAddress : rb8Var.a) {
                if (hashSet.add(socketAddress)) {
                    arrayList2.add(socketAddress);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new rb8(arrayList2, rb8Var.b));
            }
        }
        Object obj = sc8Var.c;
        AbstractList abstractListD = arrayList;
        if (obj instanceof ml8) {
            Boolean bool2 = ((ml8) obj).a;
            abstractListD = arrayList;
            if (bool2 != null) {
                abstractListD = arrayList;
                if (bool2.booleanValue()) {
                    abstractListD = d(arrayList, new Random());
                }
            }
        }
        int i = nw8.Z;
        Object[] array = abstractListD.toArray();
        int length = array.length;
        m89.j(length, array);
        jx8 jx8VarR = nw8.r(length, array);
        db8 db8Var = this.m;
        f fVar = this.i;
        db8 db8Var2 = db8.U;
        db8 db8Var3 = db8.V;
        if (db8Var == db8Var3 || (db8Var == db8Var2 && (!this.f || fVar.h()))) {
            SocketAddress socketAddressJ = fVar.j();
            fVar.k(jx8VarR);
            if (fVar.l(socketAddressJ)) {
                tc8 tc8Var = ((ol8) this.h.get(socketAddressJ)).a;
                if (!fVar.h()) {
                    ev2.r("Index is past the end of the address group list");
                    return null;
                }
                kl8 kl8Var = (kl8) ((List) fVar.c).get(fVar.b);
                tc8Var.d(Collections.singletonList(new rb8(Collections.singletonList(kl8Var.b), kl8Var.a)));
                f(jx8VarR);
                return pe8.e;
            }
        } else {
            fVar.k(jx8VarR);
        }
        if (f(jx8VarR)) {
            this.m = db8Var2;
            i(db8Var2, new mc8(pc8.b("pick_first: address list updated")));
        }
        db8 db8Var4 = this.m;
        if (db8Var4 == db8Var3) {
            db8 db8Var5 = db8.X;
            this.m = db8Var5;
            i(db8Var5, new nl8(this, this));
        } else if (db8Var4 == db8Var2 || db8Var4 == db8.W) {
            i58 i58Var = this.l;
            if (i58Var != null) {
                i58Var.d();
                this.l = null;
            }
            e();
        }
        return pe8.e;
    }

    @Override // defpackage.wc8
    public final void b(pe8 pe8Var) {
        if (this.m == db8.Y) {
            return;
        }
        HashMap map = this.h;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((ol8) it.next()).a.b();
        }
        map.clear();
        int i = nw8.Z;
        this.i.k(jx8.c0);
        db8 db8Var = db8.W;
        this.m = db8Var;
        i(db8Var, new mc8(pc8.a(pe8Var)));
    }

    @Override // defpackage.wc8
    public final void c() {
        Level level = Level.FINE;
        HashMap map = this.h;
        s.logp(level, "io.grpc.internal.PickFirstLeafLoadBalancer", "shutdown", "Shutting down, currently have {} subchannels created", Integer.valueOf(map.size()));
        db8 db8Var = db8.Y;
        this.m = db8Var;
        this.n = db8Var;
        i58 i58Var = this.l;
        if (i58Var != null) {
            i58Var.d();
            this.l = null;
        }
        i58 i58Var2 = this.p;
        if (i58Var2 != null) {
            i58Var2.d();
            this.p = null;
        }
        this.r = null;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((ol8) it.next()).a.b();
        }
        map.clear();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x00a9  */
    public final void e() {
        f fVar = this.i;
        if (fVar.h() && this.m != db8.Y && this.p == null) {
            SocketAddress socketAddressJ = fVar.j();
            HashMap map = this.h;
            ol8 ol8Var = (ol8) map.get(socketAddressJ);
            boolean z = this.q;
            if (ol8Var == null) {
                if (!fVar.h()) {
                    ev2.r("Index is off the end of the address group list");
                    return;
                }
                fa8 fa8Var = ((kl8) ((List) fVar.c).get(fVar.b)).a;
                jl8 jl8Var = new jl8(this);
                kc8 kc8Var = new kc8();
                ArrayList arrayListE = l89.e(new rb8(Collections.singletonList(socketAddressJ), fa8Var));
                c89.e("addrs is empty", !arrayListE.isEmpty());
                kc8Var.a = Collections.unmodifiableList(new ArrayList(arrayListE));
                kc8Var.a(wc8.b, jl8Var);
                kc8Var.a(wc8.c, Boolean.valueOf(z));
                tc8 tc8VarA = this.g.a(new uu4(kc8Var.a, kc8Var.b, kc8Var.c));
                ol8 ol8Var2 = new ol8(tc8VarA);
                jl8Var.W = ol8Var2;
                map.put(socketAddressJ, ol8Var2);
                fa8 fa8Var2 = (fa8) ((qk8) tc8VarA).a.W;
                if (this.o) {
                    ol8Var2.d = eb8.a(db8.V);
                } else {
                    if (fa8Var2.a.get(wc8.d) == null) {
                        ol8Var2.d = eb8.a(db8.V);
                    }
                }
                tc8VarA.a(new jl8(this, ol8Var2));
                ol8Var = ol8Var2;
            }
            tc8 tc8Var = ol8Var.a;
            int iOrdinal = ol8Var.b.ordinal();
            if (iOrdinal == 0) {
                j();
                return;
            }
            db8 db8Var = db8.U;
            db8 db8Var2 = db8.X;
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    return;
                }
                tc8Var.c();
                ol8Var.a(db8Var);
                if (this.m == db8Var2) {
                    this.m = db8Var;
                }
                j();
                return;
            }
            if (!z) {
                fVar.i();
                e();
            } else {
                if (!fVar.h()) {
                    g();
                    return;
                }
                tc8Var.c();
                ol8Var.a(db8Var);
                if (this.m == db8Var2) {
                    this.m = db8Var;
                }
            }
        }
    }

    public final boolean f(jx8 jx8Var) {
        HashMap map = this.h;
        HashSet<SocketAddress> hashSet = new HashSet(map.keySet());
        HashSet hashSet2 = new HashSet();
        int i = jx8Var.b0;
        for (int i2 = 0; i2 < i; i2++) {
            hashSet2.addAll(((rb8) jx8Var.get(i2)).a);
        }
        for (SocketAddress socketAddress : hashSet) {
            if (!hashSet2.contains(socketAddress)) {
                ((ol8) map.remove(socketAddress)).a.b();
            }
        }
        return hashSet.isEmpty();
    }

    public final void g() {
        if (this.q && this.p == null) {
            if (this.r == null) {
                this.r = new ni8();
            }
            long jA = this.r.a();
            nc8 nc8Var = this.g;
            this.p = nc8Var.d().d(new il8(this, 0), jA, TimeUnit.NANOSECONDS, nc8Var.e());
        }
    }

    public final void h(ol8 ol8Var) {
        eb8 eb8Var;
        db8 db8Var;
        db8 db8Var2 = ol8Var.b;
        db8 db8Var3 = db8.V;
        if (db8Var2 != db8Var3) {
            return;
        }
        if (this.o || (db8Var = (eb8Var = ol8Var.d).a) == db8Var3) {
            i(db8Var3, new mc8(new pc8(ol8Var.a, pe8.e, false, null, null)));
            return;
        }
        db8 db8Var4 = db8.W;
        if (db8Var == db8Var4) {
            i(db8Var4, new mc8(pc8.a(eb8Var.b)));
        } else if (this.n != db8Var4) {
            i(db8Var, new mc8(pc8.b("health check state: ".concat(db8Var.toString()))));
        }
    }

    public final void i(db8 db8Var, uc8 uc8Var) {
        if (db8Var == this.n && (db8Var == db8.X || db8Var == db8.U)) {
            return;
        }
        this.n = db8Var;
        this.g.b(db8Var, uc8Var);
    }

    public final void j() {
        if (this.f) {
            i58 i58Var = this.l;
            if (i58Var != null) {
                ve8 ve8Var = (ve8) i58Var.U;
                if (!ve8Var.W && !ve8Var.V) {
                    return;
                }
            }
            nc8 nc8Var = this.g;
            this.l = nc8Var.d().d(new il8(this, 1), 250L, TimeUnit.MILLISECONDS, nc8Var.e());
        }
    }
}
