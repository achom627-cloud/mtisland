package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class si1 implements ViewTreeObserver.OnDrawListener, Runnable, Executor {
    public final long U = SystemClock.uptimeMillis() + 10000;
    public Runnable V;
    public boolean W;
    public final /* synthetic */ ui1 X;

    public si1(ui1 ui1Var) {
        this.X = ui1Var;
    }

    public final void a(View view) {
        if (this.W) {
            return;
        }
        this.W = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        this.V = runnable;
        View decorView = this.X.getWindow().getDecorView();
        decorView.getClass();
        if (!this.W) {
            decorView.postOnAnimation(new b0(10, this));
        } else if (oz3.d(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        Runnable runnable = this.V;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.U) {
                this.W = false;
                this.X.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.V = null;
        w83 w83Var = (w83) this.X.a0.getValue();
        synchronized (w83Var.a) {
            z = w83Var.b;
        }
        if (z) {
            this.W = false;
            this.X.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.X.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
