package defpackage;

import java.io.Closeable;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cn3 implements gr1, Closeable {
    public static final /* synthetic */ AtomicIntegerFieldUpdater e0 = AtomicIntegerFieldUpdater.newUpdater(cn3.class, "closed");
    public final ea5 U;
    public final v04 V;
    public final xq1 W;
    public final ho3 X;
    public final ho3 Y;
    public final ho3 Z;
    public final ho3 a0;
    public final wl1 b0;
    public final i86 c0;
    private volatile /* synthetic */ int closed = 0;
    public final fn3 d0;

    public cn3(ea5 ea5Var, fn3 fn3Var) {
        this.U = ea5Var;
        int i = 0;
        xq1 xq1Var = ea5Var.b0;
        m7a m7aVar = m7a.d0;
        v04 v04Var = new v04((t04) xq1Var.Q(m7aVar));
        this.V = v04Var;
        this.W = ea5Var.b0.F(v04Var);
        this.X = new ho3(1);
        int i2 = 2;
        this.Y = new ho3(2);
        ho3 ho3Var = new ho3(3);
        this.Z = ho3Var;
        this.a0 = new ho3(0);
        this.b0 = new wl1();
        this.c0 = new i86(27);
        fn3 fn3Var2 = new fn3();
        this.d0 = fn3Var2;
        rp1 rp1Var = null;
        ho3Var.f(ho3.w, new in3(this, ea5Var, null));
        ho3Var.f(ho3.x, new r8(this, rp1Var, 4));
        fn3Var2.a(po3.b, new an3(i2));
        fn3Var2.a(j50.c, new an3(i2));
        fn3Var2.a(tg2.d, new an3(i2));
        if (fn3Var.f) {
            fn3Var2.c.put("DefaultTransformers", new an3(i));
        }
        fn3Var2.a(fp3.b, new an3(i2));
        ic1 ic1Var = zm3.b;
        fn3Var2.a(ic1Var, new an3(i2));
        if (fn3Var.e) {
            fn3Var2.a(lo3.d, new an3(i2));
        }
        fn3Var2.e = fn3Var.e;
        fn3Var2.f = fn3Var.f;
        fn3Var2.a.putAll(fn3Var.a);
        fn3Var2.b.putAll(fn3Var.b);
        fn3Var2.c.putAll(fn3Var.c);
        if (fn3Var.f) {
            fn3Var2.a(fo3.b, new an3(i2));
        }
        pu puVar = ba2.a;
        fn3Var2.a(ic1Var, new ta1(fn3Var2));
        Iterator it = fn3Var2.a.values().iterator();
        while (it.hasNext()) {
            ((z83) it.next()).n(this);
        }
        Iterator it2 = fn3Var2.c.values().iterator();
        while (it2.hasNext()) {
            ((z83) it2.next()).n(this);
        }
        this.Y.f(ho3.o, new db(this, rp1Var, 5));
        ln3.X.incrementAndGet(ea5Var);
        vq1 vq1VarQ = this.W.Q(m7aVar);
        vq1VarQ.getClass();
        ((t04) vq1VarQ).b0(new ip1(21, ea5Var));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Exception {
        boolean zIsTerminated;
        if (e0.compareAndSet(this, 0, 1)) {
            wl1 wl1Var = (wl1) this.b0.b(qn3.a);
            for (pu puVar : df1.m0(wl1Var.c().keySet())) {
                puVar.getClass();
                Object objB = wl1Var.b(puVar);
                if (objB instanceof AutoCloseable) {
                    AutoCloseable autoCloseable = (AutoCloseable) objB;
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else {
                        if (!(autoCloseable instanceof ExecutorService)) {
                            b66.j();
                            return;
                        }
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    }
                }
            }
            this.V.y0();
        }
    }

    @Override // defpackage.gr1
    public final xq1 g() {
        return this.W;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(no3 no3Var, sp1 sp1Var) {
        bn3 bn3Var;
        if (sp1Var instanceof bn3) {
            bn3Var = (bn3) sp1Var;
            int i = bn3Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                bn3Var.Z = i - Integer.MIN_VALUE;
            } else {
                bn3Var = new bn3(this, sp1Var);
            }
        } else {
            bn3Var = new bn3(this, sp1Var);
        }
        Object objA = bn3Var.X;
        int i2 = bn3Var.Z;
        if (i2 == 0) {
            fy9.e(objA);
            this.c0.t(v58.a);
            Object obj = no3Var.d;
            bn3Var.Z = 1;
            objA = this.X.a(no3Var, obj, bn3Var);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objA);
        }
        objA.getClass();
        return (en3) objA;
    }

    public final String toString() {
        return "HttpClient[" + this.U + ']';
    }
}
