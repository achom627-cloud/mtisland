package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class of8 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ qf8 V;

    public /* synthetic */ of8(qf8 qf8Var, int i) {
        this.U = i;
        this.V = qf8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o29 o29VarB;
        int i = 1;
        switch (this.U) {
            case 0:
                qf8 qf8Var = this.V;
                synchronized (qf8Var) {
                    try {
                        if (qf8Var.h(1)) {
                            qf8Var.i(2);
                            try {
                                boolean z = qf8Var.y;
                                rg8 rg8Var = qf8Var.u;
                                if (z) {
                                    int i2 = rg8Var.a().applicationInfo.uid;
                                    jf8 jf8Var = qf8Var.t;
                                    if (jf8Var instanceof cf8) {
                                        o29VarB = ((cf8) jf8Var).b(i2);
                                    } else {
                                        pf8 pf8Var = new pf8(qf8Var, i2);
                                        Executor executor = qf8Var.s;
                                        o29 o29Var = new o29();
                                        o29Var.b0 = new k29(o29Var, pf8Var);
                                        executor.execute(o29Var);
                                        o29VarB = o29Var;
                                    }
                                    qf8Var.g.add(o29VarB);
                                    kf8 kf8Var = new kf8(qf8Var);
                                    o29VarB.a(new ca3(24, o29VarB, kf8Var), qf8Var.s);
                                } else {
                                    rg8Var.b();
                                }
                                qf8Var.B = qf8Var.b.schedule(new of8(qf8Var, i), qf8Var.w, TimeUnit.MILLISECONDS);
                                return;
                            } catch (qe8 e) {
                                qf8Var.f(e.U, true);
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                qf8 qf8Var2 = this.V;
                synchronized (qf8Var2) {
                    if (qf8Var2.h(2)) {
                        qf8Var2.B = null;
                        long j = qf8Var2.w;
                        pe8 pe8Var = pe8.h;
                        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 25);
                        sb.append("Connect timeout ");
                        sb.append(j);
                        sb.append("ms lapsed");
                        qf8Var2.f(pe8Var.e(sb.toString()), true);
                    }
                    break;
                }
                return;
            default:
                qf8 qf8Var3 = this.V;
                synchronized (qf8Var3) {
                    try {
                        if (qf8Var3.h(4)) {
                            qf8Var3.f(qf8Var3.i, false);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }
}
