package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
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
public final class qa2 implements n57, SurfaceTexture.OnFrameAvailableListener {
    public final dc5 a;
    public final HandlerThread b;
    public final ii3 c;
    public final Handler d;
    public final AtomicBoolean e;
    public final float[] f;
    public final float[] g;
    public final LinkedHashMap h;
    public int i;
    public boolean j;
    public final ArrayList k;

    public qa2(ul2 ul2Var) {
        Map map = Collections.EMPTY_MAP;
        this.e = new AtomicBoolean(false);
        this.f = new float[16];
        this.g = new float[16];
        this.h = new LinkedHashMap();
        this.i = 0;
        this.j = false;
        this.k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.d = handler;
        this.c = new ii3(handler);
        this.a = new dc5();
        try {
            h(ul2Var);
        } catch (RuntimeException e) {
            a();
            throw e;
        }
    }

    @Override // defpackage.n57
    public final void a() {
        if (this.e.getAndSet(true)) {
            return;
        }
        e(new b0(13, this), new w8(5));
    }

    @Override // defpackage.n57
    public final void b(m57 m57Var) {
        if (this.e.get()) {
            m57Var.close();
            return;
        }
        kd kdVar = new kd(13, this, m57Var);
        Objects.requireNonNull(m57Var);
        e(kdVar, new b0(12, m57Var));
    }

    @Override // defpackage.n57
    public final void c(t57 t57Var) {
        if (this.e.get()) {
            t57Var.c();
        } else {
            e(new kd(14, this, t57Var), new oa2(t57Var, 0));
        }
    }

    public final void d() {
        if (this.j && this.i == 0) {
            LinkedHashMap linkedHashMap = this.h;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((m57) it.next()).close();
            }
            ArrayList arrayList = this.k;
            if (arrayList.size() > 0) {
                ((hw) arrayList.get(0)).getClass();
                new Exception("Failed to snapshot: DefaultSurfaceProcessor is released.");
                throw null;
            }
            linkedHashMap.clear();
            dc5 dc5Var = this.a;
            if (((AtomicBoolean) dc5Var.W).getAndSet(false)) {
                ia3.c((Thread) dc5Var.Y);
                dc5Var.r();
            }
            this.b.quit();
        }
    }

    public final void e(Runnable runnable, Runnable runnable2) {
        try {
            this.c.execute(new k(6, this, runnable2, runnable));
        } catch (RejectedExecutionException e) {
            cba.h("DefaultSurfaceProcessor", "Unable to executor runnable", e);
            runnable2.run();
        }
    }

    public final void f(Exception exc) {
        ArrayList arrayList = this.k;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            ((hw) arrayList.get(0)).getClass();
            throw null;
        }
    }

    public final Bitmap g(Size size, float[] fArr, int i) {
        float[] fArr2 = (float[]) fArr.clone();
        r58.i(fArr2, i);
        r58.j(fArr2);
        Size sizeG = uh7.g(i, size);
        dc5 dc5Var = this.a;
        dc5Var.getClass();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(sizeG.getHeight() * sizeG.getWidth() * 4);
        bj9.b("ByteBuffer capacity is not equal to width * height * 4.", byteBufferAllocateDirect.capacity() == (sizeG.getHeight() * sizeG.getWidth()) * 4);
        bj9.b("ByteBuffer is not direct.", byteBufferAllocateDirect.isDirect());
        int[] iArr = ia3.a;
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        ia3.b("glGenTextures");
        int i2 = iArr2[0];
        GLES20.glActiveTexture(33985);
        ia3.b("glActiveTexture");
        GLES20.glBindTexture(3553, i2);
        ia3.b("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, sizeG.getWidth(), sizeG.getHeight(), 0, 6407, 5121, null);
        ia3.b("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int[] iArr3 = new int[1];
        GLES20.glGenFramebuffers(1, iArr3, 0);
        ia3.b("glGenFramebuffers");
        int i3 = iArr3[0];
        GLES20.glBindFramebuffer(36160, i3);
        ia3.b("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
        ia3.b("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        ia3.b("glActiveTexture");
        GLES20.glBindTexture(36197, dc5Var.U);
        ia3.b("glBindTexture");
        dc5Var.d0 = null;
        GLES20.glViewport(0, 0, sizeG.getWidth(), sizeG.getHeight());
        GLES20.glScissor(0, 0, sizeG.getWidth(), sizeG.getHeight());
        ga3 ga3Var = (ga3) dc5Var.f0;
        ga3Var.getClass();
        if (ga3Var instanceof ha3) {
            GLES20.glUniformMatrix4fv(((ha3) ga3Var).f, 1, false, fArr2, 0);
            ia3.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        ia3.b("glDrawArrays");
        GLES20.glReadPixels(0, 0, sizeG.getWidth(), sizeG.getHeight(), 6408, 5121, byteBufferAllocateDirect);
        ia3.b("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, new int[]{i2}, 0);
        ia3.b("glDeleteTextures");
        GLES20.glDeleteFramebuffers(1, new int[]{i3}, 0);
        ia3.b("glDeleteFramebuffers");
        int i4 = dc5Var.U;
        GLES20.glActiveTexture(33984);
        ia3.b("glActiveTexture");
        GLES20.glBindTexture(36197, i4);
        ia3.b("glBindTexture");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sizeG.getWidth(), sizeG.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.c(bitmapCreateBitmap, byteBufferAllocateDirect, sizeG.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public final void h(ul2 ul2Var) {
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

    public final void i(ij7 ij7Var) {
        ArrayList arrayList = this.k;
        if (arrayList.isEmpty()) {
            return;
        }
        if (ij7Var == null) {
            f(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = arrayList.iterator();
                if (!it.hasNext()) {
                    byteArrayOutputStream.close();
                    return;
                }
                ((hw) it.next()).getClass();
                Bitmap bitmapG = g((Size) ij7Var.V, (float[]) ij7Var.W, 0);
                byteArrayOutputStream.reset();
                bitmapG.compress(Bitmap.CompressFormat.JPEG, 0, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Surface surface = (Surface) ij7Var.U;
                Objects.requireNonNull(byteArray);
                ImageProcessingUtil.h(byteArray, surface);
                throw null;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            f(e);
        }
        f(e);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        float[] fArr = this.f;
        surfaceTexture.getTransformMatrix(fArr);
        ij7 ij7Var = null;
        for (Map.Entry entry : this.h.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            m57 m57Var = (m57) entry.getKey();
            float[] fArr2 = m57Var.Y;
            float[] fArr3 = this.g;
            Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
            int i = m57Var.W;
            if (i == 34) {
                try {
                    this.a.t(surfaceTexture.getTimestamp(), fArr3, surface);
                } catch (RuntimeException e) {
                    cba.d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e);
                }
            } else {
                bj9.f("Unsupported format: " + i, i == 256);
                bj9.f("Only one JPEG output is supported.", ij7Var == null);
                ij7Var = new ij7(surface, m57Var.X, (float[]) fArr3.clone());
            }
        }
        try {
            i(ij7Var);
        } catch (RuntimeException e2) {
            f(e2);
        }
    }
}
