package defpackage;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cn4 extends Drawable implements sp6 {
    public static final bn4[] w0;
    public final o83 U;
    public an4 V;
    public final jp6[] W;
    public final jp6[] X;
    public final BitSet Y;
    public boolean Z;
    public boolean a0;
    public final Matrix b0;
    public final Path c0;
    public final Path d0;
    public final RectF e0;
    public final RectF f0;
    public final Region g0;
    public final Region h0;
    public final Paint i0;
    public final Paint j0;
    public final zm4 k0;
    public final ro6 l0;
    public PorterDuffColorFilter m0;
    public PorterDuffColorFilter n0;
    public final RectF o0;
    public boolean p0;
    public po6 q0;
    public vy6 r0;
    public final uy6[] s0;
    public float[] t0;
    public float[] u0;
    public tq1 v0;

    static {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        w0 = new bn4[4];
        int i = 0;
        while (true) {
            bn4[] bn4VarArr = w0;
            if (i >= bn4VarArr.length) {
                return;
            }
            bn4VarArr[i] = new bn4(i);
            i++;
        }
    }

    public cn4(an4 an4Var) {
        this.U = new o83(this);
        this.W = new jp6[4];
        this.X = new jp6[4];
        this.Y = new BitSet(8);
        this.b0 = new Matrix();
        this.c0 = new Path();
        this.d0 = new Path();
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new Region();
        this.h0 = new Region();
        Paint paint = new Paint(1);
        this.i0 = paint;
        Paint paint2 = new Paint(1);
        this.j0 = paint2;
        ko6 ko6Var = new ko6();
        new Path();
        Paint paint3 = new Paint();
        Paint paint4 = new Paint();
        ko6Var.U = ng1.j(-16777216, 68);
        ng1.j(-16777216, 20);
        ng1.j(-16777216, 0);
        paint4.setColor(ko6Var.U);
        paint3.setColor(0);
        Paint paint5 = new Paint(4);
        paint5.setStyle(Paint.Style.FILL);
        new Paint(paint5);
        this.l0 = ro6.b();
        this.o0 = new RectF();
        this.p0 = true;
        this.s0 = new uy6[4];
        this.V = an4Var;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m();
        k(getState());
        this.k0 = new zm4(this);
    }

    public final void a(RectF rectF, Path path) {
        this.l0.a(this.V.a.c(), this.t0, this.V.i, rectF, this.k0, path);
        if (this.V.h != 1.0f) {
            Matrix matrix = this.b0;
            matrix.reset();
            float f = this.V.h;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.o0, true);
    }

    public final float b(RectF rectF, po6 po6Var, float[] fArr) {
        if (fArr == null) {
            if (po6Var.h(rectF)) {
                return po6Var.e.a(rectF);
            }
            return -1.0f;
        }
        if (this.p0) {
            return fArr[0];
        }
        return -1.0f;
    }

    public final int c(int i) {
        int i2;
        an4 an4Var = this.V;
        float f = an4Var.m + 0.0f + an4Var.l;
        cq2 cq2Var = an4Var.b;
        if (cq2Var == null || !cq2Var.a || ng1.j(i, 255) != cq2Var.d) {
            return i;
        }
        float f2 = cq2Var.e;
        float fMin = (f2 <= 0.0f || f <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int i3 = k58.i(fMin, ng1.j(i, 255), cq2Var.b);
        if (fMin > 0.0f && (i2 = cq2Var.c) != 0) {
            i3 = ng1.g(ng1.j(i2, cq2.f), i3);
        }
        return ng1.j(i3, iAlpha);
    }

    public final RectF d() {
        Rect bounds = getBounds();
        RectF rectF = this.e0;
        rectF.set(bounds);
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Path path;
        PorterDuffColorFilter porterDuffColorFilter = this.m0;
        Paint paint = this.i0;
        paint.setColorFilter(porterDuffColorFilter);
        int alpha = paint.getAlpha();
        int i = this.V.k;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.n0;
        Paint paint2 = this.j0;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setStrokeWidth(this.V.j);
        int alpha2 = paint2.getAlpha();
        int i2 = this.V.k;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        f();
        boolean zH = h();
        Paint.Style style = this.V.p;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            boolean z = this.Z;
            Path path2 = this.c0;
            if (z) {
                if (!zH) {
                    a(d(), path2);
                }
                this.Z = false;
            }
            f();
            po6 po6VarC = this.V.a.c();
            float[] fArr = this.t0;
            RectF rectFD = d();
            float fB = b(rectFD, po6VarC, fArr);
            if (fB >= 0.0f) {
                float f = fB * this.V.i;
                canvas.drawRoundRect(rectFD, f, f, paint);
            } else {
                canvas.drawPath(path2, paint);
            }
        }
        if (g()) {
            boolean z2 = this.a0;
            RectF rectF = this.f0;
            Path path3 = this.d0;
            if (z2) {
                po6 po6VarC2 = this.V.a.c();
                oo6 oo6VarI = po6VarC2.i();
                pq1 pq1Var = po6VarC2.e;
                o83 o83Var = this.U;
                oo6VarI.e = o83Var.p(pq1Var);
                oo6VarI.f = o83Var.p(po6VarC2.f);
                oo6VarI.h = o83Var.p(po6VarC2.h);
                oo6VarI.g = o83Var.p(po6VarC2.g);
                this.q0 = oo6VarI.a();
                float[] fArr2 = this.t0;
                if (fArr2 != null) {
                    if (this.u0 == null) {
                        this.u0 = new float[fArr2.length];
                    }
                    float fE = e();
                    int i3 = 0;
                    while (true) {
                        float[] fArr3 = this.t0;
                        if (i3 >= fArr3.length) {
                            break;
                        }
                        this.u0[i3] = Math.max(0.0f, fArr3[i3] - fE);
                        i3++;
                    }
                } else {
                    this.u0 = null;
                }
                if (zH) {
                    path = path3;
                } else {
                    po6 po6Var = this.q0;
                    float[] fArr4 = this.u0;
                    float f2 = this.V.i;
                    rectF.set(d());
                    float fE2 = e();
                    rectF.inset(fE2, fE2);
                    this.l0.a(po6Var, fArr4, f2, rectF, null, path3);
                    path = path3;
                }
                this.a0 = false;
            } else {
                path = path3;
            }
            po6 po6Var2 = this.q0;
            float[] fArr5 = this.u0;
            rectF.set(d());
            float fE3 = e();
            rectF.inset(fE3, fE3);
            float fB2 = b(rectF, po6Var2, fArr5);
            if (fB2 >= 0.0f) {
                float f3 = fB2 * this.V.i;
                canvas.drawRoundRect(rectF, f3, f3, paint2);
            } else {
                canvas.drawPath(path, paint2);
            }
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final float e() {
        if (g()) {
            return this.j0.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public final boolean f() {
        an4 an4Var = this.V;
        an4Var.getClass();
        if (an4Var.n <= 0 || h()) {
            return false;
        }
        this.c0.isConvex();
        return false;
    }

    public final boolean g() {
        Paint.Style style = this.V.p;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.j0.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.V.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.V;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        this.V.getClass();
        RectF rectFD = d();
        if (rectFD.isEmpty()) {
            return;
        }
        float fB = b(rectFD, this.V.a.c(), this.t0);
        if (fB >= 0.0f) {
            outline.setRoundRect(getBounds(), fB * this.V.i);
            return;
        }
        boolean z = this.Z;
        Path path = this.c0;
        if (z) {
            a(rectFD, path);
            this.Z = false;
        }
        vj2.a(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.V.g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.g0;
        region.set(bounds);
        RectF rectFD = d();
        Path path = this.c0;
        a(rectFD, path);
        Region region2 = this.h0;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final boolean h() {
        if (this.V.a.b(getState()).h(d())) {
            return this.t0 == null || this.p0;
        }
        return false;
    }

    public final void i(vy6 vy6Var) {
        if (this.r0 == vy6Var) {
            return;
        }
        this.r0 = vy6Var;
        int i = 0;
        while (true) {
            uy6[] uy6VarArr = this.s0;
            if (i >= uy6VarArr.length) {
                l(getState(), true);
                invalidateSelf();
                return;
            }
            if (uy6VarArr[i] == null) {
                uy6VarArr[i] = new uy6(this, w0[i]);
            }
            uy6 uy6Var = uy6VarArr[i];
            vy6 vy6Var2 = new vy6();
            float f = (float) vy6Var.b;
            if (f < 0.0f) {
                ev2.o("Damping ratio must be non-negative");
                return;
            }
            vy6Var2.b = f;
            vy6Var2.c = false;
            double d = vy6Var.a;
            float f2 = (float) (d * d);
            if (f2 <= 0.0f) {
                ev2.o("Spring stiffness constant must be positive.");
                return;
            }
            vy6Var2.a = Math.sqrt(f2);
            vy6Var2.c = false;
            uy6Var.j = vy6Var2;
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.Z = true;
        this.a0 = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.V.e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.V.getClass();
        ColorStateList colorStateList2 = this.V.d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.V.c;
        return (colorStateList3 != null && colorStateList3.isStateful()) || this.V.a.d();
    }

    public final void j(no6 no6Var) {
        if (no6Var instanceof po6) {
            setShapeAppearanceModel((po6) no6Var);
            return;
        }
        vz6 vz6Var = (vz6) no6Var;
        an4 an4Var = this.V;
        if (an4Var.a != vz6Var) {
            an4Var.a = vz6Var;
            l(getState(), true);
            invalidateSelf();
        }
    }

    public final boolean k(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.V.c == null || color2 == (colorForState2 = this.V.c.getColorForState(iArr, (color2 = (paint2 = this.i0).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.V.d == null || color == (colorForState = this.V.d.getColorForState(iArr, (color = (paint = this.j0).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.lang.Object, rl] */
    public final void l(int[] iArr, boolean z) {
        boolean z2;
        pq1 pq1Var;
        RectF rectFD = d();
        if (!this.V.a.d() || rectFD.isEmpty()) {
            return;
        }
        int i = 0;
        boolean z3 = z | (this.r0 == null);
        if (this.t0 == null) {
            this.t0 = new float[4];
        }
        po6 po6VarB = this.V.a.b(iArr);
        float[] fArr = this.t0;
        if (fArr.length > 1) {
            float f = fArr[0];
            int i2 = 1;
            while (true) {
                if (i2 < fArr.length) {
                    if (fArr[i2] == f) {
                        i2++;
                    }
                } else if (po6VarB.h(d())) {
                    z2 = true;
                }
                z2 = false;
            }
        } else if (po6VarB.h(d())) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.p0 = z2;
        if (!z2) {
            this.Z = true;
            this.a0 = true;
        }
        int i3 = 0;
        while (i3 < 4) {
            this.l0.getClass();
            if (i3 == 1) {
                pq1Var = po6VarB.g;
            } else if (i3 != 2) {
                pq1Var = i3 != 3 ? po6VarB.f : po6VarB.e;
            } else {
                pq1Var = po6VarB.h;
            }
            float fA = pq1Var.a(rectFD);
            if (z3) {
                this.t0[i3] = fA;
            }
            uy6[] uy6VarArr = this.s0;
            uy6 uy6Var = uy6VarArr[i3];
            if (uy6Var != null) {
                if (uy6Var.e) {
                    uy6Var.k = fA;
                } else {
                    if (uy6Var.j == null) {
                        uy6Var.j = new vy6(fA);
                    }
                    vy6 vy6Var = uy6Var.j;
                    double d = fA;
                    vy6Var.i = d;
                    double d2 = (float) d;
                    if (d2 > 3.4028234663852886E38d) {
                        b66.o("Final position of the spring cannot be greater than the max value.");
                        return;
                    }
                    if (d2 < -3.4028234663852886E38d) {
                        b66.o("Final position of the spring cannot be less than the min value.");
                        return;
                    }
                    double dAbs = Math.abs(uy6Var.g * 0.75f);
                    vy6Var.d = dAbs;
                    vy6Var.e = dAbs * 62.5d;
                    fw3 fw3Var = uy6.a().e;
                    fw3Var.getClass();
                    if (Thread.currentThread() != ((Looper) fw3Var.W).getThread()) {
                        throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
                    }
                    boolean z4 = uy6Var.e;
                    if (!z4 && !z4) {
                        uy6Var.e = true;
                        float fC = uy6Var.d.c(uy6Var.c);
                        uy6Var.b = fC;
                        if (fC > Float.MAX_VALUE || fC < -3.4028235E38f) {
                            ev2.o("Starting value need to be in between min value and max value");
                            return;
                        }
                        tl tlVarA = uy6.a();
                        ArrayList arrayList = tlVarA.b;
                        if (arrayList.size() == 0) {
                            ((Choreographer) tlVarA.e.V).postFrameCallback(new sl(i, tlVarA.d));
                            if (Build.VERSION.SDK_INT >= 33) {
                                tlVarA.g = ValueAnimator.getDurationScale();
                                if (tlVarA.h == null) {
                                    tlVarA.h = new fw3(tlVarA);
                                }
                                final fw3 fw3Var2 = tlVarA.h;
                                if (((rl) fw3Var2.V) == null) {
                                    ?? r13 = new ValueAnimator.DurationScaleChangeListener() { // from class: rl
                                        @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                                        public final void onChanged(float f2) {
                                            ((tl) fw3Var2.W).g = f2;
                                        }
                                    };
                                    fw3Var2.V = r13;
                                    ValueAnimator.registerDurationScaleChangeListener(r13);
                                }
                            }
                        }
                        if (!arrayList.contains(uy6Var)) {
                            arrayList.add(uy6Var);
                        }
                    }
                }
                if (z3) {
                    uy6 uy6Var2 = uy6VarArr[i3];
                    if (uy6Var2.j.b <= 0.0d) {
                        b66.o("Spring animations can only come to an end when there is damping");
                        return;
                    }
                    fw3 fw3Var3 = uy6.a().e;
                    fw3Var3.getClass();
                    if (Thread.currentThread() != ((Looper) fw3Var3.W).getThread()) {
                        throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
                    }
                    if (uy6Var2.e) {
                        uy6Var2.l = true;
                    }
                } else {
                    continue;
                }
            }
            i3++;
        }
        if (z3) {
            invalidateSelf();
        }
    }

    public final boolean m() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.m0;
        PorterDuffColorFilter porterDuffColorFilter3 = this.n0;
        an4 an4Var = this.V;
        ColorStateList colorStateList = an4Var.e;
        PorterDuff.Mode mode = an4Var.f;
        if (colorStateList == null || mode == null) {
            int color = this.i0.getColor();
            int iC = c(color);
            porterDuffColorFilter = iC != color ? new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN) : null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(c(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.m0 = porterDuffColorFilter;
        this.V.getClass();
        this.n0 = null;
        this.V.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.m0) && Objects.equals(porterDuffColorFilter3, this.n0)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        an4 an4Var = this.V;
        an4 an4Var2 = new an4();
        an4Var2.c = null;
        an4Var2.d = null;
        an4Var2.e = null;
        an4Var2.f = PorterDuff.Mode.SRC_IN;
        an4Var2.g = null;
        an4Var2.h = 1.0f;
        an4Var2.i = 1.0f;
        an4Var2.k = 255;
        an4Var2.l = 0.0f;
        an4Var2.m = 0.0f;
        an4Var2.n = 0;
        an4Var2.o = 0;
        an4Var2.p = Paint.Style.FILL_AND_STROKE;
        an4Var2.a = an4Var.a;
        an4Var2.b = an4Var.b;
        an4Var2.j = an4Var.j;
        an4Var2.c = an4Var.c;
        an4Var2.d = an4Var.d;
        an4Var2.f = an4Var.f;
        an4Var2.e = an4Var.e;
        an4Var2.k = an4Var.k;
        an4Var2.h = an4Var.h;
        an4Var2.o = an4Var.o;
        an4Var2.i = an4Var.i;
        an4Var2.l = an4Var.l;
        an4Var2.m = an4Var.m;
        an4Var2.n = an4Var.n;
        an4Var2.p = an4Var.p;
        Rect rect = an4Var.g;
        if (rect != null) {
            an4Var2.g = new Rect(rect);
        }
        this.V = an4Var2;
        return this;
    }

    public final void n() {
        an4 an4Var = this.V;
        float f = an4Var.m + 0.0f;
        an4Var.n = (int) Math.ceil(0.75f * f);
        this.V.o = (int) Math.ceil(f * 0.25f);
        m();
        f();
        if (h()) {
            super.invalidateSelf();
        } else {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.Z = true;
        this.a0 = true;
        super.onBoundsChange(rect);
        if (!this.V.a.d() || rect.isEmpty()) {
            return;
        }
        int[] state = getState();
        boolean z = false;
        for (uy6 uy6Var : this.s0) {
            if (uy6Var != null && uy6Var.e) {
                z = true;
                break;
            }
        }
        l(state, true ^ z);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.V.a.d()) {
            l(iArr, false);
        }
        boolean z = k(iArr) || m();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        an4 an4Var = this.V;
        if (an4Var.k != i) {
            an4Var.k = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.V.getClass();
        super.invalidateSelf();
    }

    @Override // defpackage.sp6
    public final void setShapeAppearanceModel(po6 po6Var) {
        this.V.a = po6Var;
        this.t0 = null;
        this.u0 = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.V.e = colorStateList;
        m();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        an4 an4Var = this.V;
        if (an4Var.f != mode) {
            an4Var.f = mode;
            m();
            super.invalidateSelf();
        }
    }

    public cn4(no6 no6Var) {
        this(new an4(no6Var));
    }

    public cn4(po6 po6Var) {
        this(new an4(po6Var));
    }
}
