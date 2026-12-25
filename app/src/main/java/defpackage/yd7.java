package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yd7 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ op2 V;
    public final /* synthetic */ hj0 W;

    public /* synthetic */ yd7(op2 op2Var, hj0 hj0Var, int i) {
        this.U = i;
        this.V = op2Var;
        this.W = hj0Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        fj0 fj0Var = fj0.W;
        hj0 hj0Var = this.W;
        op2 op2Var = this.V;
        switch (i) {
            case 0:
                ((aj0) op2Var.f).getClass();
                HandlerThread handlerThread = new HandlerThread("CXCP-Camera-H", op2Var.d);
                handlerThread.start();
                hj0Var.a(fj0Var, new cx6(6, handlerThread));
                return new Handler(handlerThread.getLooper());
            default:
                Executor executor = ((aj0) op2Var.f).a;
                if (executor != null) {
                    return executor;
                }
                ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1, new wh(op2Var.d, zh.b(zh.b, "CXCP-Camera-E")));
                executorServiceNewFixedThreadPool.getClass();
                hj0Var.a(fj0Var, new cx6(7, executorServiceNewFixedThreadPool));
                return executorServiceNewFixedThreadPool;
        }
    }
}
