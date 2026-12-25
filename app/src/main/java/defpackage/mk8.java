package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mk8 extends sa8 {
    public static final Logger s = Logger.getLogger(mk8.class.getName());
    public static final ai8 t = new ai8();
    public final String a;
    public final ScheduledFuture b;
    public final Executor c;
    public final lb8 d;
    public volatile boolean e;
    public ra8 f;
    public od8 g;
    public sa8 h;
    public pe8 i;
    public List j;
    public ci8 k;
    public final lb8 l;
    public final ng5 m;
    public final ia8 n;
    public final long o;
    public boolean p;
    public boolean q;
    public final /* synthetic */ nk8 r;

    public mk8(nk8 nk8Var, lb8 lb8Var, ng5 ng5Var, ia8 ia8Var) {
        ScheduledFuture<?> scheduledFutureSchedule;
        this.r = nk8Var;
        rk8 rk8Var = nk8Var.d;
        rk8Var.getClass();
        Executor executor = ia8Var.b;
        executor = executor == null ? rk8Var.j : executor;
        ok8 ok8Var = rk8Var.i;
        ob8 ob8Var = ia8Var.a;
        this.j = new ArrayList();
        this.a = "name_resolver";
        c89.n(executor, "callExecutor");
        this.c = executor;
        c89.n(ok8Var, "scheduler");
        Logger logger = lb8.a;
        lb8 lb8VarC = fb8.a.c();
        this.d = lb8VarC == null ? lb8.b : lb8VarC;
        if (ob8Var != null) {
            long jA = ob8Var.a();
            scheduledFutureSchedule = ok8Var.U.schedule(new yh8(this, jA), jA, TimeUnit.NANOSECONDS);
        } else {
            scheduledFutureSchedule = null;
        }
        this.b = scheduledFutureSchedule;
        this.l = lb8Var;
        this.m = ng5Var;
        this.n = ia8Var;
        this.o = System.nanoTime();
    }

    @Override // defpackage.sa8
    public final void a(ra8 ra8Var, od8 od8Var) {
        pe8 pe8Var;
        boolean z;
        c89.n(od8Var, "headers");
        c89.k("already started", this.f == null);
        synchronized (this) {
            try {
                c89.n(ra8Var, "listener");
                this.f = ra8Var;
                pe8Var = this.i;
                z = this.e;
                if (!z) {
                    ci8 ci8Var = new ci8(this, ra8Var);
                    this.k = ci8Var;
                    this.g = od8Var;
                    ra8Var = ci8Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pe8Var != null) {
            this.c.execute(new bi8(this, ra8Var, pe8Var));
        } else if (z) {
            this.h.a(ra8Var, od8Var);
        }
    }

    @Override // defpackage.sa8
    public final void b(int i) {
        if (this.e) {
            this.h.b(i);
        } else {
            i(new me0(this, i, 3));
        }
    }

    @Override // defpackage.sa8
    public final void c(String str, Throwable th) {
        pe8 pe8Var = pe8.f;
        pe8 pe8VarE = str != null ? pe8Var.e(str) : pe8Var.e("Call cancelled without message");
        if (th != null) {
            pe8VarE = pe8VarE.d(th);
        }
        h(pe8VarE, false);
    }

    @Override // defpackage.sa8
    public final void d() {
        i(new zh8(this, 0));
    }

    @Override // defpackage.sa8
    public final void e(Object obj) {
        if (this.e) {
            this.h.e(obj);
        } else {
            i(new ju8(this, obj, false, 9));
        }
    }

    @Override // defpackage.sa8
    public final boolean f() {
        if (this.e) {
            return this.h.f();
        }
        return false;
    }

    public final void g() {
        lh8 lh8Var;
        j();
        lb8 lb8VarA = this.l.a();
        try {
            sa8 sa8VarH = this.r.h(this.m, this.n.a(wa8.a, Long.valueOf(System.nanoTime() - this.o)));
            this.l.b(lb8VarA);
            synchronized (this) {
                try {
                    sa8 sa8Var = this.h;
                    lh8Var = null;
                    if (sa8Var == null) {
                        c89.l(sa8Var, "realCall already set to %s", sa8Var == null);
                        ScheduledFuture scheduledFuture = this.b;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        this.h = sa8VarH;
                        ci8 ci8Var = this.k;
                        if (ci8Var == null) {
                            this.j = null;
                            this.e = true;
                        } else {
                            od8 od8Var = this.g;
                            this.g = null;
                            lb8 lb8Var = this.d;
                            lb8 lb8VarA2 = lb8Var.a();
                            try {
                                this.h.a(ci8Var, od8Var);
                                lb8Var.b(lb8VarA2);
                                lh8Var = new lh8(this, this.d);
                            } catch (Throwable th) {
                                lb8Var.b(lb8VarA2);
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            nk8 nk8Var = this.r;
            if (lh8Var == null) {
                zh8 zh8Var = new zh8(this, 1);
                we8 we8Var = nk8Var.d.o;
                we8Var.b(zh8Var);
                we8Var.a();
                return;
            }
            ia8 ia8Var = this.n;
            rk8 rk8Var = nk8Var.d;
            rk8Var.getClass();
            Executor executor = ia8Var.b;
            if (executor == null) {
                executor = rk8Var.j;
            }
            executor.execute(new ju8(this, lh8Var));
        } catch (Throwable th3) {
            this.l.b(lb8VarA);
            throw th3;
        }
    }

    public final void h(pe8 pe8Var, boolean z) {
        ra8 ra8Var;
        boolean z2;
        synchronized (this) {
            try {
                sa8 sa8Var = this.h;
                boolean z3 = false;
                if (sa8Var == null) {
                    ai8 ai8Var = t;
                    c89.l(sa8Var, "realCall already set to %s", sa8Var == null);
                    ScheduledFuture scheduledFuture = this.b;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.h = ai8Var;
                    ra8Var = this.f;
                    this.i = pe8Var;
                    z2 = false;
                } else {
                    if (z) {
                        return;
                    }
                    ra8Var = null;
                    z2 = true;
                }
                if (z2) {
                    i(new ca3(this, pe8Var, z3, 9));
                } else {
                    if (ra8Var != null) {
                        this.c.execute(new bi8(this, ra8Var, pe8Var));
                    }
                    od8 od8Var = this.g;
                    this.g = null;
                    lb8 lb8Var = this.d;
                    lb8 lb8VarA = lb8Var.a();
                    try {
                        this.h.a(ra8Var, od8Var);
                        lb8Var.b(lb8VarA);
                        k();
                    } catch (Throwable th) {
                        lb8Var.b(lb8VarA);
                        throw th;
                    }
                }
                j();
                zh8 zh8Var = new zh8(this, 1);
                we8 we8Var = this.r.d.o;
                we8Var.b(zh8Var);
                we8Var.a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void i(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.e) {
                    runnable.run();
                } else {
                    this.j.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void j() {
        if (!this.q) {
            this.q = true;
            if (this.p) {
                for (ua8 ua8Var : this.n.d) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List r1 = r3.j     // Catch: java.lang.Throwable -> L24
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L26
            r0 = 0
            r3.j = r0     // Catch: java.lang.Throwable -> L24
            r0 = 1
            r3.e = r0     // Catch: java.lang.Throwable -> L24
            ci8 r0 = r3.k     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L23
            java.util.concurrent.Executor r1 = r3.c
            lh8 r2 = new lh8
            r2.<init>(r3, r0)
            r1.execute(r2)
        L23:
            return
        L24:
            r0 = move-exception
            goto L44
        L26:
            java.util.List r1 = r3.j     // Catch: java.lang.Throwable -> L24
            r3.j = r0     // Catch: java.lang.Throwable -> L24
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            java.util.Iterator r0 = r1.iterator()
        L2f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L2f
        L3f:
            r1.clear()
            r0 = r1
            goto L5
        L44:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L24
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mk8.k():void");
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.h, "realCall");
        return j30VarC.toString();
    }
}
