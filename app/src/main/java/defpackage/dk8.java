package defpackage;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dk8 implements nh8 {
    public static final pe8 A0;
    public static final Random B0;
    public static final boolean C0;
    public static final hd8 y0;
    public static final hd8 z0;
    public final ng5 U;
    public final Executor V;
    public final we8 W;
    public final ScheduledExecutorService X;
    public final od8 Y;
    public final en8 Z;
    public final ej8 a0;
    public final boolean b0;
    public final Object c0;
    public final pm8 d0;
    public final long e0;
    public final long f0;
    public final dn8 g0;
    public final gj8 h0;
    public volatile an8 i0;
    public final AtomicBoolean j0;
    public final AtomicInteger k0;
    public final AtomicInteger l0;
    public uu4 m0;
    public long n0;
    public ph8 o0;
    public x8a p0;
    public x8a q0;
    public long r0;
    public pe8 s0;
    public boolean t0;
    public final /* synthetic */ ng5 u0;
    public final /* synthetic */ ia8 v0;
    public final /* synthetic */ lb8 w0;
    public final /* synthetic */ hf3 x0;

    static {
        gd8 gd8Var = od8.d;
        BitSet bitSet = jd8.d;
        y0 = new hd8("grpc-previous-rpc-attempts", gd8Var);
        z0 = new hd8("grpc-retry-pushback-ms", gd8Var);
        A0 = pe8.f.e("Stream thrown away because RetriableStream committed");
        B0 = new Random();
        Logger logger = dj8.a;
        C0 = sb8.a("GRPC_EXPERIMENTAL_XDS_RLS_LB", true);
    }

    public dk8(hf3 hf3Var, ng5 ng5Var, od8 od8Var, ia8 ia8Var, en8 en8Var, ej8 ej8Var, lb8 lb8Var) {
        this.u0 = ng5Var;
        this.v0 = ia8Var;
        this.w0 = lb8Var;
        Objects.requireNonNull(hf3Var);
        this.x0 = hf3Var;
        rk8 rk8Var = (rk8) hf3Var.a;
        pm8 pm8Var = rk8Var.R;
        long j = rk8Var.S;
        long j2 = rk8Var.T;
        Executor executor = ia8Var.b;
        executor = executor == null ? rk8Var.j : executor;
        ScheduledExecutorService scheduledExecutorService = rk8Var.h.U.U.b0;
        dn8 dn8Var = (dn8) hf3Var.b;
        this.W = new we8(new gm8());
        this.c0 = new Object();
        this.h0 = new gj8();
        this.i0 = new an8(new ArrayList(8), Collections.EMPTY_LIST, null, null, false, false, false, 0);
        this.j0 = new AtomicBoolean();
        this.k0 = new AtomicInteger();
        this.l0 = new AtomicInteger();
        this.U = ng5Var;
        this.d0 = pm8Var;
        this.e0 = j;
        this.f0 = j2;
        this.V = executor;
        this.X = scheduledExecutorService;
        this.Y = od8Var;
        this.Z = en8Var;
        if (en8Var != null) {
            this.r0 = en8Var.b;
        }
        this.a0 = ej8Var;
        c89.e("Should not provide both retryPolicy and hedgingPolicy", en8Var == null || ej8Var == null);
        this.b0 = ej8Var != null;
        this.g0 = dn8Var;
    }

    @Override // defpackage.nh8
    public final boolean a() {
        Iterator it = this.i0.c.iterator();
        while (it.hasNext()) {
            if (((cn8) it.next()).a.a()) {
                return true;
            }
        }
        return false;
    }

    public final hm8 b(cn8 cn8Var) {
        List list;
        boolean z;
        Collection collectionSingleton;
        Future future;
        Future future2;
        synchronized (this.c0) {
            try {
                if (this.i0.f != null) {
                    return null;
                }
                Collection collection = this.i0.c;
                an8 an8Var = this.i0;
                c89.k("Already committed", an8Var.f == null);
                List list2 = an8Var.b;
                if (an8Var.c.contains(cn8Var)) {
                    list = null;
                    collectionSingleton = Collections.singleton(cn8Var);
                    z = true;
                } else {
                    list = list2;
                    z = false;
                    collectionSingleton = Collections.EMPTY_LIST;
                }
                this.i0 = new an8(list, collectionSingleton, an8Var.d, cn8Var, an8Var.g, z, an8Var.h, an8Var.e);
                this.d0.a.addAndGet(-this.n0);
                x8a x8aVar = this.p0;
                boolean z2 = x8aVar == null;
                boolean z3 = x8aVar != null ? x8aVar.V : false;
                boolean z4 = z2;
                boolean z5 = !z4;
                if (z4) {
                    future = null;
                } else {
                    x8aVar.V = true;
                    future = (Future) x8aVar.X;
                    this.p0 = null;
                }
                x8a x8aVar2 = this.q0;
                if (x8aVar2 != null) {
                    x8aVar2.V = true;
                    Future future3 = (Future) x8aVar2.X;
                    this.q0 = null;
                    future2 = future3;
                } else {
                    future2 = null;
                }
                return new hm8(this, collection, cn8Var, z5, future, z3, future2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final cn8 c(int i, boolean z, boolean z2) {
        AtomicInteger atomicInteger;
        int i2;
        do {
            atomicInteger = this.l0;
            i2 = atomicInteger.get();
            if (i2 < 0) {
                return null;
            }
        } while (!atomicInteger.compareAndSet(i2, i2 + 1));
        cn8 cn8Var = new cn8(i);
        mm8 mm8Var = new mm8(this, new om8(this, cn8Var));
        od8 od8Var = new od8();
        od8Var.c(this.Y);
        if (i > 0) {
            od8Var.a(y0, String.valueOf(i));
        }
        ia8 ia8Var = this.v0;
        ia8Var.getClass();
        List list = ia8Var.d;
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(mm8Var);
        ga8 ga8VarD = ia8.d(ia8Var);
        ga8VarD.d = Collections.unmodifiableList(arrayList);
        ia8 ia8Var2 = new ia8(ga8VarD);
        wa8[] wa8VarArrC = dj8.c(ia8Var2, od8Var, i, z, z2);
        lb8 lb8Var = this.w0;
        lb8 lb8VarA = lb8Var.a();
        try {
            nh8 nh8VarE = ((rk8) this.x0.a).C.e(this.u0, od8Var, ia8Var2, wa8VarArrC);
            lb8Var.b(lb8VarA);
            cn8Var.a = nh8VarE;
            return cn8Var;
        } catch (Throwable th) {
            lb8Var.b(lb8VarA);
            throw th;
        }
    }

    @Override // defpackage.nh8
    public final void d() {
        i(new jm8(1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        r2 = r3.size();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008d, code lost:
    
        if (r5 >= r2) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
    
        r7 = (defpackage.nm8) r3.get(r5);
        r7.a(r10);
        r4 = r4 | (r7 instanceof defpackage.zm8);
        r7 = r9.i0;
        r8 = r7.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009f, code lost:
    
        if (r8 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a1, code lost:
    
        if (r8 != r10) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a3, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a7, code lost:
    
        if (r7.g == false) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(defpackage.cn8 r10) {
        /*
            r9 = this;
            r0 = 0
            r1 = 0
            r2 = r0
            r4 = r2
            r3 = r1
        L5:
            java.lang.Object r5 = r9.c0
            monitor-enter(r5)
            an8 r6 = r9.i0     // Catch: java.lang.Throwable -> L12
            cn8 r7 = r6.f     // Catch: java.lang.Throwable -> L12
            if (r7 == 0) goto L15
            if (r7 == r10) goto L15
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            goto L39
        L12:
            r9 = move-exception
            goto Lac
        L15:
            boolean r7 = r6.g     // Catch: java.lang.Throwable -> L12
            if (r7 == 0) goto L1b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            goto L39
        L1b:
            java.util.List r7 = r6.b     // Catch: java.lang.Throwable -> L12
            int r8 = r7.size()     // Catch: java.lang.Throwable -> L12
            if (r2 != r8) goto L61
            an8 r0 = r6.a(r10)     // Catch: java.lang.Throwable -> L12
            r9.i0 = r0     // Catch: java.lang.Throwable -> L12
            boolean r0 = r9.a()     // Catch: java.lang.Throwable -> L12
            if (r0 != 0) goto L31
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L31:
            rc r1 = new rc     // Catch: java.lang.Throwable -> L12
            r0 = 28
            r1.<init>(r0, r9)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
        L39:
            if (r1 == 0) goto L44
            we8 r9 = r9.W
            r9.b(r1)
            r9.a()
            return
        L44:
            if (r4 != 0) goto L50
            nh8 r0 = r10.a
            i58 r1 = new i58
            r1.<init>(r9, r10)
            r0.s(r1)
        L50:
            nh8 r0 = r10.a
            an8 r1 = r9.i0
            cn8 r1 = r1.f
            if (r1 != r10) goto L5b
            pe8 r9 = r9.s0
            goto L5d
        L5b:
            pe8 r9 = defpackage.dk8.A0
        L5d:
            r0.v(r9)
            return
        L61:
            boolean r6 = r10.b     // Catch: java.lang.Throwable -> L12
            if (r6 == 0) goto L67
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            return
        L67:
            int r6 = r2 + 128
            int r8 = r7.size()     // Catch: java.lang.Throwable -> L12
            int r6 = java.lang.Math.min(r6, r8)     // Catch: java.lang.Throwable -> L12
            if (r3 != 0) goto L7d
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L12
            java.util.List r2 = r7.subList(r2, r6)     // Catch: java.lang.Throwable -> L12
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L12
            goto L87
        L7d:
            r3.clear()     // Catch: java.lang.Throwable -> L12
            java.util.List r2 = r7.subList(r2, r6)     // Catch: java.lang.Throwable -> L12
            r3.addAll(r2)     // Catch: java.lang.Throwable -> L12
        L87:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            int r2 = r3.size()
            r5 = r0
        L8d:
            if (r5 >= r2) goto La9
            java.lang.Object r7 = r3.get(r5)
            nm8 r7 = (defpackage.nm8) r7
            r7.a(r10)
            boolean r7 = r7 instanceof defpackage.zm8
            r4 = r4 | r7
            an8 r7 = r9.i0
            cn8 r8 = r7.f
            if (r8 == 0) goto La3
            if (r8 != r10) goto La9
        La3:
            boolean r7 = r7.g
            int r5 = r5 + 1
            if (r7 == 0) goto L8d
        La9:
            r2 = r6
            goto L5
        Lac:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L12
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk8.e(cn8):void");
    }

    @Override // defpackage.nh8
    public final void f(ab8 ab8Var) {
        i(new im8(this, ab8Var, 0));
    }

    @Override // defpackage.nh8
    public final void g() {
        an8 an8Var = this.i0;
        if (an8Var.a) {
            an8Var.f.a.g();
        } else {
            i(new jm8(0));
        }
    }

    @Override // defpackage.nh8
    public final void h(qb8 qb8Var) {
        i(new im8(this, qb8Var, 2));
    }

    public final void i(nm8 nm8Var) {
        Collection collection;
        synchronized (this.c0) {
            try {
                if (!this.i0.a) {
                    this.i0.b.add(nm8Var);
                }
                collection = this.i0.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            nm8Var.a((cn8) it.next());
        }
    }

    @Override // defpackage.nh8
    public final void j(ob8 ob8Var) {
        i(new im8(this, ob8Var, 1));
    }

    @Override // defpackage.nh8
    public final void k(int i) {
        i(new km8(this, i, 0));
    }

    @Override // defpackage.nh8
    public final void l(int i) {
        an8 an8Var = this.i0;
        if (an8Var.a) {
            an8Var.f.a.l(i);
        } else {
            i(new km8(this, i, 2));
        }
    }

    public final boolean m(an8 an8Var) {
        return an8Var.f == null && an8Var.e < this.a0.a && !an8Var.h;
    }

    public final void n() {
        Future future;
        synchronized (this.c0) {
            try {
                x8a x8aVar = this.q0;
                future = null;
                if (x8aVar != null) {
                    x8aVar.V = true;
                    Future future2 = (Future) x8aVar.X;
                    this.q0 = null;
                    future = future2;
                }
                an8 an8Var = this.i0;
                if (!an8Var.h) {
                    an8Var = new an8(an8Var.b, an8Var.c, an8Var.d, an8Var.f, an8Var.g, an8Var.a, true, an8Var.e);
                }
                this.i0 = an8Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    @Override // defpackage.nh8
    public final void o() {
        i(new jm8(2));
    }

    public final void p(pe8 pe8Var, oh8 oh8Var, od8 od8Var) {
        this.m0 = new uu4(26, pe8Var, oh8Var, od8Var);
        if (this.l0.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            s51 s51Var = new s51(this, pe8Var, oh8Var, od8Var, 4);
            we8 we8Var = this.W;
            we8Var.b(s51Var);
            we8Var.a();
        }
    }

    @Override // defpackage.nh8
    public final void q(gb0 gb0Var) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // defpackage.nh8
    public final void r(gj8 gj8Var) {
        an8 an8Var;
        synchronized (this.c0) {
            gj8Var.a(this.h0, "closed");
            an8Var = this.i0;
        }
        cn8 cn8Var = an8Var.f;
        if (cn8Var != null) {
            gj8 gj8Var2 = new gj8();
            cn8Var.a.r(gj8Var2);
            gj8Var.a(gj8Var2, "committed");
            return;
        }
        gj8 gj8Var3 = new gj8();
        for (cn8 cn8Var2 : an8Var.c) {
            gj8 gj8Var4 = new gj8();
            cn8Var2.a.r(gj8Var4);
            gj8Var3.a.add(gj8Var4.a.toString());
        }
        gj8Var.a(gj8Var3, "open");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x007e A[Catch: all -> 0x0086, TryCatch #1 {all -> 0x0086, blocks: (B:37:0x005c, B:39:0x006c, B:41:0x0070, B:46:0x007e, B:49:0x0088), top: B:62:0x005c }] */
    @Override // defpackage.nh8
    public final void s(ph8 ph8Var) {
        pe8 pe8Var;
        x8a x8aVar;
        boolean z;
        boolean z2;
        this.o0 = ph8Var;
        gh5 gh5Var = ((rk8) this.x0.a).D;
        synchronized (gh5Var.V) {
            try {
                pe8Var = (pe8) gh5Var.X;
                x8aVar = null;
                if (pe8Var == null) {
                    ((HashSet) gh5Var.W).add(this);
                    pe8Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pe8Var != null) {
            v(pe8Var);
            return;
        }
        synchronized (this.c0) {
            try {
                z = true;
                z2 = this.i0.f != null;
                if (!z2) {
                    this.i0.b.add(new zm8(this));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z2) {
            u();
            return;
        }
        cn8 cn8VarC = c(0, false, false);
        if (cn8VarC == null) {
            return;
        }
        if (this.b0) {
            Object obj = this.c0;
            synchronized (obj) {
                try {
                    this.i0 = this.i0.b(cn8VarC);
                    if (m(this.i0)) {
                        dn8 dn8Var = this.g0;
                        if (dn8Var == null) {
                            x8aVar = new x8a(obj);
                            this.q0 = x8aVar;
                        } else {
                            if (dn8Var.d.get() <= dn8Var.b) {
                                z = false;
                            }
                            if (z) {
                                x8aVar = new x8a(obj);
                                this.q0 = x8aVar;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (x8aVar != null) {
                x8aVar.v(this.X.schedule(new ju8(this, x8aVar), this.a0.b, TimeUnit.NANOSECONDS));
            }
        }
        e(cn8VarC);
    }

    @Override // defpackage.nh8
    public final void t(int i) {
        i(new km8(this, i, 1));
    }

    public final void u() {
        pe8 pe8Var;
        gh5 gh5Var = ((rk8) this.x0.a).D;
        synchronized (gh5Var.V) {
            try {
                ((HashSet) gh5Var.W).remove(this);
                if (((HashSet) gh5Var.W).isEmpty()) {
                    pe8Var = (pe8) gh5Var.X;
                    gh5Var.W = new HashSet();
                } else {
                    pe8Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pe8Var != null) {
            ((rk8) gh5Var.Y).C.b(pe8Var);
        }
    }

    @Override // defpackage.nh8
    public final void v(pe8 pe8Var) {
        cn8 cn8Var;
        cn8 cn8Var2 = new cn8(0);
        cn8Var2.a = new gl8();
        hm8 hm8VarB = b(cn8Var2);
        Object obj = this.c0;
        if (hm8VarB != null) {
            synchronized (obj) {
                this.i0 = this.i0.a(cn8Var2);
            }
            hm8VarB.run();
            p(pe8Var, oh8.U, new od8());
            return;
        }
        synchronized (obj) {
            try {
                if (this.i0.c.contains(this.i0.f)) {
                    cn8Var = this.i0.f;
                } else {
                    this.s0 = pe8Var;
                    cn8Var = null;
                }
                an8 an8Var = this.i0;
                this.i0 = new an8(an8Var.b, an8Var.c, an8Var.d, an8Var.f, true, an8Var.a, an8Var.h, an8Var.e);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cn8Var != null) {
            cn8Var.a.v(pe8Var);
        }
    }

    public final void w(Object obj) {
        an8 an8Var = this.i0;
        if (!an8Var.a) {
            i(new lm8(this, obj));
            return;
        }
        nh8 nh8Var = an8Var.f.a;
        ((ho8) this.U.Z).getClass();
        gb0 gb0Var = new gb0();
        gb0Var.V = (h68) obj;
        nh8Var.q(gb0Var);
    }

    public final void x(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() < 0) {
            n();
            return;
        }
        Object obj = this.c0;
        synchronized (obj) {
            try {
                x8a x8aVar = this.q0;
                if (x8aVar == null) {
                    return;
                }
                x8aVar.V = true;
                Future future = (Future) x8aVar.X;
                x8a x8aVar2 = new x8a(obj);
                this.q0 = x8aVar2;
                if (future != null) {
                    future.cancel(false);
                }
                x8aVar2.v(this.X.schedule(new ju8(this, x8aVar2), num.intValue(), TimeUnit.MILLISECONDS));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
