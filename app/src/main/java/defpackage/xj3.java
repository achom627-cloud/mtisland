package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xj3 implements Executor {
    public static volatile xj3 W;
    public final /* synthetic */ int U;
    public final Object V;

    public xj3(int i) {
        this.U = i;
        switch (i) {
            case 3:
                z38 z38Var = new z38(Looper.getMainLooper());
                Looper.getMainLooper();
                this.V = z38Var;
                break;
            default:
                this.V = Executors.newSingleThreadExecutor(new wj3(0));
                break;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                ((ExecutorService) obj).execute(runnable);
                return;
            case 1:
                runnable.getClass();
                Handler handler = (Handler) obj;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 2:
                ((Executor) obj).execute(new da6(0, runnable));
                return;
            default:
                ((z38) obj).post(runnable);
                return;
        }
    }

    public xj3(ExecutorService executorService) {
        this.U = 2;
        this.V = executorService;
    }

    public xj3(Handler handler) {
        this.U = 1;
        handler.getClass();
        this.V = handler;
    }
}
