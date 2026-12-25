package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tk1 implements ComponentCallbacks2, ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ uk1 U;

    public tk1(uk1 uk1Var) {
        this.U = uk1Var;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.U.f(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        uk1 uk1Var = this.U;
        uk1Var.g.a.clear();
        n56 n56Var = uk1Var.h;
        synchronized (n56Var) {
            n56Var.a.c();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        uk1 uk1Var = this.U;
        uk1Var.g.a.clear();
        n56 n56Var = uk1Var.h;
        synchronized (n56Var) {
            n56Var.a.c();
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        this.U.t.c.setValue(Boolean.valueOf(z));
    }
}
