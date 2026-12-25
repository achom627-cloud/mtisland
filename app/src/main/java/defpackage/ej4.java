package defpackage;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.Choreographer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ej4 extends ValueAnimator implements Choreographer.FrameCallback {
    public ji4 f0;
    public final CopyOnWriteArraySet U = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet V = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet W = new CopyOnWriteArraySet();
    public float X = 1.0f;
    public boolean Y = false;
    public long Z = 0;
    public float a0 = 0.0f;
    public float b0 = 0.0f;
    public int c0 = 0;
    public float d0 = -2.14748365E9f;
    public float e0 = 2.14748365E9f;
    public boolean g0 = false;

    public final float a() {
        ji4 ji4Var = this.f0;
        if (ji4Var == null) {
            return 0.0f;
        }
        float f = this.b0;
        float f2 = ji4Var.l;
        return (f - f2) / (ji4Var.m - f2);
    }

    @Override // android.animation.Animator
    public final void addListener(Animator.AnimatorListener animatorListener) {
        this.V.add(animatorListener);
    }

    @Override // android.animation.Animator
    public final void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.W.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.U.add(animatorUpdateListener);
    }

    public final float b() {
        ji4 ji4Var = this.f0;
        if (ji4Var == null) {
            return 0.0f;
        }
        float f = this.e0;
        return f == 2.14748365E9f ? ji4Var.m : f;
    }

    public final float c() {
        ji4 ji4Var = this.f0;
        if (ji4Var == null) {
            return 0.0f;
        }
        float f = this.d0;
        return f == -2.14748365E9f ? ji4Var.l : f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.V.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        e(d());
        g(true);
    }

    public final boolean d() {
        return this.X < 0.0f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z = false;
        if (this.g0) {
            g(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        ji4 ji4Var = this.f0;
        if (ji4Var == null || !this.g0) {
            return;
        }
        long j2 = this.Z;
        float fAbs = (j2 != 0 ? j - j2 : 0L) / ((1.0E9f / ji4Var.n) / Math.abs(this.X));
        float f = this.a0;
        if (d()) {
            fAbs = -fAbs;
        }
        float f2 = f + fAbs;
        float fC = c();
        float fB = b();
        PointF pointF = et4.a;
        if (f2 >= fC && f2 <= fB) {
            z = true;
        }
        float fB2 = et4.b(f2, c(), b());
        this.a0 = fB2;
        this.b0 = fB2;
        this.Z = j;
        if (z) {
            f();
        } else if (getRepeatCount() == -1 || this.c0 < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.Y = !this.Y;
                this.X = -this.X;
            } else {
                float fB3 = d() ? b() : c();
                this.a0 = fB3;
                this.b0 = fB3;
            }
            this.Z = j;
            f();
            Iterator it = this.V.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
            }
            this.c0++;
        } else {
            float fC2 = this.X < 0.0f ? c() : b();
            this.a0 = fC2;
            this.b0 = fC2;
            g(true);
            f();
            e(d());
        }
        if (this.f0 == null) {
            return;
        }
        float f3 = this.b0;
        float f4 = this.d0;
        if (f3 < f4 || f3 > this.e0) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(f4), Float.valueOf(this.e0), Float.valueOf(this.b0)));
        }
    }

    public final void e(boolean z) {
        Iterator it = this.V.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationEnd(this, z);
        }
    }

    public final void f() {
        Iterator it = this.U.iterator();
        while (it.hasNext()) {
            ((ValueAnimator.AnimatorUpdateListener) it.next()).onAnimationUpdate(this);
        }
    }

    public final void g(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.g0 = false;
        }
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fC;
        float fB;
        float fC2;
        if (this.f0 == null) {
            return 0.0f;
        }
        if (d()) {
            fC = b() - this.b0;
            fB = b();
            fC2 = c();
        } else {
            fC = this.b0 - c();
            fB = b();
            fC2 = c();
        }
        return fC / (fB - fC2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(a());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        ji4 ji4Var = this.f0;
        if (ji4Var == null) {
            return 0L;
        }
        return (long) ji4Var.b();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    public final void h(float f) {
        if (this.a0 == f) {
            return;
        }
        float fB = et4.b(f, c(), b());
        this.a0 = fB;
        this.b0 = fB;
        this.Z = 0L;
        f();
    }

    public final void i(float f, float f2) {
        if (f > f2) {
            b66.e("minFrame (", f, ") must be <= maxFrame (", f2, ")");
            return;
        }
        ji4 ji4Var = this.f0;
        float f3 = ji4Var == null ? -3.4028235E38f : ji4Var.l;
        float f4 = ji4Var == null ? Float.MAX_VALUE : ji4Var.m;
        float fB = et4.b(f, f3, f4);
        float fB2 = et4.b(f2, f3, f4);
        if (fB == this.d0 && fB2 == this.e0) {
            return;
        }
        this.d0 = fB;
        this.e0 = fB2;
        h((int) et4.b(this.b0, fB, fB2));
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.g0;
    }

    @Override // android.animation.Animator
    public final void removeAllListeners() {
        this.V.clear();
    }

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        this.U.clear();
    }

    @Override // android.animation.Animator
    public final void removeListener(Animator.AnimatorListener animatorListener) {
        this.V.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public final void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.W.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.U.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.Y) {
            return;
        }
        this.Y = false;
        this.X = -this.X;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setStartDelay(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final /* bridge */ /* synthetic */ Animator setDuration(long j) {
        setDuration(j);
        throw null;
    }
}
