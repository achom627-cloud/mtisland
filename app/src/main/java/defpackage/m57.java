package defpackage;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m57 implements Closeable {
    public final Surface V;
    public final int W;
    public final Size X;
    public final float[] Y;
    public final float[] Z;
    public on1 a0;
    public Executor b0;
    public final le0 e0;
    public final ie0 f0;
    public final Object U = new Object();
    public boolean c0 = false;
    public boolean d0 = false;

    public m57(Surface surface, int i, Size size, hx hxVar, hx hxVar2) {
        float[] fArr = new float[16];
        this.Y = fArr;
        float[] fArr2 = new float[16];
        this.Z = fArr2;
        this.V = surface;
        this.W = i;
        this.X = size;
        g(fArr, new float[16], hxVar);
        g(fArr2, new float[16], hxVar2);
        ie0 ie0Var = new ie0();
        ie0Var.c = new j56();
        le0 le0Var = new le0(ie0Var);
        ie0Var.b = le0Var;
        try {
            this.f0 = ie0Var;
            ie0Var.a = "SurfaceOutputImpl close future complete";
        } catch (Exception e) {
            le0Var.c(e);
        }
        this.e0 = le0Var;
    }

    public static void g(float[] fArr, float[] fArr2, hx hxVar) {
        Matrix.setIdentityM(fArr, 0);
        if (hxVar == null) {
            return;
        }
        Size size = hxVar.a;
        boolean z = hxVar.e;
        int i = hxVar.d;
        r58.j(fArr);
        r58.i(fArr, i);
        if (z) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeG = uh7.g(i, size);
        android.graphics.Matrix matrixA = uh7.a(uh7.h(size), uh7.h(sizeG), i, z);
        RectF rectF = new RectF(hxVar.b);
        matrixA.mapRect(rectF);
        float width = rectF.left / sizeG.getWidth();
        float height = ((sizeG.getHeight() - rectF.height()) - rectF.top) / sizeG.getHeight();
        float fWidth = rectF.width() / sizeG.getWidth();
        float fHeight = rectF.height() / sizeG.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        oi0 oi0Var = hxVar.c;
        Matrix.setIdentityM(fArr2, 0);
        r58.j(fArr2);
        if (oi0Var != null) {
            bj9.f("Camera has no transform.", oi0Var.k());
            r58.i(fArr2, oi0Var.b().d());
            if (oi0Var.h()) {
                Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.U) {
            try {
                if (!this.d0) {
                    this.d0 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f0.a(null);
    }

    public final Surface h(ii3 ii3Var, on1 on1Var) {
        boolean z;
        synchronized (this.U) {
            this.b0 = ii3Var;
            this.a0 = on1Var;
            z = this.c0;
        }
        if (z) {
            m();
        }
        return this.V;
    }

    public final void m() {
        Executor executor;
        on1 on1Var;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.U) {
            try {
                if (this.b0 == null || (on1Var = this.a0) == null) {
                    this.c0 = true;
                } else if (!this.d0) {
                    atomicReference.set(on1Var);
                    executor = this.b0;
                    this.c0 = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new yc6(3, this, atomicReference));
            } catch (RejectedExecutionException e) {
                if (cba.f("SurfaceOutputImpl", 3)) {
                    Log.d("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e);
                }
            }
        }
    }
}
