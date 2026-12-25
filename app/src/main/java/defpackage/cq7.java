package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cq7 {
    public final lc0 a;
    public final ql6 b;
    public final ThreadLocal c;
    public final ic d;
    public final lc0 e;

    public cq7(lc0 lc0Var, Executor executor, zq1 zq1Var) {
        executor.getClass();
        this.a = lc0Var;
        new Handler(Looper.getMainLooper());
        this.b = new ql6(executor);
        this.c = new ThreadLocal();
        ic icVar = new ic(2, this);
        this.d = icVar;
        this.e = l69.a(lc0Var.V.F(e7a.a()).F(jv9.b(icVar)));
    }
}
