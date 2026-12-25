package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o92 extends lw2 implements Executor {
    public static final o92 W = new o92();
    public static final zq1 X;

    static {
        zm7 zm7Var = zm7.W;
        int i = m77.a;
        if (64 >= i) {
            i = 64;
        }
        X = zm7Var.u0(x7a.g(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // defpackage.zq1
    public final void T(xq1 xq1Var, Runnable runnable) {
        X.T(xq1Var, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        T(gr2.U, runnable);
    }

    @Override // defpackage.zq1
    public final void o0(xq1 xq1Var, Runnable runnable) {
        X.o0(xq1Var, runnable);
    }

    @Override // defpackage.zq1
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.zq1
    public final zq1 u0(int i) {
        return zm7.W.u0(i);
    }
}
