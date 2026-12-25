package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ke4 implements View.OnTouchListener {
    public static final int l0 = ViewConfiguration.getTapTimeout();
    public final uv U;
    public final AccelerateInterpolator V;
    public final dk2 W;
    public rc X;
    public final float[] Y;
    public final float[] Z;
    public final int a0;
    public final int b0;
    public final float[] c0;
    public final float[] d0;
    public final float[] e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final dk2 k0;

    public ke4(dk2 dk2Var) {
        uv uvVar = new uv();
        uvVar.e = Long.MIN_VALUE;
        uvVar.g = -1L;
        uvVar.f = 0L;
        this.U = uvVar;
        this.V = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.Y = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.Z = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.c0 = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.d0 = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.e0 = fArr5;
        this.W = dk2Var;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        this.a0 = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.b0 = l0;
        uvVar.a = 500;
        uvVar.b = 500;
        this.k0 = dk2Var;
    }

    public static float b(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(int i, float f, float f2, float f3) {
        float fB;
        float interpolation;
        float fB2 = b(this.Y[i] * f2, 0.0f, this.Z[i]);
        float fC = c(f2 - f, fB2) - c(f, fB2);
        AccelerateInterpolator accelerateInterpolator = this.V;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f4 = this.c0[i];
            float f5 = this.d0[i];
            float f6 = this.e0[i];
            float f7 = f4 * f3;
            return fB > 0.0f ? b(fB * f7, f5, f6) : -b((-fB) * f7, f5, f6);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f8 = this.c0[i];
        float f9 = this.d0[i];
        float f10 = this.e0[i];
        float f11 = f8 * f3;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f, float f2) {
        if (f2 != 0.0f) {
            int i = this.a0;
            if (i == 0 || i == 1) {
                if (f < f2) {
                    if (f >= 0.0f) {
                        return 1.0f - (f / f2);
                    }
                    if (this.i0 && i == 1) {
                        return 1.0f;
                    }
                }
            } else if (i == 2 && f < 0.0f) {
                return f / (-f2);
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i = 0;
        if (this.g0) {
            this.i0 = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        uv uvVar = this.U;
        int i2 = (int) (jCurrentAnimationTimeMillis - uvVar.e);
        int i3 = uvVar.b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        uvVar.i = i;
        uvVar.h = uvVar.a(jCurrentAnimationTimeMillis);
        uvVar.g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        dk2 dk2Var;
        int count;
        uv uvVar = this.U;
        float f = uvVar.d;
        int iAbs = (int) (f / Math.abs(f));
        Math.abs(uvVar.c);
        if (iAbs != 0 && (count = (dk2Var = this.k0).getCount()) != 0) {
            int childCount = dk2Var.getChildCount();
            int firstVisiblePosition = dk2Var.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && dk2Var.getChildAt(0).getTop() >= 0)) : !(i >= count && dk2Var.getChildAt(childCount - 1).getBottom() <= dk2Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.j0
            r1 = 0
            if (r0 != 0) goto L7
            goto L7c
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7c
        L17:
            r7.d()
            return r1
        L1b:
            r7.h0 = r2
            r7.f0 = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            dk2 r4 = r7.W
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r1, r0, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r2, r9, r8, r3)
            uv r9 = r7.U
            r9.c = r0
            r9.d = r8
            boolean r8 = r7.i0
            if (r8 != 0) goto L7c
            boolean r8 = r7.e()
            if (r8 == 0) goto L7c
            rc r8 = r7.X
            if (r8 != 0) goto L60
            rc r8 = new rc
            r8.<init>(r2, r7)
            r7.X = r8
        L60:
            r7.i0 = r2
            r7.g0 = r2
            boolean r8 = r7.f0
            if (r8 != 0) goto L75
            int r8 = r7.b0
            if (r8 <= 0) goto L75
            rc r9 = r7.X
            long r5 = (long) r8
            java.util.WeakHashMap r8 = defpackage.vt7.a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7a
        L75:
            rc r8 = r7.X
            r8.run()
        L7a:
            r7.f0 = r2
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke4.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
