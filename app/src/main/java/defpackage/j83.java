package defpackage;

import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j83 extends x1 implements ge5 {
    public final int c;
    public final int d;
    public final lu e;
    public final /* synthetic */ l83 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j83(l83 l83Var, int i, int i2, lu luVar) {
        super(4);
        this.f = l83Var;
        this.c = i;
        this.d = i2;
        this.e = luVar;
    }

    @Override // defpackage.ge5
    public final void a(Object obj) {
        int i;
        Object obj2;
        k83 k83Var;
        AutoCloseable autoCloseableO0;
        boolean zIsTerminated;
        k83 k83Var2 = k83.X;
        boolean z = obj instanceof oe5;
        ke5 ke5Var = (ke5) ((z || obj == null) ? null : obj);
        if (ke5Var != null) {
            if (ke5Var instanceof gq6) {
                autoCloseableO0 = ((gq6) ke5Var).o0();
            } else {
                gq6 gq6Var = (gq6) ke5Var.r(m26.a(gq6.class));
                autoCloseableO0 = gq6Var != null ? gq6Var.o0() : new gq6(ke5Var, new uu4(ke5Var));
            }
            if (!((ei1) this.b).e0(new me5(autoCloseableO0))) {
                if (autoCloseableO0 instanceof AutoCloseable) {
                    autoCloseableO0.close();
                } else {
                    if (!(autoCloseableO0 instanceof ExecutorService)) {
                        b66.j();
                        return;
                    }
                    ExecutorService executorService = (ExecutorService) autoCloseableO0;
                    if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                        executorService.shutdown();
                        boolean z2 = false;
                        while (!zIsTerminated) {
                            try {
                                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                            } catch (InterruptedException unused) {
                                if (!z2) {
                                    executorService.shutdownNow();
                                    z2 = true;
                                }
                            }
                        }
                        if (z2) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            }
        } else {
            ei1 ei1Var = (ei1) this.b;
            if (z || obj == null) {
                i = obj == null ? 2 : ((oe5) obj).a;
            } else {
                i = 1;
            }
            ei1Var.e0(new me5(new oe5(i)));
        }
        lu luVar = this.e;
        luVar.getClass();
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = lu.b;
        if (atomicIntegerFieldUpdater.decrementAndGet(luVar) == 0) {
            Iterator it = this.f.h.iterator();
            it.getClass();
            if (it.hasNext()) {
                throw uq1.h(it);
            }
            l83 l83Var = this.f;
            lu luVar2 = l83Var.g;
            luVar2.getClass();
            if (atomicIntegerFieldUpdater.decrementAndGet(luVar2) != 0) {
                return;
            }
            ou ouVar = l83Var.f;
            do {
                obj2 = ouVar.a;
                k83 k83Var3 = (k83) obj2;
                int iOrdinal = k83Var3.ordinal();
                if (iOrdinal == 0) {
                    k83Var = k83.W;
                } else {
                    if (iOrdinal != 1) {
                        throw new IllegalStateException("Unexpected frame state for " + l83Var + "! State is " + k83Var3 + ' ');
                    }
                    k83Var = k83Var2;
                }
            } while (!ouVar.a(obj2, k83Var));
            Iterator it2 = l83Var.h.iterator();
            it2.getClass();
            if (it2.hasNext()) {
                throw uq1.h(it2);
            }
            if (k83Var == k83Var2) {
                Iterator it3 = l83Var.h.iterator();
                it3.getClass();
                if (it3.hasNext()) {
                    throw uq1.h(it3);
                }
            }
        }
    }
}
