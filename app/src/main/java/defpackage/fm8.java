package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fm8 {
    public final ScheduledExecutorService a;
    public final Executor b;
    public final zj8 c;
    public final lv8 d;
    public long e;
    public boolean f;
    public ScheduledFuture g;

    public fm8(zj8 zj8Var, Executor executor, ScheduledExecutorService scheduledExecutorService, lv8 lv8Var) {
        this.c = zj8Var;
        this.b = executor;
        this.a = scheduledExecutorService;
        this.d = lv8Var;
        lv8Var.a();
    }
}
