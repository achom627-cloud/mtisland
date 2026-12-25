package defpackage;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ti4 extends Drawable implements Drawable.Callback, Animatable {
    public static final List F0 = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
    public static final ThreadPoolExecutor G0 = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new dj4());
    public hu A0;
    public final Semaphore B0;
    public final b0 C0;
    public float D0;
    public int E0;
    public ji4 U;
    public final ej4 V;
    public final boolean W;
    public final ArrayList X;
    public ic1 Y;
    public kf1 Z;
    public Map a0;
    public final o83 b0;
    public boolean c0;
    public boolean d0;
    public jl1 e0;
    public int f0;
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public k36 k0;
    public boolean l0;
    public final Matrix m0;
    public Bitmap n0;
    public Canvas o0;
    public Rect p0;
    public RectF q0;
    public n54 r0;
    public Rect s0;
    public Rect t0;
    public RectF u0;
    public RectF v0;
    public Matrix w0;
    public final float[] x0;
    public Matrix y0;
    public boolean z0;

    public ti4() {
        ej4 ej4Var = new ej4();
        this.V = ej4Var;
        this.W = true;
        this.E0 = 1;
        this.X = new ArrayList();
        this.b0 = new o83(9);
        this.c0 = false;
        this.d0 = true;
        this.f0 = 255;
        this.j0 = false;
        this.k0 = k36.U;
        this.l0 = false;
        this.m0 = new Matrix();
        this.x0 = new float[9];
        this.z0 = false;
        oi4 oi4Var = new oi4(this);
        this.B0 = new Semaphore(1);
        this.C0 = new b0(19, this);
        this.D0 = -3.4028235E38f;
        ej4Var.addUpdateListener(oi4Var);
    }

    public static void e(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public static boolean j(float f) {
        return (Float.isNaN(f) || Float.isInfinite(f)) ? false : true;
    }

    public final void a(final d44 d44Var, final Object obj, final p00 p00Var) {
        jl1 jl1Var = this.e0;
        if (jl1Var == null) {
            this.X.add(new si4() { // from class: qi4
                @Override // defpackage.si4
                public final void run() {
                    this.a.a(d44Var, obj, p00Var);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (d44Var == d44.c) {
            jl1Var.f(p00Var, obj);
        } else {
            e44 e44Var = d44Var.b;
            if (e44Var != null) {
                e44Var.f(p00Var, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                this.e0.h(d44Var, 0, arrayList, new d44(new String[0]));
                for (int i = 0; i < arrayList.size(); i++) {
                    ((d44) arrayList.get(i)).b.f(p00Var, obj);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == bj4.C) {
                p(this.V.a());
            }
        }
    }

    public final boolean b(Context context) {
        if (!this.W) {
            return false;
        }
        if (context == null) {
            return true;
        }
        Matrix matrix = pq7.a;
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
    }

    public final void c() {
        ji4 ji4Var = this.U;
        if (ji4Var == null) {
            return;
        }
        ds1 ds1Var = y54.a;
        Rect rect = ji4Var.k;
        List list = Collections.EMPTY_LIST;
        jl1 jl1Var = new jl1(this, new w54(list, ji4Var, "__container", -1L, 1, -1L, null, list, new sj(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, 1, null, false, null, null, 1), ji4Var.j, ji4Var);
        this.e0 = jl1Var;
        if (this.g0) {
            jl1Var.p(true);
        }
        this.e0.K = this.d0;
    }

    public final void d() {
        ji4 ji4Var = this.U;
        if (ji4Var == null) {
            return;
        }
        k36 k36Var = this.k0;
        int i = ji4Var.o;
        int iOrdinal = k36Var.ordinal();
        boolean z = false;
        if (iOrdinal != 1 && (iOrdinal == 2 || i > 4)) {
            z = true;
        }
        this.l0 = z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f;
        float fA;
        jl1 jl1Var = this.e0;
        if (jl1Var == null) {
            return;
        }
        hu huVar = this.A0;
        if (huVar == null) {
            huVar = hu.U;
        }
        boolean z = huVar == hu.V;
        b0 b0Var = this.C0;
        ThreadPoolExecutor threadPoolExecutor = G0;
        ej4 ej4Var = this.V;
        Semaphore semaphore = this.B0;
        if (z) {
            try {
                semaphore.acquire();
            } catch (InterruptedException unused) {
                if (z) {
                    if (f != fA) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            } finally {
                if (z) {
                    semaphore.release();
                    if (jl1Var.J != ej4Var.a()) {
                        threadPoolExecutor.execute(b0Var);
                    }
                }
            }
        }
        if (z && q()) {
            p(ej4Var.a());
        }
        if (this.l0) {
            l(canvas, jl1Var);
        } else {
            g(canvas);
        }
        this.z0 = false;
    }

    public final void f(Canvas canvas, Matrix matrix) {
        float f;
        float fA;
        jl1 jl1Var = this.e0;
        ji4 ji4Var = this.U;
        if (jl1Var == null || ji4Var == null) {
            return;
        }
        hu huVar = this.A0;
        if (huVar == null) {
            huVar = hu.U;
        }
        boolean z = huVar == hu.V;
        b0 b0Var = this.C0;
        ThreadPoolExecutor threadPoolExecutor = G0;
        ej4 ej4Var = this.V;
        Semaphore semaphore = this.B0;
        if (z) {
            try {
                semaphore.acquire();
                if (q()) {
                    p(ej4Var.a());
                }
            } catch (InterruptedException unused) {
                if (z) {
                    if (f != fA) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            } finally {
                if (z) {
                    semaphore.release();
                    if (jl1Var.J != ej4Var.a()) {
                        threadPoolExecutor.execute(b0Var);
                    }
                }
            }
        }
        int i = this.f0;
        if (this.l0) {
            canvas.save();
            canvas.concat(matrix);
            l(canvas, jl1Var);
            canvas.restore();
        } else {
            jl1Var.g(canvas, matrix, i, null);
        }
        this.z0 = false;
    }

    public final void g(Canvas canvas) {
        jl1 jl1Var = this.e0;
        ji4 ji4Var = this.U;
        if (jl1Var == null || ji4Var == null) {
            return;
        }
        Matrix matrix = this.m0;
        matrix.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            float fWidth = bounds.width() / ji4Var.k.width();
            float fHeight = bounds.height() / ji4Var.k.height();
            matrix.preTranslate(bounds.left, bounds.top);
            matrix.preScale(fWidth, fHeight);
        }
        jl1Var.g(canvas, matrix, this.f0, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        ji4 ji4Var = this.U;
        if (ji4Var == null) {
            return -1;
        }
        return ji4Var.k.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        ji4 ji4Var = this.U;
        if (ji4Var == null) {
            return -1;
        }
        return ji4Var.k.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final Context h() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public final yl4 i() {
        yl4 yl4Var = null;
        for (String str : F0) {
            ji4 ji4Var = this.U;
            int size = ji4Var.g.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    yl4Var = null;
                    break;
                }
                yl4 yl4Var2 = (yl4) ji4Var.g.get(i);
                String str2 = yl4Var2.a;
                if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                    yl4Var = yl4Var2;
                    break;
                }
                i++;
            }
            if (yl4Var != null) {
                break;
            }
        }
        return yl4Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.z0) {
            return;
        }
        this.z0 = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ej4 ej4Var = this.V;
        if (ej4Var == null) {
            return false;
        }
        return ej4Var.g0;
    }

    public final void k() {
        if (this.e0 == null) {
            this.X.add(new ni4(this, 1));
            return;
        }
        d();
        boolean zB = b(h());
        ej4 ej4Var = this.V;
        if (zB || ej4Var.getRepeatCount() == 0) {
            if (isVisible()) {
                ej4Var.g0 = true;
                boolean zD = ej4Var.d();
                Iterator it = ej4Var.V.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorListener) it.next()).onAnimationStart(ej4Var, zD);
                }
                ej4Var.h((int) (ej4Var.d() ? ej4Var.b() : ej4Var.c()));
                ej4Var.Z = 0L;
                ej4Var.c0 = 0;
                if (ej4Var.g0) {
                    ej4Var.g(false);
                    Choreographer.getInstance().postFrameCallback(ej4Var);
                }
                this.E0 = 1;
            } else {
                this.E0 = 2;
            }
        }
        if (b(h())) {
            return;
        }
        yl4 yl4VarI = i();
        if (yl4VarI != null) {
            o((int) yl4VarI.b);
        } else {
            o((int) (ej4Var.X < 0.0f ? ej4Var.c() : ej4Var.b()));
        }
        ej4Var.g(true);
        ej4Var.e(ej4Var.d());
        if (isVisible()) {
            return;
        }
        this.E0 = 1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d3  */
    public final void l(Canvas canvas, jl1 jl1Var) {
        boolean z;
        if (this.U == null || jl1Var == null) {
            return;
        }
        if (this.o0 == null) {
            this.o0 = new Canvas();
            this.v0 = new RectF();
            this.w0 = new Matrix();
            this.y0 = new Matrix();
            this.p0 = new Rect();
            this.q0 = new RectF();
            this.r0 = new n54();
            this.s0 = new Rect();
            this.t0 = new Rect();
            this.u0 = new RectF();
        }
        canvas.getMatrix(this.w0);
        canvas.getClipBounds(this.p0);
        Rect rect = this.p0;
        this.q0.set(rect.left, rect.top, rect.right, rect.bottom);
        this.w0.mapRect(this.q0);
        e(this.q0, this.p0);
        boolean z2 = this.d0;
        RectF rectF = this.v0;
        if (z2) {
            rectF.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            jl1Var.a(rectF, null, false);
        }
        this.w0.mapRect(this.v0);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        RectF rectF2 = this.v0;
        rectF2.set(rectF2.left * fWidth, rectF2.top * fHeight, rectF2.right * fWidth, rectF2.bottom * fHeight);
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ViewParent parent = ((View) callback).getParent();
            if (parent instanceof ViewGroup) {
                z = !((ViewGroup) parent).getClipChildren();
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z) {
            RectF rectF3 = this.v0;
            Rect rect2 = this.p0;
            rectF3.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        RectF rectF4 = this.v0;
        if (!j(rectF4.left) || !j(rectF4.top) || !j(rectF4.right) || !j(rectF4.bottom)) {
            dg4.a("Skipping software rendering: transformed bounds contain non-finite values.");
            return;
        }
        int iCeil = (int) Math.ceil(this.v0.width());
        int iCeil2 = (int) Math.ceil(this.v0.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            dg4.a("Skipping software rendering: transformed bounds have negative values.");
            return;
        }
        long j = ((long) iCeil) * ((long) iCeil2);
        if (j > 50000000) {
            dg4.a("Skipping software rendering: bitmap request exceeds safe pixel count (" + j + ")");
            return;
        }
        Bitmap bitmap = this.n0;
        if (bitmap == null || bitmap.getWidth() < iCeil || this.n0.getHeight() < iCeil2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            this.n0 = bitmapCreateBitmap;
            this.o0.setBitmap(bitmapCreateBitmap);
            this.z0 = true;
        } else if (this.n0.getWidth() > iCeil || this.n0.getHeight() > iCeil2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.n0, 0, 0, iCeil, iCeil2);
            this.n0 = bitmapCreateBitmap2;
            this.o0.setBitmap(bitmapCreateBitmap2);
            this.z0 = true;
        }
        if (this.z0) {
            Matrix matrix = this.w0;
            float[] fArr = this.x0;
            matrix.getValues(fArr);
            float f = fArr[0];
            float f2 = fArr[4];
            Matrix matrix2 = this.w0;
            Matrix matrix3 = this.m0;
            matrix3.set(matrix2);
            matrix3.preScale(fWidth, fHeight);
            RectF rectF5 = this.v0;
            matrix3.postTranslate(-rectF5.left, -rectF5.top);
            matrix3.postScale(1.0f / f, 1.0f / f2);
            this.n0.eraseColor(0);
            this.o0.setMatrix(pq7.a);
            this.o0.scale(f, f2);
            jl1Var.g(this.o0, matrix3, this.f0, null);
            this.w0.invert(this.y0);
            this.y0.mapRect(this.u0, this.v0);
            e(this.u0, this.t0);
        }
        this.s0.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.n0, this.s0, this.t0, this.r0);
    }

    public final void m() {
        if (this.e0 == null) {
            this.X.add(new ni4(this, 0));
            return;
        }
        d();
        boolean zB = b(h());
        ej4 ej4Var = this.V;
        if (zB || ej4Var.getRepeatCount() == 0) {
            if (isVisible()) {
                ej4Var.g0 = true;
                ej4Var.g(false);
                Choreographer.getInstance().postFrameCallback(ej4Var);
                ej4Var.Z = 0L;
                if (ej4Var.d() && ej4Var.b0 == ej4Var.c()) {
                    ej4Var.h(ej4Var.b());
                } else if (!ej4Var.d() && ej4Var.b0 == ej4Var.b()) {
                    ej4Var.h(ej4Var.c());
                }
                Iterator it = ej4Var.W.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(ej4Var);
                }
                this.E0 = 1;
            } else {
                this.E0 = 3;
            }
        }
        if (b(h())) {
            return;
        }
        o((int) (ej4Var.X < 0.0f ? ej4Var.c() : ej4Var.b()));
        ej4Var.g(true);
        ej4Var.e(ej4Var.d());
        if (isVisible()) {
            return;
        }
        this.E0 = 1;
    }

    public final void n(ji4 ji4Var) {
        if (this.U == ji4Var) {
            return;
        }
        this.z0 = true;
        ej4 ej4Var = this.V;
        if (ej4Var.g0) {
            ej4Var.cancel();
            if (!isVisible()) {
                this.E0 = 1;
            }
        }
        this.U = null;
        this.e0 = null;
        this.Y = null;
        this.D0 = -3.4028235E38f;
        ej4Var.f0 = null;
        ej4Var.d0 = -2.14748365E9f;
        ej4Var.e0 = 2.14748365E9f;
        invalidateSelf();
        this.U = ji4Var;
        c();
        boolean z = ej4Var.f0 == null;
        ej4Var.f0 = ji4Var;
        if (z) {
            ej4Var.i(Math.max(ej4Var.d0, ji4Var.l), Math.min(ej4Var.e0, ji4Var.m));
        } else {
            ej4Var.i((int) ji4Var.l, (int) ji4Var.m);
        }
        float f = ej4Var.b0;
        ej4Var.b0 = 0.0f;
        ej4Var.a0 = 0.0f;
        ej4Var.h((int) f);
        ej4Var.f();
        p(ej4Var.getAnimatedFraction());
        ArrayList arrayList = this.X;
        Iterator it = new ArrayList(arrayList).iterator();
        while (it.hasNext()) {
            si4 si4Var = (si4) it.next();
            if (si4Var != null) {
                si4Var.run();
            }
            it.remove();
        }
        arrayList.clear();
        ji4Var.a.getClass();
        d();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
    }

    public final void o(final int i) {
        if (this.U != null) {
            this.V.h(i);
        } else {
            this.X.add(new si4() { // from class: ri4
                @Override // defpackage.si4
                public final void run() {
                    this.a.o(i);
                }
            });
        }
    }

    public final void p(final float f) {
        ji4 ji4Var = this.U;
        if (ji4Var == null) {
            this.X.add(new si4() { // from class: pi4
                @Override // defpackage.si4
                public final void run() {
                    this.a.p(f);
                }
            });
        } else {
            this.V.h(et4.f(ji4Var.l, ji4Var.m, f));
        }
    }

    public final boolean q() {
        ji4 ji4Var = this.U;
        if (ji4Var == null) {
            return false;
        }
        float f = this.D0;
        float fA = this.V.a();
        this.D0 = fA;
        return Math.abs(fA - f) * ji4Var.b() >= 50.0f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f0 = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        dg4.a("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            int i = this.E0;
            if (i == 2) {
                k();
                return visible;
            }
            if (i == 3) {
                m();
                return visible;
            }
        } else {
            ej4 ej4Var = this.V;
            if (ej4Var.g0) {
                this.X.clear();
                ej4Var.g(true);
                Iterator it = ej4Var.W.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(ej4Var);
                }
                if (!isVisible()) {
                    this.E0 = 1;
                }
                this.E0 = 3;
                return visible;
            }
            if (zIsVisible) {
                this.E0 = 1;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        k();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.X.clear();
        ej4 ej4Var = this.V;
        ej4Var.g(true);
        ej4Var.e(ej4Var.d());
        if (isVisible()) {
            return;
        }
        this.E0 = 1;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }
}
