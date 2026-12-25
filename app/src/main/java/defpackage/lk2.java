package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lk2 extends dc5 {
    public int h0 = -1;
    public int i0 = -1;
    public final fw3 j0;
    public final fw3 k0;

    public lk2(fw3 fw3Var, fw3 fw3Var2) {
        this.j0 = fw3Var;
        this.k0 = fw3Var2;
    }

    @Override // defpackage.dc5
    public final qw i(ul2 ul2Var) {
        Map map = Collections.EMPTY_MAP;
        qw qwVarI = super.i(ul2Var);
        this.h0 = ia3.h();
        this.i0 = ia3.h();
        return qwVarI;
    }

    public final void v(long j, Surface surface, m57 m57Var, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        ia3.d((AtomicBoolean) this.W, true);
        ia3.c((Thread) this.Y);
        HashMap map = (HashMap) this.X;
        bj9.f("The surface is not registered.", map.containsKey(surface));
        ax axVarD = (ax) map.get(surface);
        Objects.requireNonNull(axVarD);
        if (axVarD == ia3.j) {
            axVarD = d(surface);
            if (axVarD == null) {
                return;
            } else {
                map.put(surface, axVarD);
            }
        }
        ax axVar = axVarD;
        EGLSurface eGLSurface = axVar.a;
        if (surface != ((Surface) this.d0)) {
            m(eGLSurface);
            this.d0 = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        w(axVar, m57Var, surfaceTexture, this.j0, this.h0, true);
        w(axVar, m57Var, surfaceTexture2, this.k0, this.i0, false);
        EGLExt.eglPresentationTimeANDROID((EGLDisplay) this.Z, eGLSurface, j);
        if (EGL14.eglSwapBuffers((EGLDisplay) this.Z, eGLSurface)) {
            return;
        }
        cba.g("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        s(surface, false);
    }

    public final void w(ax axVar, m57 m57Var, SurfaceTexture surfaceTexture, fw3 fw3Var, int i, boolean z) {
        u(i);
        int i2 = axVar.b;
        int i3 = axVar.c;
        GLES20.glViewport(0, 0, i2, i3);
        GLES20.glScissor(0, 0, i2, i3);
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        Matrix.multiplyMM(fArr2, 0, fArr, 0, z ? m57Var.Y : m57Var.Z, 0);
        ga3 ga3Var = (ga3) this.f0;
        ga3Var.getClass();
        if (ga3Var instanceof ha3) {
            GLES20.glUniformMatrix4fv(((ha3) ga3Var).f, 1, false, fArr2, 0);
            ia3.b("glUniformMatrix4fv");
        }
        dh5 dh5Var = (dh5) fw3Var.W;
        Object obj = dh5Var.a;
        Object obj2 = dh5Var.b;
        Size size = new Size((int) (((Float) dh5Var.a).floatValue() * i2), (int) (((Float) obj2).floatValue() * i3));
        Size size2 = new Size(i2, i3);
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        float[] fArr4 = new float[16];
        Matrix.setIdentityM(fArr4, 0);
        float[] fArr5 = new float[16];
        Matrix.setIdentityM(fArr5, 0);
        Matrix.scaleM(fArr3, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        dh5 dh5Var2 = (dh5) fw3Var.V;
        if (((Float) obj).floatValue() != 0.0f || ((Float) obj2).floatValue() != 0.0f) {
            Matrix.translateM(fArr4, 0, ((Float) dh5Var2.a).floatValue() / ((Float) obj).floatValue(), ((Float) dh5Var2.b).floatValue() / ((Float) obj2).floatValue(), 0.0f);
        }
        Matrix.multiplyMM(fArr5, 0, fArr3, 0, fArr4, 0);
        GLES20.glUniformMatrix4fv(ga3Var.b, 1, false, fArr5, 0);
        ia3.b("glUniformMatrix4fv");
        GLES20.glUniform1f(ga3Var.c, 1.0f);
        ia3.b("glUniform1f");
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        ia3.b("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
