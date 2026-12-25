package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tr3 implements ws3 {
    public nr3 U;
    public volatile int V;
    public volatile int W;
    public volatile boolean Y;
    public volatile boolean Z;
    public Executor a0;
    public a16 b0;
    public ImageWriter c0;
    public ByteBuffer h0;
    public ByteBuffer i0;
    public ByteBuffer j0;
    public ByteBuffer k0;
    public ByteBuffer l0;
    public ByteBuffer m0;
    public volatile int X = 1;
    public Rect d0 = new Rect();
    public Rect e0 = new Rect();
    public Matrix f0 = new Matrix();
    public Matrix g0 = new Matrix();
    public final Object n0 = new Object();
    public boolean o0 = true;

    public abstract us3 a(xs3 xs3Var);

    public final le4 b(final us3 us3Var) throws Throwable {
        Object obj;
        Executor executor;
        final nr3 nr3Var;
        boolean z;
        a16 a16Var;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        ByteBuffer byteBuffer5;
        ByteBuffer byteBuffer6;
        xr3 xr3VarG;
        xr3 xr3Var;
        int i = this.Y ? this.V : 0;
        Object obj2 = this.n0;
        synchronized (obj2) {
            try {
                try {
                    executor = this.a0;
                    nr3Var = this.U;
                    z = this.Y && i != this.W;
                    if (z) {
                        h(us3Var, i);
                    }
                    if (this.Y || this.X == 3) {
                        e(us3Var);
                    }
                    try {
                        a16Var = this.b0;
                        try {
                            imageWriter = this.c0;
                            byteBuffer = this.h0;
                            byteBuffer2 = this.i0;
                            byteBuffer3 = this.j0;
                            byteBuffer4 = this.k0;
                            byteBuffer5 = this.l0;
                            byteBuffer6 = this.m0;
                        } catch (Throwable th) {
                            th = th;
                            obj = obj2;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj = obj2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                obj = obj2;
            }
        }
        if (nr3Var == null || executor == null || !this.o0) {
            return new st3(1, new ii1("No analyzer or executor currently set."));
        }
        int i2 = this.X;
        if (a16Var != null) {
            if (i2 == 2) {
                xr3VarG = ImageProcessingUtil.b(us3Var, a16Var, byteBuffer, i, this.Z);
            } else {
                if (this.X == 1) {
                    if (this.Z) {
                        ImageProcessingUtil.a(us3Var);
                    }
                    if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                        xr3VarG = ImageProcessingUtil.f(us3Var, a16Var, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i);
                    }
                }
                xr3Var = null;
            }
            xr3Var = xr3VarG;
        } else {
            if (i2 == 3) {
                if (this.Z) {
                    ImageProcessingUtil.a(us3Var);
                }
                if (byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null && byteBuffer5 != null && byteBuffer6 != null) {
                    xr3VarG = ImageProcessingUtil.g(us3Var, byteBuffer2, byteBuffer3, byteBuffer4, byteBuffer5, byteBuffer6, i);
                    xr3Var = xr3VarG;
                }
            }
            xr3Var = null;
        }
        boolean z2 = xr3Var == null;
        final us3 us3Var2 = z2 ? us3Var : xr3Var;
        final Rect rect = new Rect();
        final Matrix matrix = new Matrix();
        synchronized (this.n0) {
            if (z && !z2) {
                try {
                    g(us3Var.c(), us3Var.b(), us3Var2.c(), us3Var2.b());
                } catch (Throwable th5) {
                    throw th5;
                }
            }
            this.W = i;
            rect.set(this.e0);
            matrix.set(this.g0);
        }
        final ie0 ie0Var = new ie0();
        ie0Var.c = new j56();
        le0 le0Var = new le0(ie0Var);
        ie0Var.b = le0Var;
        ie0Var.a = uq1.class;
        try {
            executor.execute(new Runnable() { // from class: sr3
                @Override // java.lang.Runnable
                public final void run() {
                    tr3 tr3Var = this.U;
                    us3 us3Var3 = us3Var;
                    Matrix matrix2 = matrix;
                    us3 us3Var4 = us3Var2;
                    Rect rect2 = rect;
                    nr3 nr3Var2 = nr3Var;
                    ie0 ie0Var2 = ie0Var;
                    if (!tr3Var.o0) {
                        ie0Var2.c(new ii1("ImageAnalysis is detached"));
                        return;
                    }
                    xm6 xm6Var = new xm6(us3Var4, null, new sw(us3Var3.w().a(), us3Var3.w().c(), tr3Var.Y ? 0 : tr3Var.V, matrix2, us3Var3.w().b()));
                    if (!rect2.isEmpty()) {
                        Rect rect3 = new Rect(rect2);
                        if (!rect3.intersect(0, 0, xm6Var.Z, xm6Var.a0)) {
                            rect3.setEmpty();
                        }
                        synchronized (xm6Var.X) {
                        }
                    }
                    nr3Var2.g(xm6Var);
                    ie0Var2.a(null);
                }
            });
            ie0Var.a = "analyzeImage";
            return le0Var;
        } catch (Exception e) {
            le0Var.c(e);
            return le0Var;
        }
    }

    public abstract void c();

    @Override // defpackage.ws3
    public final void d(xs3 xs3Var) {
        try {
            us3 us3VarA = a(xs3Var);
            if (us3VarA != null) {
                f(us3VarA);
            }
        } catch (IllegalStateException e) {
            cba.d("ImageAnalysisAnalyzer", "Failed to acquire image.", e);
        }
    }

    public final void e(us3 us3Var) {
        if (this.X != 1 && this.X != 3) {
            if (this.X == 2 && this.h0 == null) {
                this.h0 = ByteBuffer.allocateDirect(us3Var.b() * us3Var.c() * 4);
                return;
            }
            return;
        }
        if (this.i0 == null) {
            this.i0 = ByteBuffer.allocateDirect(us3Var.b() * us3Var.c());
        }
        this.i0.position(0);
        if (this.j0 == null) {
            this.j0 = ByteBuffer.allocateDirect((us3Var.b() * us3Var.c()) / 4);
        }
        this.j0.position(0);
        if (this.k0 == null) {
            this.k0 = ByteBuffer.allocateDirect((us3Var.b() * us3Var.c()) / 4);
        }
        this.k0.position(0);
        if (this.X == 3) {
            if (this.l0 == null) {
                this.l0 = ByteBuffer.allocateDirect(us3Var.b() * us3Var.c());
            }
            this.l0.position(0);
            if (this.m0 == null) {
                this.m0 = ByteBuffer.allocateDirect((us3Var.b() * us3Var.c()) / 2);
            }
            this.m0.position(0);
        }
    }

    public abstract void f(us3 us3Var);

    public final void g(int i, int i2, int i3, int i4) {
        int i5 = this.V;
        Matrix matrix = new Matrix();
        if (i5 > 0) {
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            RectF rectF2 = uh7.a;
            Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            matrix.postRotate(i5);
            RectF rectF3 = new RectF(0.0f, 0.0f, i3, i4);
            Matrix matrix2 = new Matrix();
            matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
            matrix.postConcat(matrix2);
        }
        RectF rectF4 = new RectF(this.d0);
        matrix.mapRect(rectF4);
        Rect rect = new Rect();
        rectF4.round(rect);
        this.e0 = rect;
        this.g0.setConcat(this.f0, matrix);
    }

    public final void h(us3 us3Var, int i) {
        a16 a16Var = this.b0;
        if (a16Var == null) {
            return;
        }
        a16Var.e();
        int iC = us3Var.c();
        int iB = us3Var.b();
        int iG = this.b0.g();
        int iM = this.b0.m();
        boolean z = i == 90 || i == 270;
        int i2 = z ? iB : iC;
        if (!z) {
            iC = iB;
        }
        this.b0 = new a16(g5a.a(i2, iC, iG, iM));
        if (this.X == 1) {
            ImageWriter imageWriter = this.c0;
            if (imageWriter != null) {
                imageWriter.close();
            }
            this.c0 = ImageWriter.newInstance(this.b0.getSurface(), this.b0.m());
        }
    }

    public final void i(Matrix matrix) {
        synchronized (this.n0) {
            this.f0 = matrix;
            this.g0 = new Matrix(this.f0);
        }
    }

    public final void j(Rect rect) {
        synchronized (this.n0) {
            this.d0 = rect;
            this.e0 = new Rect(this.d0);
        }
    }
}
