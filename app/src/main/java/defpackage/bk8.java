package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bk8 implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ rk8 a;

    public bk8(rk8 rk8Var) {
        this.a = rk8Var;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Logger logger = rk8.b0;
        Level level = Level.SEVERE;
        rk8 rk8Var = this.a;
        String strValueOf = String.valueOf(rk8Var.b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 59);
        sb.append('[');
        sb.append(strValueOf);
        sb.append("] Uncaught exception in the SynchronizationContext. Panic!");
        logger.logp(level, "io.grpc.internal.ManagedChannelImpl$3", "uncaughtException", sb.toString(), th);
        try {
            rk8Var.m(th);
        } catch (Throwable th2) {
            String strValueOf2 = String.valueOf(rk8Var.b);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 37);
            sb2.append('[');
            sb2.append(strValueOf2);
            sb2.append("] Uncaught exception while panicking");
            logger.logp(level, "io.grpc.internal.ManagedChannelImpl$3", "uncaughtException", sb2.toString(), th2);
        }
    }
}
