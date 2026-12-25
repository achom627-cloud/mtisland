package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t37 implements sp3, ph8 {
    public volatile boolean U;
    public final Object V;
    public Collection W;

    public t37() {
        this.U = false;
        this.V = new ConcurrentHashMap();
        this.W = new LinkedBlockingQueue();
    }

    @Override // defpackage.sp3
    public synchronized eg4 a(String str) {
        s37 s37Var;
        s37Var = (s37) ((ConcurrentHashMap) this.V).get(str);
        if (s37Var == null) {
            s37Var = new s37(str, (LinkedBlockingQueue) this.W, this.U);
            ((ConcurrentHashMap) this.V).put(str, s37Var);
        }
        return s37Var;
    }

    public void b(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.U) {
                    runnable.run();
                } else {
                    ((List) this.W).add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ph8
    public void c() {
        if (this.U) {
            ((ph8) this.V).c();
        } else {
            b(new rc(22, this));
        }
    }

    @Override // defpackage.ph8
    public void i(xf8 xf8Var) {
        if (this.U) {
            ((ph8) this.V).i(xf8Var);
        } else {
            b(new ca3(this, xf8Var, false, 14));
        }
    }

    @Override // defpackage.ph8
    public void m(pe8 pe8Var, oh8 oh8Var, od8 od8Var) {
        b(new s51(this, pe8Var, oh8Var, od8Var, 3));
    }

    @Override // defpackage.ph8
    public void p(od8 od8Var) {
        b(new ju8(this, od8Var, false, 14));
    }

    public t37(ph8 ph8Var) {
        this.W = new ArrayList();
        this.V = ph8Var;
    }
}
