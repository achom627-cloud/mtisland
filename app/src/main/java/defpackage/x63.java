package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x63 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ y63 V;

    public /* synthetic */ x63(y63 y63Var, int i) {
        this.U = i;
        this.V = y63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        y63 y63Var = this.V;
        switch (i) {
            case 0:
                ViewParent parent = y63Var.X.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                y63Var.a();
                View view = y63Var.X;
                if (view.isEnabled() && !view.isLongClickable() && y63Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    y63Var.a0 = true;
                    break;
                }
                break;
        }
    }
}
