package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vu5 extends dr2 {
    final /* synthetic */ wu5 this$0;

    /* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
    public static final class a extends dr2 {
        final /* synthetic */ wu5 this$0;

        public a(wu5 wu5Var) {
            this.this$0 = wu5Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            wu5 wu5Var = this.this$0;
            int i = wu5Var.V + 1;
            wu5Var.V = i;
            if (i == 1) {
                if (wu5Var.W) {
                    wu5Var.Z.d(rb4.ON_RESUME);
                    wu5Var.W = false;
                } else {
                    Handler handler = wu5Var.Y;
                    handler.getClass();
                    handler.removeCallbacks(wu5Var.a0);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            wu5 wu5Var = this.this$0;
            int i = wu5Var.U + 1;
            wu5Var.U = i;
            if (i == 1 && wu5Var.X) {
                wu5Var.Z.d(rb4.ON_START);
                wu5Var.X = false;
            }
        }
    }

    public vu5(wu5 wu5Var) {
        this.this$0 = wu5Var;
    }

    @Override // defpackage.dr2, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // defpackage.dr2, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        wu5 wu5Var = this.this$0;
        int i = wu5Var.V - 1;
        wu5Var.V = i;
        if (i == 0) {
            Handler handler = wu5Var.Y;
            handler.getClass();
            handler.postDelayed(wu5Var.a0, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        activity.registerActivityLifecycleCallbacks(new a(this.this$0));
    }

    @Override // defpackage.dr2, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        wu5 wu5Var = this.this$0;
        int i = wu5Var.U - 1;
        wu5Var.U = i;
        if (i == 0 && wu5Var.W) {
            wu5Var.Z.d(rb4.ON_STOP);
            wu5Var.X = true;
        }
    }
}
