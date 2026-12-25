package defpackage;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nk2 implements n57, SurfaceTexture.OnFrameAvailableListener {
    public final lk2 a;
    public final HandlerThread b;
    public final ii3 c;
    public final Handler d;
    public int e;
    public boolean f;
    public final AtomicBoolean g;
    public final LinkedHashMap h;
    public SurfaceTexture i;
    public SurfaceTexture j;

    public nk2(ul2 ul2Var, fw3 fw3Var, fw3 fw3Var2) {
        Map map = Collections.EMPTY_MAP;
        this.e = 0;
        this.f = false;
        this.g = new AtomicBoolean(false);
        this.h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.d = handler;
        this.c = new ii3(handler);
        this.a = new lk2(fw3Var, fw3Var2);
        try {
            f(ul2Var);
        } catch (RuntimeException e) {
            a();
            throw e;
        }
    }

    @Override // defpackage.n57
    public final void a() {
        if (this.g.getAndSet(true)) {
            return;
        }
        e(new b0(14, this), new w8(5));
    }

    @Override // defpackage.n57
    public final void b(m57 m57Var) {
        if (this.g.get()) {
            m57Var.close();
            return;
        }
        kd kdVar = new kd(17, this, m57Var);
        Objects.requireNonNull(m57Var);
        e(kdVar, new b0(12, m57Var));
    }

    @Override // defpackage.n57
    public final void c(t57 t57Var) {
        if (this.g.get()) {
            t57Var.c();
        } else {
            e(new kd(16, this, t57Var), new oa2(t57Var, 0));
        }
    }

    public final void d() {
        if (this.f && this.e == 0) {
            LinkedHashMap linkedHashMap = this.h;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((m57) it.next()).close();
            }
            linkedHashMap.clear();
            lk2 lk2Var = this.a;
            if (((AtomicBoolean) lk2Var.W).getAndSet(false)) {
                ia3.c((Thread) lk2Var.Y);
                lk2Var.r();
            }
            lk2Var.h0 = -1;
            lk2Var.i0 = -1;
            this.b.quit();
        }
    }

    public final void e(Runnable runnable, Runnable runnable2) {
        try {
            this.c.execute(new k(9, this, runnable2, runnable));
        } catch (RejectedExecutionException e) {
            cba.h("DualSurfaceProcessor", "Unable to executor runnable", e);
            runnable2.run();
        }
    }

    public final void f(ul2 ul2Var) {
        Map map = Collections.EMPTY_MAP;
        ie0 ie0Var = new ie0();
        ie0Var.c = new j56();
        le0 le0Var = new le0(ie0Var);
        ie0Var.b = le0Var;
        ie0Var.a = uq1.class;
        try {
            e(new k(this, ul2Var, ie0Var), new w8(5));
            ie0Var.a = "Init GlRenderer";
        } catch (Exception e) {
            le0Var.c(e);
        }
        try {
            le0Var.get();
        } catch (InterruptedException | ExecutionException e2) {
            e = e2;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (!(e instanceof RuntimeException)) {
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
            throw ((RuntimeException) e);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.g.get() || (surfaceTexture2 = this.i) == null || this.j == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.j.updateTexImage();
        for (Map.Entry entry : this.h.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            m57 m57Var = (m57) entry.getKey();
            if (m57Var.W == 34) {
                try {
                    this.a.v(surfaceTexture.getTimestamp(), surface, m57Var, this.i, this.j);
                } catch (RuntimeException e) {
                    cba.d("DualSurfaceProcessor", "Failed to render with OpenGL.", e);
                }
            }
        }
    }
}
