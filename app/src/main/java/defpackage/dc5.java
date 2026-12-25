package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class dc5 implements gs7 {
    public int U;
    public int[] V;
    public final Object W;
    public final Object X;
    public Object Y;
    public Object Z;
    public Object a0;
    public Object b0;
    public Object c0;
    public Object d0;
    public Object e0;
    public Object f0;
    public Object g0;

    public dc5() {
        this.W = new AtomicBoolean(false);
        this.X = new HashMap();
        this.Z = EGL14.EGL_NO_DISPLAY;
        this.a0 = EGL14.EGL_NO_CONTEXT;
        this.V = ia3.a;
        this.c0 = EGL14.EGL_NO_SURFACE;
        this.e0 = Collections.EMPTY_MAP;
        this.f0 = null;
        this.g0 = fa3.U;
        this.U = -1;
    }

    public void c(ul2 ul2Var, gh5 gh5Var) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.Z = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            ev2.r("Unable to get EGL14 display");
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize((EGLDisplay) this.Z, iArr, 0, iArr, 1)) {
            this.Z = EGL14.EGL_NO_DISPLAY;
            ev2.r("Unable to initialize EGL14");
            return;
        }
        if (gh5Var != null) {
            gh5Var.W = iArr[0] + "." + iArr[1];
        }
        int i = ul2Var.a() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig((EGLDisplay) this.Z, new int[]{12324, i, 12323, i, 12322, i, 12321, ul2Var.a() ? 2 : 8, 12325, 0, 12326, 0, 12352, ul2Var.a() ? 64 : 4, 12610, ul2Var.a() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            ev2.r("Unable to find a suitable EGLConfig");
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext((EGLDisplay) this.Z, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, ul2Var.a() ? 3 : 2, 12344}, 0);
        ia3.a("eglCreateContext");
        this.b0 = eGLConfig;
        this.a0 = eGLContextEglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext((EGLDisplay) this.Z, eGLContextEglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    public ax d(Surface surface) {
        try {
            EGLDisplay eGLDisplay = (EGLDisplay) this.Z;
            EGLConfig eGLConfig = (EGLConfig) this.b0;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceI = ia3.i(eGLDisplay, eGLConfig, surface, this.V);
            EGLDisplay eGLDisplay2 = (EGLDisplay) this.Z;
            int[] iArr = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12375, iArr, 0);
            int i = iArr[0];
            int[] iArr2 = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12374, iArr2, 0);
            Size size = new Size(i, iArr2[0]);
            return new ax(eGLSurfaceI, size.getWidth(), size.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e) {
            cba.h("OpenGlRenderer", "Failed to create EGL surface: " + e.getMessage(), e);
            return null;
        }
    }

    public void e() {
        EGLDisplay eGLDisplay = (EGLDisplay) this.Z;
        EGLConfig eGLConfig = (EGLConfig) this.b0;
        Objects.requireNonNull(eGLConfig);
        int[] iArr = ia3.a;
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        ia3.a("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            this.c0 = eGLSurfaceEglCreatePbufferSurface;
        } else {
            ev2.r("surface was null");
        }
    }

    public int f(int i) {
        int i2;
        kx4 kx4Var = (kx4) this.W;
        int i3 = kx4Var.b;
        int i4 = 0;
        if (i3 <= 0) {
            ev2.j("");
            return 0;
        }
        int i5 = i3 - 1;
        while (true) {
            if (i4 <= i5) {
                i2 = (i4 + i5) >>> 1;
                int i6 = kx4Var.a[i2];
                if (i6 >= i) {
                    if (i6 <= i) {
                        break;
                    }
                    i5 = i2 - 1;
                } else {
                    i4 = i2 + 1;
                }
            } else {
                i2 = -(i4 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    public float g(int i, int i2, boolean z) {
        km2 km2Var;
        float f;
        kx4 kx4Var = (kx4) this.W;
        if (i >= kx4Var.b - 1) {
            f = i2;
        } else {
            int iC = kx4Var.c(i);
            int iC2 = kx4Var.c(i + 1);
            if (i2 != iC) {
                int i3 = iC2 - iC;
                is7 is7Var = (is7) ((lx4) this.X).b(iC);
                if (is7Var == null || (km2Var = is7Var.b) == null) {
                    km2Var = (km2) this.Y;
                }
                float f2 = i3;
                float fA = km2Var.a((i2 - iC) / f2);
                return z ? fA : ((f2 * fA) + iC) / 1000.0f;
            }
            f = iC;
        }
        return f / 1000.0f;
    }

    public dh5 h(ul2 ul2Var) {
        ia3.d((AtomicBoolean) this.W, false);
        try {
            c(ul2Var, null);
            e();
            m((EGLSurface) this.c0);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString((EGLDisplay) this.Z, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new dh5(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e) {
            cba.h("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e.getMessage(), e);
            return new dh5("", "");
        } finally {
            r();
        }
    }

    public qw i(ul2 ul2Var) {
        Map map = Collections.EMPTY_MAP;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.W;
        ia3.d(atomicBoolean, false);
        gh5 gh5Var = new gh5(1, false);
        gh5Var.V = "0.0";
        gh5Var.W = "0.0";
        gh5Var.X = "";
        gh5Var.Y = "";
        try {
            if (ul2Var.a()) {
                dh5 dh5VarH = h(ul2Var);
                String str = (String) dh5VarH.a;
                String str2 = (String) dh5VarH.b;
                if (!str.contains("GL_EXT_YUV_target")) {
                    cba.g("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    ul2Var = ul2.d;
                }
                this.V = ia3.f(str2, ul2Var);
                gh5Var.X = str;
                gh5Var.Y = str2;
            }
            c(ul2Var, gh5Var);
            e();
            m((EGLSurface) this.c0);
            gh5Var.V = ia3.j();
            this.e0 = ia3.g(ul2Var);
            int iH = ia3.h();
            this.U = iH;
            u(iH);
            this.Y = Thread.currentThread();
            atomicBoolean.set(true);
            if ("".isEmpty()) {
                return new qw((String) gh5Var.V, (String) gh5Var.W, (String) gh5Var.X, (String) gh5Var.Y);
            }
            ev2.r("Missing required properties:".concat(""));
            return null;
        } catch (IllegalArgumentException | IllegalStateException e) {
            r();
            throw e;
        }
    }

    public void j(hm hmVar, hm hmVar2, hm hmVar3) {
        float[] fArr;
        lx4 lx4Var = (lx4) this.X;
        kx4 kx4Var = (kx4) this.W;
        boolean z = ((i86) this.g0) != fs7.c;
        if (((hm) this.a0) == null) {
            this.a0 = hmVar.c();
            this.b0 = hmVar3.c();
            int i = kx4Var.b;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = kx4Var.c(i2) / 1000.0f;
            }
            this.Z = fArr2;
            int i3 = kx4Var.b;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = 0;
            }
            this.V = iArr;
        }
        if (z) {
            if (((i86) this.g0) != fs7.c && oz3.d((hm) this.c0, hmVar) && oz3.d((hm) this.d0, hmVar2)) {
                return;
            }
            this.c0 = hmVar;
            this.d0 = hmVar2;
            int iB = hmVar.b() + (hmVar.b() % 2);
            this.e0 = new float[iB];
            this.f0 = new float[iB];
            int i5 = kx4Var.b;
            float[][] fArr3 = new float[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int iC = kx4Var.c(i6);
                is7 is7Var = (is7) lx4Var.b(iC);
                if (iC == 0 && is7Var == null) {
                    fArr = new float[iB];
                    for (int i7 = 0; i7 < iB; i7++) {
                        fArr[i7] = hmVar.a(i7);
                    }
                } else if (iC == this.U && is7Var == null) {
                    fArr = new float[iB];
                    for (int i8 = 0; i8 < iB; i8++) {
                        fArr[i8] = hmVar2.a(i8);
                    }
                } else {
                    is7Var.getClass();
                    hm hmVar4 = is7Var.a;
                    float[] fArr4 = new float[iB];
                    for (int i9 = 0; i9 < iB; i9++) {
                        fArr4[i9] = hmVar4.a(i9);
                    }
                    fArr = fArr4;
                }
                fArr3[i6] = fArr;
            }
            this.g0 = new i86(this.V, (float[]) this.Z, fArr3);
        }
    }

    @Override // defpackage.gs7
    public int k() {
        return 0;
    }

    @Override // defpackage.es7
    public hm l(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        long j2 = j / 1000000;
        int[] iArr = fs7.a;
        long j3 = this.U;
        if (j2 < 0) {
            j2 = 0;
        }
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 < 0) {
            return hmVar3;
        }
        j(hmVar, hmVar2, hmVar3);
        hm hmVar4 = (hm) this.b0;
        hmVar4.getClass();
        int i = 0;
        if (((i86) this.g0) != fs7.c) {
            int i2 = (int) j4;
            float fG = g(f(i2), i2, false);
            float[] fArr = (float[]) this.f0;
            fs[][] fsVarArr = (fs[][]) ((i86) this.g0).V;
            float f = fsVarArr[0][0].a;
            float f2 = fsVarArr[fsVarArr.length - 1][0].b;
            if (fG < f) {
                fG = f;
            }
            if (fG <= f2) {
                f2 = fG;
            }
            int length = fArr.length;
            boolean z = false;
            for (fs[] fsVarArr2 : fsVarArr) {
                int i3 = 0;
                int i4 = 0;
                while (i3 < length - 1) {
                    fs fsVar = fsVarArr2[i4];
                    if (f2 <= fsVar.b) {
                        if (fsVar.p) {
                            fArr[i3] = fsVar.q;
                            fArr[i3 + 1] = fsVar.r;
                        } else {
                            fsVar.c(f2);
                            fArr[i3] = fsVar.a();
                            fArr[i3 + 1] = fsVar.b();
                        }
                        z = true;
                    }
                    i3 += 2;
                    i4++;
                }
                if (z) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i < length2) {
                hmVar4.e(i, fArr[i]);
                i++;
            }
        } else {
            hm hmVarP = p((j4 - 1) * 1000000, hmVar, hmVar2, hmVar3);
            hm hmVarP2 = p(j4 * 1000000, hmVar, hmVar2, hmVar3);
            int iB = hmVarP.b();
            while (i < iB) {
                hmVar4.e(i, (hmVarP.a(i) - hmVarP2.a(i)) * 1000.0f);
                i++;
            }
        }
        return hmVar4;
    }

    public void m(EGLSurface eGLSurface) {
        ((EGLDisplay) this.Z).getClass();
        ((EGLContext) this.a0).getClass();
        if (EGL14.eglMakeCurrent((EGLDisplay) this.Z, eGLSurface, eGLSurface, (EGLContext) this.a0)) {
            return;
        }
        ev2.r("eglMakeCurrent failed");
    }

    public void n(Surface surface) {
        ia3.d((AtomicBoolean) this.W, true);
        ia3.c((Thread) this.Y);
        HashMap map = (HashMap) this.X;
        if (map.containsKey(surface)) {
            return;
        }
        map.put(surface, ia3.j);
    }

    @Override // defpackage.gs7
    public int o() {
        return this.U;
    }

    @Override // defpackage.es7
    public hm p(long j, hm hmVar, hm hmVar2, hm hmVar3) {
        hm hmVar4;
        hm hmVar5;
        hm hmVar6 = hmVar;
        hm hmVar7 = hmVar2;
        kx4 kx4Var = (kx4) this.W;
        long j2 = j / 1000000;
        int[] iArr = fs7.a;
        int i = this.U;
        long j3 = i;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        int i2 = (int) j3;
        lx4 lx4Var = (lx4) this.X;
        is7 is7Var = (is7) lx4Var.b(i2);
        if (is7Var != null) {
            return is7Var.a;
        }
        if (i2 >= i) {
            return hmVar7;
        }
        if (i2 <= 0) {
            return hmVar6;
        }
        j(hmVar6, hmVar7, hmVar3);
        hm hmVar8 = (hm) this.a0;
        hmVar8.getClass();
        int i3 = 0;
        if (((i86) this.g0) != fs7.c) {
            float fG = g(f(i2), i2, false);
            float[] fArr = (float[]) this.e0;
            fs[][] fsVarArr = (fs[][]) ((i86) this.g0).V;
            int length = fsVarArr.length - 1;
            float f = fsVarArr[0][0].a;
            float f2 = fsVarArr[length][0].b;
            int length2 = fArr.length;
            if (fG < f || fG > f2) {
                if (fG > f2) {
                    f = f2;
                } else {
                    length = 0;
                }
                float f3 = fG - f;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length2 - 1) {
                    fs fsVar = fsVarArr[length][i5];
                    boolean z = fsVar.p;
                    float f4 = fsVar.r;
                    float f5 = fsVar.q;
                    if (z) {
                        float f6 = fsVar.a;
                        float f7 = fsVar.k;
                        float f8 = fsVar.c;
                        fArr[i4] = (f5 * f3) + uq1.b(fsVar.e, f8, (f - f6) * f7, f8);
                        float f9 = (f - f6) * f7;
                        float f10 = fsVar.d;
                        fArr[i4 + 1] = (f4 * f3) + uq1.b(fsVar.f, f10, f9, f10);
                    } else {
                        fsVar.c(f);
                        fArr[i4] = (fsVar.a() * f3) + (fsVar.n * fsVar.h) + f5;
                        fArr[i4 + 1] = (fsVar.b() * f3) + (fsVar.o * fsVar.i) + f4;
                    }
                    i4 += 2;
                    i5++;
                    fsVarArr = fsVarArr;
                }
            } else {
                int length3 = fsVarArr.length;
                int i6 = 0;
                boolean z2 = false;
                while (i6 < length3) {
                    int i7 = i3;
                    int i8 = i7;
                    while (i7 < length2 - 1) {
                        fs fsVar2 = fsVarArr[i6][i8];
                        if (fG <= fsVar2.b) {
                            if (fsVar2.p) {
                                float f11 = fsVar2.a;
                                float f12 = fsVar2.k;
                                float f13 = fsVar2.c;
                                fArr[i7] = uq1.b(fsVar2.e, f13, (fG - f11) * f12, f13);
                                float f14 = fsVar2.d;
                                fArr[i7 + 1] = uq1.b(fsVar2.f, f14, (fG - f11) * f12, f14);
                            } else {
                                fsVar2.c(fG);
                                fArr[i7] = (fsVar2.n * fsVar2.h) + fsVar2.q;
                                fArr[i7 + 1] = (fsVar2.o * fsVar2.i) + fsVar2.r;
                            }
                            z2 = true;
                        }
                        i7 += 2;
                        i8++;
                    }
                    if (z2) {
                        break;
                    }
                    i6++;
                    i3 = 0;
                }
            }
            int length4 = fArr.length;
            for (int i9 = 0; i9 < length4; i9++) {
                hmVar8.e(i9, fArr[i9]);
            }
        } else {
            int iF = f(i2);
            float fG2 = g(iF, i2, true);
            is7 is7Var2 = (is7) lx4Var.b(kx4Var.c(iF));
            if (is7Var2 != null && (hmVar5 = is7Var2.a) != null) {
                hmVar6 = hmVar5;
            }
            is7 is7Var3 = (is7) lx4Var.b(kx4Var.c(iF + 1));
            if (is7Var3 != null && (hmVar4 = is7Var3.a) != null) {
                hmVar7 = hmVar4;
            }
            int iB = hmVar8.b();
            for (int i10 = 0; i10 < iB; i10++) {
                hmVar8.e(i10, (hmVar7.a(i10) * fG2) + ((1.0f - fG2) * hmVar6.a(i10)));
            }
        }
        return hmVar8;
    }

    public void r() {
        HashMap map = (HashMap) this.X;
        Iterator it = ((Map) this.e0).values().iterator();
        while (it.hasNext()) {
            GLES20.glDeleteProgram(((ga3) it.next()).a);
        }
        this.e0 = Collections.EMPTY_MAP;
        this.f0 = null;
        if (!Objects.equals((EGLDisplay) this.Z, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = (EGLDisplay) this.Z;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (ax axVar : map.values()) {
                if (!Objects.equals(axVar.a, EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface((EGLDisplay) this.Z, axVar.a)) {
                    try {
                        ia3.a("eglDestroySurface");
                    } catch (IllegalStateException e) {
                        cba.d("GLUtils", e.toString(), e);
                    }
                }
            }
            map.clear();
            if (!Objects.equals((EGLSurface) this.c0, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface((EGLDisplay) this.Z, (EGLSurface) this.c0);
                this.c0 = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals((EGLContext) this.a0, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext((EGLDisplay) this.Z, (EGLContext) this.a0);
                this.a0 = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate((EGLDisplay) this.Z);
            this.Z = EGL14.EGL_NO_DISPLAY;
        }
        this.b0 = null;
        this.U = -1;
        this.g0 = fa3.U;
        this.d0 = null;
        this.Y = null;
    }

    public void s(Surface surface, boolean z) {
        if (((Surface) this.d0) == surface) {
            this.d0 = null;
            m((EGLSurface) this.c0);
        }
        HashMap map = (HashMap) this.X;
        ax axVar = z ? (ax) map.remove(surface) : (ax) map.put(surface, ia3.j);
        if (axVar == null || axVar == ia3.j) {
            return;
        }
        try {
            EGL14.eglDestroySurface((EGLDisplay) this.Z, axVar.a);
        } catch (RuntimeException e) {
            cba.h("OpenGlRenderer", "Failed to destroy EGL surface: " + e.getMessage(), e);
        }
    }

    public void t(long j, float[] fArr, Surface surface) {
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
        int i = axVarD.c;
        int i2 = axVarD.b;
        EGLSurface eGLSurface = axVarD.a;
        if (surface != ((Surface) this.d0)) {
            m(eGLSurface);
            this.d0 = surface;
            GLES20.glViewport(0, 0, i2, i);
            GLES20.glScissor(0, 0, i2, i);
        }
        ga3 ga3Var = (ga3) this.f0;
        ga3Var.getClass();
        if (ga3Var instanceof ha3) {
            GLES20.glUniformMatrix4fv(((ha3) ga3Var).f, 1, false, fArr, 0);
            ia3.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        ia3.b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID((EGLDisplay) this.Z, eGLSurface, j);
        if (EGL14.eglSwapBuffers((EGLDisplay) this.Z, eGLSurface)) {
            return;
        }
        cba.g("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        s(surface, false);
    }

    public void u(int i) {
        ga3 ga3Var = (ga3) ((Map) this.e0).get((fa3) this.g0);
        if (ga3Var == null) {
            e83.x((fa3) this.g0, "Unable to configure program for input format: ");
            return;
        }
        if (((ga3) this.f0) != ga3Var) {
            this.f0 = ga3Var;
            ga3Var.b();
            Log.d("OpenGlRenderer", "Using program for input format " + ((fa3) this.g0) + ": " + ((ga3) this.f0));
        }
        GLES20.glActiveTexture(33984);
        ia3.b("glActiveTexture");
        GLES20.glBindTexture(36197, i);
        ia3.b("glBindTexture");
    }

    public dc5(kx4 kx4Var, lx4 lx4Var, int i, km2 km2Var) {
        this.W = kx4Var;
        this.X = lx4Var;
        this.U = i;
        this.Y = km2Var;
        this.V = fs7.a;
        float[] fArr = fs7.b;
        this.Z = fArr;
        this.e0 = fArr;
        this.f0 = fArr;
        this.g0 = fs7.c;
    }
}
