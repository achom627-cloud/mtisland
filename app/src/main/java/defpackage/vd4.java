package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vd4 implements le4 {
    public ArrayList U;
    public ArrayList V;
    public final boolean W;
    public final AtomicInteger X;
    public final le0 Y = l9a.c(new i36(29, this));
    public ie0 Z;

    public vd4(ArrayList arrayList, boolean z, ke2 ke2Var) {
        this.U = arrayList;
        this.V = new ArrayList(arrayList.size());
        this.W = z;
        this.X = new AtomicInteger(arrayList.size());
        a(new rc(9, this), faa.c());
        if (this.U.isEmpty()) {
            this.Z.a(new ArrayList(this.V));
            return;
        }
        for (int i = 0; i < this.U.size(); i++) {
            this.V.add(null);
        }
        ArrayList arrayList2 = this.U;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            le4 le4Var = (le4) arrayList2.get(i2);
            le4Var.a(new wp(this, i2, le4Var, 1), ke2Var);
        }
    }

    @Override // defpackage.le4
    public final void a(Runnable runnable, Executor executor) {
        this.Y.V.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ArrayList arrayList = this.U;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((le4) obj).cancel(z);
            }
        }
        return this.Y.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        ArrayList arrayList = this.U;
        if (arrayList != null && !isDone()) {
            int size = arrayList.size();
            int i = 0;
            loop0: while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                le4 le4Var = (le4) obj;
                while (!le4Var.isDone()) {
                    try {
                        le4Var.get();
                    } catch (Error e) {
                        throw e;
                    } catch (InterruptedException e2) {
                        throw e2;
                    } catch (Throwable unused) {
                        if (this.W) {
                            return (List) this.Y.V.get();
                        }
                    }
                }
            }
        }
        return (List) this.Y.V.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.Y.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.Y.V.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return (List) this.Y.V.get(j, timeUnit);
    }
}
