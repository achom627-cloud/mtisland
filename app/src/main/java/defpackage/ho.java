package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ho implements Executor {
    public final /* synthetic */ int U;
    public final Object V;
    public Object W;
    public final Object X;
    public final Object Y;

    public ho(Executor executor) {
        this.U = 1;
        this.Y = executor;
        this.V = new ArrayDeque();
        this.X = new Object();
    }

    public void a() {
        switch (this.U) {
            case 0:
                synchronized (this.X) {
                    try {
                        Runnable runnable = (Runnable) ((ArrayDeque) this.V).poll();
                        this.W = runnable;
                        if (runnable != null) {
                            ((ke2) this.Y).execute(runnable);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                synchronized (this.X) {
                    Object objPoll = ((ArrayDeque) this.V).poll();
                    Runnable runnable2 = (Runnable) objPoll;
                    this.W = runnable2;
                    if (objPoll != null) {
                        ((Executor) this.Y).execute(runnable2);
                    }
                    break;
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.U) {
            case 0:
                synchronized (this.X) {
                    try {
                        ((ArrayDeque) this.V).add(new kd(2, this, runnable));
                        if (((Runnable) this.W) == null) {
                            a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 1:
                runnable.getClass();
                synchronized (this.X) {
                    ((ArrayDeque) this.V).offer(new yc6(7, runnable, this));
                    if (((Runnable) this.W) == null) {
                        a();
                    }
                    break;
                }
                return;
            default:
                try {
                    ((Executor) this.X).execute(runnable);
                    return;
                } catch (RuntimeException e) {
                    if (((w5a) ((zw7) this.V).V).e()) {
                        ((i86) this.Y).g();
                    } else {
                        ((p87) this.W).a(e);
                    }
                    throw e;
                }
        }
    }

    public /* synthetic */ ho(Executor executor, zw7 zw7Var, i86 i86Var, p87 p87Var) {
        this.U = 2;
        this.X = executor;
        this.V = zw7Var;
        this.Y = i86Var;
        this.W = p87Var;
    }

    public ho(ke2 ke2Var) {
        this.U = 0;
        this.X = new Object();
        this.V = new ArrayDeque();
        this.Y = ke2Var;
    }
}
