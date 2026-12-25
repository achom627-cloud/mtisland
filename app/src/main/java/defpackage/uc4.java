package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uc4 extends zq1 implements mb2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b0 = AtomicIntegerFieldUpdater.newUpdater(uc4.class, "runningWorkers$volatile");
    public final /* synthetic */ mb2 W;
    public final zq1 X;
    public final int Y;
    public final sf4 Z;
    public final Object a0;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public uc4(zq1 zq1Var, int i) {
        mb2 mb2Var = zq1Var instanceof mb2 ? (mb2) zq1Var : null;
        this.W = mb2Var == null ? f92.a : mb2Var;
        this.X = zq1Var;
        this.Y = i;
        this.Z = new sf4();
        this.a0 = new Object();
    }

    @Override // defpackage.zq1
    public final void T(xq1 xq1Var, Runnable runnable) {
        Runnable runnableV0;
        this.Z.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b0;
        if (atomicIntegerFieldUpdater.get(this) >= this.Y || !w0() || (runnableV0 = v0()) == null) {
            return;
        }
        try {
            s69.d(this.X, this, new ju8(this, runnableV0, false, 3));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.mb2
    public final void g(long j, wl0 wl0Var) {
        this.W.g(j, wl0Var);
    }

    @Override // defpackage.zq1
    public final void o0(xq1 xq1Var, Runnable runnable) {
        Runnable runnableV0;
        this.Z.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b0;
        if (atomicIntegerFieldUpdater.get(this) >= this.Y || !w0() || (runnableV0 = v0()) == null) {
            return;
        }
        try {
            this.X.o0(this, new ju8(this, runnableV0, false, 3));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.zq1
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.X);
        sb.append(".limitedParallelism(");
        return kq5.p(sb, this.Y, ')');
    }

    @Override // defpackage.zq1
    public final zq1 u0(int i) {
        gaa.a(i);
        return i >= this.Y ? this : super.u0(i);
    }

    public final Runnable v0() {
        while (true) {
            Runnable runnable = (Runnable) this.Z.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.a0) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b0;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.Z.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean w0() {
        synchronized (this.a0) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b0;
            if (atomicIntegerFieldUpdater.get(this) >= this.Y) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // defpackage.mb2
    public final mf2 y(long j, Runnable runnable, xq1 xq1Var) {
        return this.W.y(j, runnable, xq1Var);
    }
}
