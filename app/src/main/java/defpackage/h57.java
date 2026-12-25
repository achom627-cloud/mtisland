package defpackage;

import android.view.Surface;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h57 implements AutoCloseable {
    public final t17 U;
    public final ix5 V;
    public final wk0 W;
    public final Map X;
    public final Object Y;
    public final LinkedHashMap Z;
    public final LinkedHashMap a0;
    public boolean b0;
    public boolean c0;

    public h57(t17 t17Var, pb2 pb2Var, wk0 wk0Var, Map map) {
        pb2Var.getClass();
        map.getClass();
        this.U = t17Var;
        this.V = pb2Var;
        this.W = wk0Var;
        this.X = map;
        this.Y = new Object();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            ((vs3) entry.getValue()).getClass();
            linkedHashMap.put(key, null);
        }
        this.Z = linkedHashMap;
        this.a0 = new LinkedHashMap();
        this.b0 = true;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean zIsTerminated;
        synchronized (this.Y) {
            if (this.c0) {
                return;
            }
            this.c0 = true;
            this.Z.clear();
            List<AutoCloseable> listM0 = df1.m0(this.a0.values());
            this.a0.clear();
            for (AutoCloseable autoCloseable : listM0) {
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
    }

    public final void g() {
        Map linkedHashMap;
        synchronized (this.Y) {
            linkedHashMap = new LinkedHashMap();
            loop0: for (r17 r17Var : this.U.W) {
                ArrayList arrayList = r17Var.l;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    sk0 sk0Var = (sk0) obj;
                    Surface surface = (Surface) this.Z.get(new u17(sk0Var.a));
                    if (surface == null) {
                        if (!(r17Var.f != null)) {
                            linkedHashMap = lr2.U;
                            break loop0;
                        }
                    } else {
                        linkedHashMap.put(new u17(sk0Var.a), surface);
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        cf0 cf0Var = (cf0) this.V.get();
        cf0Var.getClass();
        synchronized (cf0Var.q) {
            if (cf0Var.e()) {
                return;
            }
            cf0Var.A = linkedHashMap;
            m11 m11Var = cf0Var.z;
            if (m11Var != null) {
                m11Var.e(linkedHashMap);
            }
        }
    }

    public final void h() {
        synchronized (this.Y) {
            try {
                if (this.c0) {
                    throw new IllegalStateException("Check failed.");
                }
                for (Surface surface : this.Z.values()) {
                    this.a0.put(surface, this.W.a(surface));
                }
                this.b0 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m() throws Exception {
        List<AutoCloseable> listM0;
        boolean zIsTerminated;
        synchronized (this.Y) {
            this.b0 = false;
            listM0 = df1.m0(this.a0.values());
            this.a0.clear();
        }
        for (AutoCloseable autoCloseable : listM0) {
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
}
