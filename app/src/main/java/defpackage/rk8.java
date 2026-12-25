package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rk8 extends ed8 implements hc8 {
    public static final Logger b0 = Logger.getLogger(rk8.class.getName());
    public static final pe8 c0;
    public static final pe8 d0;
    public static final al8 e0;
    public static final yj8 f0;
    public static final ak8 g0;
    public static final ck8 h0;
    public LinkedHashSet A;
    public final fi8 C;
    public boolean F;
    public volatile boolean G;
    public final zw7 I;
    public final gh5 J;
    public final hh8 K;
    public final gh8 L;
    public final bc8 M;
    public final nk8 N;
    public final boolean Q;
    public final long S;
    public final long T;
    public final boolean U;
    public final th7 V;
    public final ij8 W;
    public final hf3 X;
    public final fm8 Y;
    public final zw7 Z;
    public final uk8 a;
    public final ic8 b;
    public final String c;
    public final ao8 d;
    public final de8 e;
    public final g84 f;
    public final ch8 g;
    public final fh8 h;
    public final ok8 i;
    public final Executor j;
    public final hl8 k;
    public final fk8 l;
    public final fk8 m;
    public final xn8 n;
    public final qb8 p;
    public final nv8 q;
    public final long r;
    public final nk8 t;
    public final ArrayList u;
    public gn8 v;
    public boolean w;
    public gk8 x;
    public boolean y;
    public final we8 o = new we8(new bk8(this));
    public final wh8 s = new wh8();
    public final HashSet z = new HashSet(16, 0.75f);
    public final Object B = new Object();
    public final gh5 D = new gh5(this);
    public final AtomicBoolean E = new AtomicBoolean(false);
    public final CountDownLatch H = new CountDownLatch(1);
    public int a0 = 1;
    public al8 O = e0;
    public boolean P = false;
    public final pm8 R = new pm8();

    static {
        pe8 pe8Var = pe8.n;
        pe8Var.e("Channel shutdownNow invoked");
        c0 = pe8Var.e("Channel shutdown invoked");
        d0 = pe8Var.e("Subchannel shutdown invoked");
        e0 = new al8(null, new HashMap(), new HashMap(), null, null, null);
        f0 = new yj8();
        g0 = new ak8();
        h0 = new ck8();
    }

    public rk8(vk8 vk8Var, sf8 sf8Var, ao8 ao8Var, de8 de8Var, mi8 mi8Var, th7 th7Var, nv8 nv8Var, ArrayList arrayList, xn8 xn8Var) {
        bd8 bd8Var;
        mb8 mb8Var = ob8.X;
        this.V = new th7(12, this);
        this.W = new ij8(this, 1);
        this.X = new hf3(this);
        this.a = vk8Var.a;
        String str = vk8Var.g;
        c89.n(str, "target");
        this.c = str;
        ic8 ic8Var = new ic8(ic8.d.incrementAndGet(), "Channel", str);
        this.b = ic8Var;
        c89.n(xn8Var, "timeProvider");
        this.n = xn8Var;
        hl8 hl8Var = vk8Var.b;
        c89.n(hl8Var, "executorPool");
        this.k = hl8Var;
        Executor executor = (Executor) hl8Var.zza();
        c89.n(executor, "executor");
        this.j = executor;
        cm8 cm8Var = new cm8(sf8Var);
        th7 th7Var2 = vk8Var.c;
        c89.n(th7Var2, "offloadExecutorPool");
        fk8 fk8Var = new fk8(th7Var2);
        this.m = fk8Var;
        fh8 fh8Var = new fh8(cm8Var, fk8Var);
        this.h = fh8Var;
        this.i = new ok8(fh8Var.g());
        long jZza = xn8Var.zza();
        StringBuilder sb = new StringBuilder(str.length() + 14);
        sb.append("Channel for '");
        sb.append(str);
        sb.append('\'');
        hh8 hh8Var = new hh8(ic8Var, jZza, sb.toString());
        this.K = hh8Var;
        this.L = new gh8(hh8Var, xn8Var);
        bm8 bm8Var = dj8.i;
        this.U = true;
        Logger logger = bd8.c;
        synchronized (bd8.class) {
            try {
                if (bd8.d == null) {
                    yc8.class.getClassLoader();
                    List listD = o69.d(yc8.class, Collections.singletonList(ul8.class.getDeclaredConstructor(null).newInstance(null)).iterator(), new nv8() { // from class: ad8
                        @Override // defpackage.nv8
                        public final Object zza() {
                            Logger logger2 = bd8.c;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                boolean z = ul8.b;
                                arrayList2.add(ul8.class);
                            } catch (ClassNotFoundException e) {
                                bd8.c.logp(Level.WARNING, "io.grpc.LoadBalancerRegistry", "getHardCodedClasses", "Unable to find pick-first LoadBalancer", (Throwable) e);
                            }
                            try {
                                arrayList2.add(Class.forName("io.grpc.util.SecretRoundRobinLoadBalancerProvider$Provider"));
                            } catch (ClassNotFoundException e2) {
                                bd8.c.logp(Level.FINE, "io.grpc.LoadBalancerRegistry", "getHardCodedClasses", "Unable to find round-robin LoadBalancer", (Throwable) e2);
                            }
                            return Collections.unmodifiableList(arrayList2);
                        }
                    }, new zc8());
                    bd8.d = new bd8();
                    Iterator it = listD.iterator();
                    while (it.hasNext()) {
                        yc8 yc8Var = (yc8) it.next();
                        Iterator it2 = it;
                        bd8.c.logp(Level.FINE, "io.grpc.LoadBalancerRegistry", "getDefaultRegistry", "Service loader found ".concat(String.valueOf(yc8Var)));
                        bd8 bd8Var2 = bd8.d;
                        synchronized (bd8Var2) {
                            yc8Var.getClass();
                            bd8Var2.a.add(yc8Var);
                        }
                        it = it2;
                    }
                    bd8.d.a();
                }
                bd8Var = bd8.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        ch8 ch8Var = new ch8(bd8Var);
        this.g = ch8Var;
        this.d = ao8Var;
        this.e = de8Var;
        hn8 hn8Var = new hn8(this.U, ch8Var);
        zw7 zw7Var = new zw7(vk8Var.m, rd8.a());
        this.Z = zw7Var;
        td8 td8Var = new td8();
        td8Var.a = 443;
        bm8Var.getClass();
        td8Var.b = bm8Var;
        we8 we8Var = this.o;
        we8Var.getClass();
        td8Var.c = we8Var;
        ok8 ok8Var = this.i;
        ok8Var.getClass();
        td8Var.e = ok8Var;
        td8Var.d = hn8Var;
        gh8 gh8Var = this.L;
        gh8Var.getClass();
        td8Var.f = gh8Var;
        td8Var.g = this.m;
        td8Var.h = zw7Var;
        td8Var.i = vk8Var.e;
        c89.n(this.a, "channelConfigurator");
        IdentityHashMap identityHashMap = vk8Var.h;
        if (identityHashMap != null) {
            for (Map.Entry entry : identityHashMap.entrySet()) {
                ud8 ud8Var = (ud8) entry.getKey();
                Object value = entry.getValue();
                c89.n(ud8Var, "key");
                c89.n(value, "value");
                if (td8Var.j == null) {
                    td8Var.j = new IdentityHashMap();
                }
                td8Var.j.put(ud8Var, value);
            }
        }
        g84 g84Var = new g84(td8Var);
        this.f = g84Var;
        this.v = k(ao8Var, de8Var, g84Var);
        this.l = new fk8(th7Var);
        fi8 fi8Var = new fi8(this.j, this.o);
        this.C = fi8Var;
        fi8Var.c(this.V);
        this.Q = true;
        nk8 nk8Var = new nk8(this, this.v.b.a());
        this.N = nk8Var;
        Iterator it3 = arrayList.iterator();
        if (it3.hasNext()) {
            if (it3.next() != null) {
                e83.s();
                throw null;
            }
            new ta8();
            c89.n(null, "interceptor");
            throw null;
        }
        this.t = nk8Var;
        this.u = new ArrayList(vk8Var.f);
        c89.n(nv8Var, "stopwatchSupplier");
        this.q = nv8Var;
        long j = vk8Var.k;
        if (j == -1) {
            this.r = -1L;
        } else {
            c89.g(j >= vk8.q, "invalid idleTimeoutMillis %s", j);
            this.r = vk8Var.k;
        }
        this.Y = new fm8(new zj8(this, 2), this.o, this.h.g(), new lv8());
        qb8 qb8Var = vk8Var.i;
        c89.n(qb8Var, "decompressorRegistry");
        this.p = qb8Var;
        c89.n(vk8Var.j, "compressorRegistry");
        this.T = 16777216L;
        this.S = 1048576L;
        this.I = new zw7(9, this, xn8Var);
        this.J = new gh5(xn8Var);
        bc8 bc8Var = vk8Var.l;
        bc8Var.getClass();
        this.M = bc8Var;
    }

    public static gn8 k(ao8 ao8Var, de8 de8Var, g84 g84Var) {
        ce8 ce8VarA = ao8Var.a(de8Var, g84Var);
        if (ce8VarA == null) {
            ev2.o("cannot create a NameResolver for ".concat(String.valueOf(ao8Var)));
            return null;
        }
        new mi8();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) g84Var.f;
        if (scheduledExecutorService != null) {
            return new gn8(ce8VarA, new dh8(scheduledExecutorService, (we8) g84Var.d));
        }
        ev2.r("ScheduledExecutorService not set in Builder");
        return null;
    }

    @Override // defpackage.hc8
    public final ic8 a() {
        return this.b;
    }

    @Override // defpackage.oa8
    public final sa8 f(ng5 ng5Var, ia8 ia8Var) {
        return this.t.f(ng5Var, ia8Var);
    }

    @Override // defpackage.ed8
    public final /* bridge */ /* synthetic */ ed8 g() {
        l();
        return this;
    }

    public final void h(boolean z) {
        this.o.c();
        if (z) {
            c89.k("nameResolver is not started", this.w);
            c89.k("lbHelper is null", this.x != null);
        }
        gn8 gn8Var = this.v;
        if (gn8Var != null) {
            gn8Var.c();
            this.w = false;
            if (z) {
                this.v = k(this.d, this.e, this.f);
            } else {
                this.v = null;
            }
        }
        gk8 gk8Var = this.x;
        if (gk8Var != null) {
            gk8Var.a.c();
            this.x = null;
        }
    }

    public final void i() {
        long j = this.r;
        if (j == -1) {
            return;
        }
        fm8 fm8Var = this.Y;
        fm8Var.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(j);
        lv8 lv8Var = fm8Var.d;
        long jNanoTime = (lv8Var.a ? System.nanoTime() - lv8Var.b : 0L) + nanos;
        fm8Var.f = true;
        if (jNanoTime - fm8Var.e < 0 || fm8Var.g == null) {
            ScheduledFuture scheduledFuture = fm8Var.g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            fm8Var.g = fm8Var.a.schedule(new em8(fm8Var, 1), nanos, TimeUnit.NANOSECONDS);
        }
        fm8Var.e = jNanoTime;
    }

    public final void j() {
        this.o.c();
        if (this.E.get() || this.y) {
            return;
        }
        if (this.W.a.isEmpty()) {
            i();
        } else {
            this.Y.f = false;
        }
        if (this.x == null) {
            this.L.a("Exiting idle mode", 2);
            gk8 gk8Var = new gk8(this);
            gk8Var.a = new bh8(this.g, gk8Var);
            this.x = gk8Var;
            this.s.a(db8.U);
            this.v.b(new hk8(this, gk8Var, this.v));
            this.w = true;
        }
    }

    public final void l() {
        this.L.a("shutdown() called", 1);
        if (this.E.compareAndSet(false, true)) {
            zj8 zj8Var = new zj8(this, 1);
            we8 we8Var = this.o;
            we8Var.b(zj8Var);
            we8Var.a();
            nk8 nk8Var = this.N;
            we8 we8Var2 = nk8Var.d.o;
            we8Var2.b(new jk8(nk8Var, 0));
            we8Var2.a();
            we8Var.b(new zj8(this, 0));
            we8Var.a();
        }
    }

    public final void m(Throwable th) {
        db8 db8Var = db8.W;
        wh8 wh8Var = this.s;
        gh8 gh8Var = this.L;
        nk8 nk8Var = this.N;
        fi8 fi8Var = this.C;
        if (this.y) {
            return;
        }
        this.y = true;
        try {
            fm8 fm8Var = this.Y;
            fm8Var.f = false;
            ScheduledFuture scheduledFuture = fm8Var.g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                fm8Var.g = null;
            }
            h(false);
        } finally {
            pe8 pe8VarD = pe8.m.e("Panic! This is a bug!").d(th);
            pc8 pc8Var = pc8.f;
            c89.e("drop status shouldn't be OK", !pe8VarD.f());
            fi8Var.g(new mc8(new pc8(null, pe8VarD, true, null, null)));
            nk8Var.g(null);
            gh8Var.a("PANIC! Entering TRANSIENT_FAILURE", 4);
            wh8Var.a(db8Var);
        }
    }

    public final void n() {
        if (!this.G && this.E.get() && this.z.isEmpty()) {
            this.L.a("Terminated", 2);
            this.k.b(this.j);
            fk8 fk8Var = this.l;
            synchronized (fk8Var) {
                Executor executor = fk8Var.V;
                if (executor != null) {
                    fk8Var.U.b(executor);
                    fk8Var.V = null;
                }
            }
            fk8 fk8Var2 = this.m;
            synchronized (fk8Var2) {
                Executor executor2 = fk8Var2.V;
                if (executor2 != null) {
                    fk8Var2.U.b(executor2);
                    fk8Var2.V = null;
                }
            }
            this.h.close();
            this.G = true;
            this.H.countDown();
        }
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.m(this.b.c, "logId");
        j30VarC.i(this.c, "target");
        return j30VarC.toString();
    }
}
