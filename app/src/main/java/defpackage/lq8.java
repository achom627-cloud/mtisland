package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lq8 implements Runnable {
    public final /* synthetic */ int U;
    public Object V;

    public /* synthetic */ lq8(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xu8 xu8Var;
        bt8 bt8Var;
        switch (this.U) {
            case 0:
                pq8 pq8Var = (pq8) this.V;
                h30 h30Var = pq8Var.d;
                h30Var.C(0);
                z30 z30Var = pu8.k;
                h30Var.B(24, z30Var);
                pq8Var.d(z30Var);
                return;
            case 1:
                kv8 kv8Var = (kv8) this.V;
                if (kv8Var == null || (xu8Var = kv8Var.b0) == null) {
                    return;
                }
                this.V = null;
                if (xu8Var.isDone()) {
                    Object obj = kv8Var.U;
                    if (obj == null) {
                        if (xu8Var.isDone()) {
                            if (kt8.a0.j(kv8Var, null, kv8.h(xu8Var))) {
                                kv8.j(kv8Var);
                                return;
                            }
                            return;
                        }
                        zs8 zs8Var = new zs8(kv8Var, xu8Var);
                        if (kt8.a0.j(kv8Var, null, zs8Var)) {
                            try {
                                xu8Var.b(zs8Var, bu8.U);
                                return;
                            } catch (Throwable th) {
                                try {
                                    bt8Var = new bt8(th);
                                    break;
                                } catch (Error | Exception unused) {
                                    bt8Var = bt8.b;
                                }
                                kt8.a0.j(kv8Var, zs8Var, bt8Var);
                                return;
                            }
                        }
                        obj = kv8Var.U;
                    }
                    if (obj instanceof ys8) {
                        xu8Var.cancel(((ys8) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = kv8Var.c0;
                    kv8Var.c0 = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (jAbs > 10) {
                                str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (kt8.a0.j(kv8Var, null, new bt8(new dv8(str)))) {
                                kv8.j(kv8Var);
                            }
                            throw th2;
                        }
                    }
                    if (kt8.a0.j(kv8Var, null, new bt8(new dv8(str + ": " + xu8Var.toString())))) {
                        kv8.j(kv8Var);
                    }
                    xu8Var.cancel(true);
                    return;
                } catch (Throwable th3) {
                    xu8Var.cancel(true);
                    throw th3;
                }
            default:
                synchronized (((v39) this.V).W) {
                    ((gb5) ((v39) this.V).X).b();
                    break;
                }
                return;
        }
    }

    public /* synthetic */ lq8() {
        this.U = 1;
    }
}
