package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hh implements Application.ActivityLifecycleCallbacks {
    public final double U;
    public final /* synthetic */ jh V;

    public hh(jh jhVar, w06 w06Var) {
        this.V = jhVar;
        t06 t06Var = w06Var.a;
        yx2 yx2Var = ns3.a;
        Object obj = t06Var.b.n.a.get(ns3.d);
        this.U = ((Number) (obj == null ? Double.valueOf(1.0d) : obj)).doubleValue();
    }

    public final void a(Context context) {
        long j;
        double d = this.U;
        if (d == 1.0d) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
        jh jhVar = this.V;
        w06 w06Var = (w06) ((WeakReference) jhVar.b).get();
        if (w06Var == null) {
            jhVar.f();
            return;
        }
        b16 b16VarC = w06Var.c();
        if (b16VarC != null) {
            synchronized (b16VarC.c) {
                j = b16VarC.a.U;
            }
            b16VarC.a((long) (d * j));
        }
    }

    public final void b(Context context) {
        long j;
        if (this.U == 1.0d) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this);
        jh jhVar = this.V;
        w06 w06Var = (w06) ((WeakReference) jhVar.b).get();
        if (w06Var == null) {
            jhVar.f();
            return;
        }
        b16 b16VarC = w06Var.c();
        if (b16VarC != null) {
            synchronized (b16VarC.c) {
                j = b16VarC.a.U;
            }
            b16VarC.a(j);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
