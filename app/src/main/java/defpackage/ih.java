package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ih implements ComponentCallbacks2 {
    public final /* synthetic */ jh U;

    public ih(jh jhVar) {
        this.U = jhVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        jh jhVar = this.U;
        synchronized (jhVar) {
            if (((w06) ((WeakReference) jhVar.b).get()) == null) {
                jhVar.f();
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        b16 b16VarC;
        long jD;
        jh jhVar = this.U;
        synchronized (jhVar) {
            try {
                w06 w06Var = (w06) ((WeakReference) jhVar.b).get();
                if (w06Var != null) {
                    t06 t06Var = w06Var.a;
                    if (i >= 40) {
                        b16 b16VarC2 = w06Var.c();
                        if (b16VarC2 != null) {
                            synchronized (b16VarC2.c) {
                                ((h16) b16VarC2.a.W).h(-1L);
                                ts8 ts8Var = b16VarC2.b;
                                ts8Var.b = 0;
                                ((LinkedHashMap) ts8Var.c).clear();
                            }
                        }
                    } else if (i >= 20) {
                        ((hh) jhVar.c).a(t06Var.a);
                    } else if (i >= 10 && (b16VarC = w06Var.c()) != null) {
                        synchronized (b16VarC.c) {
                            jD = ((h16) b16VarC.a.W).d();
                        }
                        long j = jD / 2;
                        synchronized (b16VarC.c) {
                            ((h16) b16VarC.a.W).h(j);
                        }
                    }
                } else {
                    jhVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
