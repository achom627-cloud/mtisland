package defpackage;

import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lt4 implements Closeable, ec4 {
    public static final ze3 Y = new ze3(0, "MobileVisionBase", "");
    public final AtomicBoolean U = new AtomicBoolean(false);
    public final ih9 V;
    public final i86 W;
    public final Executor X;

    public lt4(ih9 ih9Var, Executor executor) {
        this.V = ih9Var;
        i86 i86Var = new i86(14);
        this.W = i86Var;
        this.X = executor;
        ih9Var.b.incrementAndGet();
        w5a w5aVarA = ih9Var.a(executor, rm8.a, (zw7) i86Var.V);
        ro3 ro3Var = ro3.w0;
        w5aVarA.getClass();
        w5aVarA.a(q87.a, ro3Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @mb5(rb4.ON_DESTROY)
    public synchronized void close() {
        if (this.U.getAndSet(true)) {
            return;
        }
        this.W.g();
        ih9 ih9Var = this.V;
        Executor executor = this.X;
        if (ih9Var.b.get() <= 0) {
            throw new IllegalStateException();
        }
        ih9Var.a.h(new ju8(26, ih9Var, new p87()), executor);
    }
}
