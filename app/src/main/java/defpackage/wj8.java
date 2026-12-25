package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wj8 implements Runnable {
    public static final Logger V = Logger.getLogger(wj8.class.getName());
    public final Runnable U;

    public wj8(Runnable runnable) {
        this.U = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.U;
        try {
            runnable.run();
        } catch (Throwable th) {
            V.logp(Level.SEVERE, "io.grpc.internal.LogExceptionRunnable", "run", "Exception while executing runnable ".concat(runnable.toString()), th);
            Object obj = pv8.a;
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new AssertionError(th);
            }
            throw ((Error) th);
        }
    }

    public final String toString() {
        String string = this.U.toString();
        StringBuilder sb = new StringBuilder(string.length() + 22);
        sb.append("LogExceptionRunnable(");
        sb.append(string);
        sb.append(')');
        return sb.toString();
    }
}
