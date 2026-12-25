package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ol0 implements m87 {
    public static final fw V = new fw("camerax.core.appConfig.cameraFactoryProvider", th0.class, null);
    public static final fw W = new fw("camerax.core.appConfig.deviceSurfaceManagerProvider", rf0.class, null);
    public static final fw X = new fw("camerax.core.appConfig.useCaseConfigFactoryProvider", sf0.class, null);
    public static final fw Y = new fw("camerax.core.appConfig.cameraExecutor", Executor.class, null);
    public static final fw Z = new fw("camerax.core.appConfig.schedulerHandler", Handler.class, null);
    public static final fw a0 = new fw("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE, null);
    public static final fw b0 = new fw("camerax.core.appConfig.availableCamerasLimiter", wj0.class, null);
    public static final fw c0 = new fw("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE, null);
    public static final fw d0 = new fw("camerax.core.appConfig.cameraProviderInitRetryPolicy", r66.class, null);
    public static final fw e0 = new fw("camerax.core.appConfig.quirksSettings", zy5.class, null);
    public static final fw f0 = new fw("camerax.core.appConfig.repeatingStreamForced", Boolean.TYPE, null);
    public final td5 U;

    public ol0(td5 td5Var) {
        this.U = td5Var;
    }

    public final wj0 d() {
        return (wj0) this.U.c(b0, null);
    }

    public final th0 e() {
        return (th0) this.U.c(V, null);
    }

    public final long g() {
        return ((Long) this.U.c(c0, -1L)).longValue();
    }

    public final rf0 q() {
        return (rf0) this.U.c(W, null);
    }

    public final sf0 r() {
        return (sf0) this.U.c(X, null);
    }

    @Override // defpackage.a06
    public final zl1 s() {
        return this.U;
    }
}
