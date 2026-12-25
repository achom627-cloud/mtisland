package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b07 implements Runnable {
    public static final Object b0 = new Object();
    public final Executor U;
    public final f95 V;
    public final AtomicReference X;
    public final AtomicBoolean W = new AtomicBoolean(true);
    public Object Y = b0;
    public int Z = -1;
    public boolean a0 = false;

    public b07(AtomicReference atomicReference, Executor executor, f95 f95Var) {
        this.X = atomicReference;
        this.U = executor;
        this.V = f95Var;
    }

    public final void a(int i) {
        synchronized (this) {
            try {
                if (this.W.get()) {
                    if (i <= this.Z) {
                        return;
                    }
                    this.Z = i;
                    if (this.a0) {
                        return;
                    }
                    this.a0 = true;
                    try {
                        this.U.execute(this);
                    } catch (Throwable unused) {
                        synchronized (this) {
                            this.a0 = false;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this) {
            try {
                if (!this.W.get()) {
                    this.a0 = false;
                    return;
                }
                Object obj = this.X.get();
                int i = this.Z;
                while (true) {
                    if (!Objects.equals(this.Y, obj)) {
                        this.Y = obj;
                        boolean z = obj instanceof fx;
                        f95 f95Var = this.V;
                        if (z) {
                            f95Var.onError(null);
                        } else {
                            f95Var.a(obj);
                        }
                    }
                    synchronized (this) {
                        try {
                            if (i == this.Z || !this.W.get()) {
                                break;
                                break;
                            } else {
                                obj = this.X.get();
                                i = this.Z;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                this.a0 = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
