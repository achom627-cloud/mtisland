package defpackage;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i76 extends View {
    public static final int[] c0 = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] d0 = new int[0];
    public in7 U;
    public Boolean V;
    public Long W;
    public b0 a0;
    public o8 b0;

    private final void setRippleState(boolean z) throws Throwable {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.a0;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.W;
        long jLongValue = jCurrentAnimationTimeMillis - (l != null ? l.longValue() : 0L);
        if (z || jLongValue >= 5) {
            int[] iArr = z ? c0 : d0;
            in7 in7Var = this.U;
            if (in7Var != null) {
                in7Var.setState(iArr);
            }
        } else {
            b0 b0Var = new b0(23, this);
            this.a0 = b0Var;
            postDelayed(b0Var, 50L);
        }
        this.W = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRippleState$lambda$1(i76 i76Var) {
        in7 in7Var = i76Var.U;
        if (in7Var != null) {
            in7Var.setState(d0);
        }
        i76Var.a0 = null;
    }

    public final void b(us5 us5Var, boolean z, long j, int i, long j2, float f, o8 o8Var) throws Throwable {
        if (this.U == null || !Boolean.valueOf(z).equals(this.V)) {
            in7 in7Var = new in7(z);
            setBackground(in7Var);
            this.U = in7Var;
            this.V = Boolean.valueOf(z);
        }
        in7 in7Var2 = this.U;
        in7Var2.getClass();
        this.b0 = o8Var;
        e(f, i, j, j2);
        if (z) {
            in7Var2.setHotspot(Float.intBitsToFloat((int) (us5Var.a >> 32)), Float.intBitsToFloat((int) (us5Var.a & 4294967295L)));
        } else {
            in7Var2.setHotspot(in7Var2.getBounds().centerX(), in7Var2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() throws Throwable {
        this.b0 = null;
        b0 b0Var = this.a0;
        if (b0Var != null) {
            removeCallbacks(b0Var);
            b0 b0Var2 = this.a0;
            b0Var2.getClass();
            b0Var2.run();
        } else {
            in7 in7Var = this.U;
            if (in7Var != null) {
                in7Var.setState(d0);
            }
        }
        in7 in7Var2 = this.U;
        if (in7Var2 == null) {
            return;
        }
        in7Var2.setVisible(false, false);
        unscheduleDrawable(in7Var2);
    }

    public final void d() throws Throwable {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) throws Throwable {
        if (isAttachedToWindow()) {
            super.draw(canvas);
        } else {
            c();
        }
    }

    public final void e(float f, int i, long j, long j2) {
        in7 in7Var = this.U;
        if (in7Var == null) {
            return;
        }
        if (in7Var.getRadius() != i) {
            in7Var.setRadius(i);
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        long jB = ef1.b(f, j2);
        ef1 ef1Var = in7Var.V;
        if (!(ef1Var == null ? false : ef1.d(ef1Var.a, jB))) {
            in7Var.V = new ef1(jB);
            in7Var.setColor(ColorStateList.valueOf(hw4.j(jB)));
        }
        Rect rect = new Rect(0, 0, ln4.i(Float.intBitsToFloat((int) (j >> 32))), ln4.i(Float.intBitsToFloat((int) (j & 4294967295L))));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        in7Var.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        o8 o8Var = this.b0;
        if (o8Var != null) {
            o8Var.c();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }
}
