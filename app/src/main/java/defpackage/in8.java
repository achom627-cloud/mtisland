package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class in8 implements Executor {
    public static final Logger W = Logger.getLogger(in8.class.getName());
    public boolean U;
    public ArrayDeque V;

    public final void a() {
        while (true) {
            Runnable runnable = (Runnable) this.V.poll();
            if (runnable == null) {
                return;
            }
            try {
                runnable.run();
            } catch (Throwable th) {
                W.logp(Level.SEVERE, "io.grpc.internal.SerializeReentrantCallsDirectExecutor", "completeQueuedTasks", "Exception while executing runnable ".concat(runnable.toString()), th);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c89.n(runnable, "'task' must not be null.");
        if (this.U) {
            if (this.V == null) {
                this.V = new ArrayDeque(4);
            }
            this.V.add(runnable);
            return;
        }
        this.U = true;
        try {
            runnable.run();
            if (this.V != null) {
                a();
            }
            this.U = false;
        } catch (Throwable th) {
            try {
                Logger logger = W;
                Level level = Level.SEVERE;
                String strValueOf = String.valueOf(runnable);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 35);
                sb.append("Exception while executing runnable ");
                sb.append(strValueOf);
                logger.logp(level, "io.grpc.internal.SerializeReentrantCallsDirectExecutor", "execute", sb.toString(), th);
                if (this.V != null) {
                }
            } finally {
                if (this.V != null) {
                    a();
                }
                this.U = false;
            }
        }
    }
}
