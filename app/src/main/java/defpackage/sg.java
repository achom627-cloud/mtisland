package defpackage;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sg implements os5, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {
    public static long b0;
    public final View U;
    public boolean W;
    public boolean Z;
    public long a0;
    public final PriorityQueue V = new PriorityQueue(11, new qg(0));
    public final Choreographer X = Choreographer.getInstance();
    public final rg Y = new rg();

    /* JADX WARN: Code duplicated, block: B:10:0x0040  */
    public sg(View view) {
        float refreshRate;
        this.U = view;
        if (b0 == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            b0 = (long) (1.0E9f / refreshRate);
        }
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            this.Z = true;
        }
    }

    @Override // defpackage.os5
    public final void a(ns5 ns5Var) {
        this.V.add(new ou5(1, ns5Var));
        if (this.W) {
            return;
        }
        this.W = true;
        this.U.post(this);
    }

    public final boolean b() {
        rg rgVar = this.Y;
        long jA = rgVar.a();
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", jA);
        boolean z = true;
        if (jA > 0) {
            PriorityQueue priorityQueue = this.V;
            Object objPeek = priorityQueue.peek();
            objPeek.getClass();
            if (!((ou5) objPeek).b.c(rgVar)) {
                priorityQueue.poll();
                z = false;
            }
            rgVar.a = false;
        }
        return z;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.Z) {
            this.a0 = j;
            this.U.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.Z = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.Z = false;
        this.U.removeCallbacks(this);
        this.X.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        PriorityQueue priorityQueue = this.V;
        if (!priorityQueue.isEmpty() && this.W && this.Z) {
            View view = this.U;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                boolean z = System.nanoTime() > (2 * b0) + nanos;
                rg rgVar = this.Y;
                rgVar.a = z;
                rgVar.b = Math.max(this.a0, nanos) + b0;
                boolean zB = false;
                while (!priorityQueue.isEmpty() && !zB) {
                    if (rgVar.a) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            zB = b();
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } else {
                        zB = b();
                    }
                }
                if (zB) {
                    this.X.postFrameCallback(this);
                } else {
                    this.W = false;
                }
                Trace.setCounter("compose:lazy:prefetch:available_time_nanos", 0L);
                return;
            }
        }
        this.W = false;
    }
}
