package defpackage;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bm1 implements ComponentCallbacks {
    public final Context U;
    public final dq6 V;
    public final dq6 W;
    public int X;

    public bm1(Context context) {
        this.U = context;
        dq6 dq6VarB = es9.b(1, 4, null);
        this.V = dq6VarB;
        this.W = dq6VarB;
        this.X = xq7.t(context);
        am1 am1Var = new am1(0, this);
        context.registerComponentCallbacks(this);
        Object systemService = context.getSystemService("display");
        DisplayManager displayManager = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
        if (displayManager != null) {
            displayManager.registerDisplayListener(am1Var, new Handler(Looper.getMainLooper()));
        }
        Configuration configuration = context.getResources().getConfiguration();
        configuration.getClass();
        dq6VarB.r(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        this.X = xq7.t(this.U);
        this.V.r(new Configuration(configuration));
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
