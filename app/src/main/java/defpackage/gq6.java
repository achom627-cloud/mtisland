package defpackage;

import android.media.Image;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gq6 implements ke5 {
    public final ke5 U;
    public final uu4 V;
    public final ju W = f4a.a(false);

    public gq6(ke5 ke5Var, uu4 uu4Var) {
        this.U = ke5Var;
        this.V = uu4Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean zIsTerminated;
        if (this.W.a()) {
            uu4 uu4Var = this.V;
            lu luVar = (lu) uu4Var.W;
            luVar.getClass();
            if (lu.b.decrementAndGet(luVar) == 0) {
                ou ouVar = (ou) uu4Var.X;
                ouVar.getClass();
                ((fe1) ou.b.getAndSet(ouVar, null)).getClass();
                ke5 ke5Var = (ke5) uu4Var.V;
                if (ke5Var instanceof AutoCloseable) {
                    ke5Var.close();
                    return;
                }
                if (!(ke5Var instanceof ExecutorService)) {
                    b66.j();
                    return;
                }
                ExecutorService executorService = (ExecutorService) ke5Var;
                if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                    return;
                }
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

    /* JADX WARN: Code duplicated, block: B:4:0x0009  */
    public final gq6 o0() {
        int i;
        int i2;
        gq6 gq6Var;
        if (this.W.b()) {
            gq6Var = null;
        } else {
            uu4 uu4Var = this.V;
            lu luVar = (lu) uu4Var.W;
            do {
                i = luVar.a;
                i2 = i == 0 ? 0 : i + 1;
            } while (!lu.b.compareAndSet(luVar, i, i2));
            if ((i2 != 0 ? (ke5) uu4Var.V : null) != null) {
                gq6Var = new gq6(this.U, this.V);
            } else {
                gq6Var = null;
            }
        }
        if (gq6Var != null) {
            return gq6Var;
        }
        ev2.r("Required value was null.");
        return null;
    }

    @Override // defpackage.vn7
    public final Object r(pb1 pb1Var) {
        if (this.W.b()) {
            return null;
        }
        if (pb1Var.equals(m26.a(gq6.class)) || pb1Var.equals(m26.a(ke5.class)) || pb1Var.equals(m26.a(ot3.class))) {
            return this;
        }
        if (!pb1Var.equals(m26.a(Image.class))) {
            return this.U.r(pb1Var);
        }
        throw new UnsupportedOperationException("Cannot unwrap " + this + " as android.media.Image. Use setFinalizerinstead and close all outstanding references.");
    }

    public final String toString() {
        return this.U.toString();
    }
}
