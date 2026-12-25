package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g83 implements AutoCloseable {
    public final l83 U;
    public final Set V;
    public final ju W;

    public g83(l83 l83Var) {
        pd4 pd4Var = l83Var.e;
        ArrayList arrayList = new ArrayList(ye1.r(pd4Var, 10));
        ListIterator listIterator = pd4Var.listIterator(0);
        while (true) {
            hk3 hk3Var = (hk3) listIterator;
            if (!hk3Var.hasNext()) {
                break;
            } else {
                arrayList.add(new u17(((j83) hk3Var.next()).c));
            }
        }
        Set setR0 = df1.r0(arrayList);
        this.U = l83Var;
        this.V = setR0;
        ArrayList arrayList2 = new ArrayList(ye1.r(pd4Var, 10));
        ListIterator listIterator2 = pd4Var.listIterator(0);
        while (true) {
            hk3 hk3Var2 = (hk3) listIterator2;
            if (!hk3Var2.hasNext()) {
                df1.r0(arrayList2);
                this.W = f4a.a(false);
                return;
            }
            arrayList2.add(new je5(((j83) hk3Var2.next()).d));
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        g();
    }

    public final void finalize() {
        if (g()) {
            Log.e("CXCP", "Failed to close " + this + "! This indicates a memory leak and could cause the camera to stall, or images to be lost.");
        }
    }

    public final boolean g() {
        boolean zIsTerminated;
        if (!this.W.a()) {
            return false;
        }
        l83 l83Var = this.U;
        i83 i83Var = l83Var.d;
        pd4 pd4Var = l83Var.e;
        lu luVar = (lu) i83Var.a;
        luVar.getClass();
        if (lu.b.decrementAndGet(luVar) == 0) {
            ((ei1) i83Var.b).e0(new me5(new oe5(2)));
        }
        int iB = pd4Var.b();
        for (int i = 0; i < iB; i++) {
            j83 j83Var = (j83) pd4Var.get(i);
            if (this.V.contains(new u17(j83Var.c))) {
                lu luVar2 = (lu) j83Var.a;
                luVar2.getClass();
                if (lu.b.decrementAndGet(luVar2) == 0) {
                    ((ei1) j83Var.b).e0(new me5(new oe5(2)));
                    ei1 ei1Var = (ei1) j83Var.b;
                    Object obj = null;
                    if (ei1Var.Z() && !ei1Var.isCancelled()) {
                        Object obj2 = ((me5) ei1Var.K()).a;
                        if (!(obj2 instanceof oe5) && obj2 != null) {
                            obj = obj2;
                        }
                    }
                    ke5 ke5Var = (gq6) obj;
                    if (ke5Var != null) {
                        if (ke5Var instanceof AutoCloseable) {
                            ke5Var.close();
                        } else if (ke5Var instanceof ExecutorService) {
                            ExecutorService executorService = (ExecutorService) ke5Var;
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
                        } else {
                            b66.j();
                        }
                    }
                }
            }
        }
        return true;
    }

    public final String toString() {
        return this.U.toString();
    }
}
