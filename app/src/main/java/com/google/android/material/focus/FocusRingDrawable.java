package com.google.android.material.focus;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.animation.OvershootInterpolator;
import defpackage.cn2;
import defpackage.cn4;
import defpackage.g58;
import defpackage.hz5;
import defpackage.i;
import defpackage.no6;
import defpackage.po6;
import defpackage.ro6;
import defpackage.u86;
import defpackage.v43;
import defpackage.w43;
import defpackage.y2;
import java.io.IOException;
import java.lang.ref.WeakReference;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class FocusRingDrawable extends DrawableWrapper {
    public static final ColorDrawable j0 = new ColorDrawable(0);
    public static final int[] k0 = {R.attr.state_focused, R.attr.state_window_focused};
    public static final OvershootInterpolator l0 = new OvershootInterpolator(4.0f);
    public static final v43 m0 = new v43("interpolation");
    public final Paint U;
    public final RectF V;
    public final Rect W;
    public final Path X;
    public final Path Y;
    public final Matrix Z;
    public final ro6 a0;
    public WeakReference b0;
    public float c0;
    public ObjectAnimator d0;
    public float e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public w43 i0;

    public FocusRingDrawable(w43 w43Var, Resources resources) {
        super(null);
        Paint paint = new Paint(1);
        this.U = paint;
        this.V = new RectF();
        this.W = new Rect();
        this.X = new Path();
        this.Y = new Path();
        this.Z = new Matrix();
        this.a0 = ro6.b();
        this.c0 = -1.0f;
        this.e0 = 1.0f;
        this.g0 = false;
        this.h0 = false;
        w43 w43Var2 = new w43(w43Var);
        this.i0 = w43Var2;
        Drawable.ConstantState constantState = w43Var2.a;
        if (constantState != null) {
            setDrawable(resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
        }
        paint.setStyle(Paint.Style.STROKE);
        if (Float.isNaN(this.i0.j)) {
            return;
        }
        paint.setStrokeWidth(this.i0.j);
    }

    public static int c(TypedArray typedArray, int i) {
        if (typedArray.getType(i) != 2) {
            return Integer.MIN_VALUE;
        }
        TypedValue typedValue = new TypedValue();
        if (typedArray.getValue(i, typedValue)) {
            return typedValue.data;
        }
        return Integer.MIN_VALUE;
    }

    public static float e(float f, Resources.Theme theme, int i, TypedArray typedArray, int i2, int i3) {
        if (!Float.isNaN(f)) {
            return f;
        }
        Resources resources = theme.getResources();
        if (i != Float.MIN_VALUE) {
            TypedValue typedValue = new TypedValue();
            if (theme.resolveAttribute(i, typedValue, true)) {
                return typedValue.getDimension(resources.getDisplayMetrics());
            }
        }
        float dimension = typedArray.getDimension(i2, Float.NaN);
        if (!Float.isNaN(dimension)) {
            return dimension;
        }
        if (i3 == 0) {
            return Float.NaN;
        }
        return resources.getDimension(i3);
    }

    public final void a(RectF rectF) {
        Rect rect = this.i0.w;
        if (rect != null) {
            rectF.set(rect);
            return;
        }
        WeakReference weakReference = this.b0;
        if (weakReference != null && weakReference.get() != null) {
            rectF.set(((cn4) this.b0.get()).getBounds());
            return;
        }
        if (!(getDrawable() instanceof RippleDrawable)) {
            rectF.set(getBounds());
            return;
        }
        RippleDrawable rippleDrawable = (RippleDrawable) getDrawable();
        Rect rect2 = this.W;
        rippleDrawable.getHotspotBounds(rect2);
        int radius = rippleDrawable.getRadius();
        if (radius > 0) {
            rect2.inset(Math.max(0, (rect2.width() / 2) - radius), Math.max(0, (rect2.height() / 2) - radius));
        }
        rectF.set(rect2);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        d(theme);
    }

    public final void b(Canvas canvas, Path path, float f, float f2, int i) {
        RectF rectF = this.V;
        a(rectF);
        float f3 = f * 2.0f;
        float fWidth = 1.0f - (f3 / rectF.width());
        float fHeight = 1.0f - (f3 / rectF.height());
        Matrix matrix = this.Z;
        matrix.reset();
        matrix.postScale(fWidth, fHeight, rectF.centerX(), rectF.centerY());
        Path path2 = this.X;
        path.transform(matrix, path2);
        float f4 = f2 * this.e0;
        Paint paint = this.U;
        paint.setStrokeWidth(f4);
        paint.setColor(i);
        canvas.drawPath(path2, paint);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0074  */
    public final void d(Resources.Theme theme) {
        TypedValue typedValueC;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(hz5.e);
        int i = this.i0.d;
        if (i != Integer.MIN_VALUE && (typedValueC = g58.c(theme, i)) != null) {
            w43 w43Var = this.i0;
            w43Var.c = typedValueC.data != 0;
            w43Var.e = true;
        }
        w43 w43Var2 = this.i0;
        if (!w43Var2.e) {
            w43Var2.c = g58.d(theme, com.pryshedko.mtisland.R.attr.focusRingsEnabled, w43Var2.c);
        }
        w43 w43Var3 = this.i0;
        if (w43Var3.c) {
            int color = w43Var3.f;
            int i2 = w43Var3.g;
            if (color == Integer.MIN_VALUE) {
                if (i2 != Integer.MIN_VALUE) {
                    TypedValue typedValue = new TypedValue();
                    if (theme.resolveAttribute(i2, typedValue, true)) {
                        color = typedValue.data;
                    } else {
                        color = typedArrayObtainStyledAttributes.getColor(5, -16777216);
                    }
                } else {
                    color = typedArrayObtainStyledAttributes.getColor(5, -16777216);
                }
            }
            w43Var3.f = color;
            w43 w43Var4 = this.i0;
            int color2 = w43Var4.h;
            int i3 = w43Var4.i;
            if (color2 == Integer.MIN_VALUE) {
                if (i3 != Integer.MIN_VALUE) {
                    TypedValue typedValue2 = new TypedValue();
                    if (theme.resolveAttribute(i3, typedValue2, true)) {
                        color2 = typedValue2.data;
                    } else {
                        color2 = typedArrayObtainStyledAttributes.getColor(1, -1);
                    }
                } else {
                    color2 = typedArrayObtainStyledAttributes.getColor(1, -1);
                }
            }
            w43Var4.h = color2;
            w43 w43Var5 = this.i0;
            w43Var5.j = e(w43Var5.j, theme, w43Var5.k, typedArrayObtainStyledAttributes, 6, com.pryshedko.mtisland.R.dimen.mtrl_focus_ring_outer_stroke_width);
            w43 w43Var6 = this.i0;
            w43Var6.l = e(w43Var6.l, theme, w43Var6.m, typedArrayObtainStyledAttributes, 3, com.pryshedko.mtisland.R.dimen.mtrl_focus_ring_inner_stroke_width);
            w43 w43Var7 = this.i0;
            w43Var7.n = e(w43Var7.n, theme, w43Var7.o, typedArrayObtainStyledAttributes, 7, 0);
            w43 w43Var8 = this.i0;
            w43Var8.p = e(w43Var8.p, theme, w43Var8.q, typedArrayObtainStyledAttributes, 4, 0);
            if (Float.isNaN(this.i0.p)) {
                this.i0.p = 0.0f;
            }
            w43 w43Var9 = this.i0;
            w43Var9.r = e(w43Var9.r, theme, w43Var9.s, typedArrayObtainStyledAttributes, 2, com.pryshedko.mtisland.R.dimen.mtrl_focus_ring_inner_stroke_inset);
            w43 w43Var10 = this.i0;
            int i4 = w43Var10.u;
            int[] iArr = hz5.o;
            if (i4 != Integer.MIN_VALUE) {
                w43Var10.t = po6.f(theme.obtainStyledAttributes(i4, iArr), new i(0.0f)).a();
            } else {
                int i5 = w43Var10.v;
                if (i5 == Integer.MIN_VALUE) {
                    i5 = com.pryshedko.mtisland.R.attr.focusRingsShapeAppearance;
                }
                TypedValue typedValueC2 = g58.c(theme, i5);
                if (typedValueC2 != null) {
                    this.i0.t = po6.f(theme.obtainStyledAttributes(typedValueC2.resourceId, iArr), new i(0.0f)).a();
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.U;
        paint.setStyle(style);
        if (Float.isNaN(this.i0.j)) {
            return;
        }
        paint.setStrokeWidth(this.i0.j);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float fMax;
        Drawable drawable;
        int radius;
        super.draw(canvas);
        w43 w43Var = this.i0;
        if (w43Var.c && this.g0) {
            float f = w43Var.p;
            float f2 = w43Var.j / 2.0f;
            float f3 = this.e0;
            float f4 = (f2 * f3) + f;
            float f5 = ((w43Var.l / 2.0f) * f3) + f + w43Var.r;
            Path path = this.Y;
            if (path.isEmpty()) {
                WeakReference weakReference = this.b0;
                if (weakReference == null || weakReference.get() == null) {
                    path = null;
                } else {
                    path = ((cn4) this.b0.get()).c0;
                    if (path.isEmpty()) {
                        path = null;
                    }
                }
            }
            Path path2 = path;
            w43 w43Var2 = this.i0;
            if (path2 != null) {
                b(canvas, path2, f5, w43Var2.l, w43Var2.h);
                w43 w43Var3 = this.i0;
                b(canvas, path2, f4, w43Var3.j, w43Var3.f);
                return;
            }
            if (Float.isNaN(w43Var2.n)) {
                fMax = this.c0;
                if (fMax < 0.0f) {
                    WeakReference weakReference2 = this.b0;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        drawable = getDrawable();
                        if ((drawable instanceof RippleDrawable) || (radius = ((RippleDrawable) drawable).getRadius()) < 0) {
                            fMax = 0.0f;
                        } else {
                            fMax = radius;
                        }
                    } else {
                        cn4 cn4Var = (cn4) this.b0.get();
                        float fB = cn4Var.b(cn4Var.d(), cn4Var.V.a.c(), cn4Var.t0);
                        if (fB >= 0.0f) {
                            fB *= cn4Var.V.i;
                        }
                        if (fB >= 0.0f) {
                            fMax = Math.max(0.0f, fB - (this.i0.j / 2.0f));
                        } else {
                            drawable = getDrawable();
                            if (drawable instanceof RippleDrawable) {
                                fMax = 0.0f;
                            } else {
                                fMax = 0.0f;
                            }
                        }
                    }
                }
            } else {
                fMax = this.i0.n;
            }
            float fMax2 = Math.max(0.0f, fMax - (this.i0.j / 2.0f));
            w43 w43Var4 = this.i0;
            float f6 = w43Var4.l;
            int i = w43Var4.h;
            RectF rectF = this.V;
            a(rectF);
            rectF.inset(f5, f5);
            float f7 = f6 * this.e0;
            Paint paint = this.U;
            paint.setStrokeWidth(f7);
            paint.setColor(i);
            canvas.drawRoundRect(rectF, fMax2, fMax2, paint);
            w43 w43Var5 = this.i0;
            float f8 = w43Var5.j;
            int i2 = w43Var5.f;
            a(rectF);
            rectF.inset(f4, f4);
            paint.setStrokeWidth(f8 * this.e0);
            paint.setColor(i2);
            canvas.drawRoundRect(rectF, fMax, fMax, paint);
        }
    }

    public final void f(no6 no6Var) {
        RectF rectF = this.V;
        a(rectF);
        po6 po6VarB = no6Var.b(k0);
        boolean zH = po6VarB.h(rectF);
        Path path = this.Y;
        if (!zH) {
            this.a0.a(po6VarB, null, 1.0f, rectF, null, path);
            this.c0 = -1.0f;
            return;
        }
        w43 w43Var = this.i0;
        float f = ((w43Var.j / 2.0f) * this.e0) + w43Var.p;
        rectF.inset(f, f);
        this.c0 = po6VarB.e.a(rectF);
        path.reset();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        w43 w43Var = this.i0;
        if (w43Var.a == null) {
            return null;
        }
        w43Var.b = getChangingConfigurations();
        return this.i0;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean hasFocusStateSpecified() {
        try {
            return super.hasFocusStateSpecified() || this.i0.c;
        } catch (NoSuchMethodError unused) {
            return this.i0.c;
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        super.inflate(resources, xmlPullParser, attributeSet, theme);
        int[] iArr = hz5.e;
        TypedArray typedArrayObtainStyledAttributes = theme != null ? theme.obtainStyledAttributes(attributeSet, iArr, 0, 0) : resources.obtainAttributes(attributeSet, iArr);
        this.i0.d = c(typedArrayObtainStyledAttributes, 0);
        if (this.i0.d == Integer.MIN_VALUE && typedArrayObtainStyledAttributes.hasValue(0)) {
            w43 w43Var = this.i0;
            w43Var.c = typedArrayObtainStyledAttributes.getBoolean(0, w43Var.c);
            this.i0.e = true;
        }
        this.i0.g = c(typedArrayObtainStyledAttributes, 5);
        w43 w43Var2 = this.i0;
        if (w43Var2.g == Integer.MIN_VALUE) {
            w43Var2.f = typedArrayObtainStyledAttributes.getColor(5, Integer.MIN_VALUE);
        }
        this.i0.i = c(typedArrayObtainStyledAttributes, 1);
        w43 w43Var3 = this.i0;
        if (w43Var3.i == Integer.MIN_VALUE) {
            w43Var3.h = typedArrayObtainStyledAttributes.getColor(1, Integer.MIN_VALUE);
        }
        this.i0.k = c(typedArrayObtainStyledAttributes, 6);
        w43 w43Var4 = this.i0;
        if (w43Var4.k == Integer.MIN_VALUE) {
            w43Var4.j = typedArrayObtainStyledAttributes.getDimension(6, Float.NaN);
        }
        this.i0.m = c(typedArrayObtainStyledAttributes, 3);
        w43 w43Var5 = this.i0;
        if (w43Var5.m == Integer.MIN_VALUE) {
            w43Var5.l = typedArrayObtainStyledAttributes.getDimension(3, Float.NaN);
        }
        this.i0.m = c(typedArrayObtainStyledAttributes, 3);
        w43 w43Var6 = this.i0;
        if (w43Var6.m == Integer.MIN_VALUE) {
            w43Var6.l = typedArrayObtainStyledAttributes.getDimension(3, Float.NaN);
        }
        this.i0.o = c(typedArrayObtainStyledAttributes, 7);
        w43 w43Var7 = this.i0;
        if (w43Var7.o == Integer.MIN_VALUE) {
            w43Var7.n = typedArrayObtainStyledAttributes.getDimension(7, Float.NaN);
        }
        this.i0.q = c(typedArrayObtainStyledAttributes, 4);
        w43 w43Var8 = this.i0;
        if (w43Var8.q == Integer.MIN_VALUE) {
            w43Var8.p = typedArrayObtainStyledAttributes.getDimension(4, Float.NaN);
        }
        this.i0.s = c(typedArrayObtainStyledAttributes, 2);
        w43 w43Var9 = this.i0;
        if (w43Var9.s == Integer.MIN_VALUE) {
            w43Var9.r = typedArrayObtainStyledAttributes.getDimension(2, Float.NaN);
        }
        this.i0.v = c(typedArrayObtainStyledAttributes, 8);
        this.i0.u = typedArrayObtainStyledAttributes.getType(8) == 1 ? typedArrayObtainStyledAttributes.getResourceId(8, Integer.MIN_VALUE) : Integer.MIN_VALUE;
        typedArrayObtainStyledAttributes.recycle();
        int depth = xmlPullParser.getDepth();
        Drawable drawableCreateFromXmlInner = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || (next == 3 && xmlPullParser.getDepth() <= depth)) {
                break;
            } else if (next == 2) {
                drawableCreateFromXmlInner = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
            }
        }
        if (drawableCreateFromXmlInner != null) {
            setDrawable(drawableCreateFromXmlInner);
            this.i0.a = drawableCreateFromXmlInner.getConstantState();
        } else {
            ColorDrawable colorDrawable = j0;
            setDrawable(colorDrawable);
            this.i0.a = colorDrawable.getConstantState();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isProjected() {
        Drawable drawable = getDrawable();
        return drawable != null && drawable.isProjected();
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return super.isStateful() || this.i0.c;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        ObjectAnimator objectAnimator = this.d0;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.d0 = null;
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        if (!this.h0 && super.mutate() == this) {
            this.i0 = new w43(this.i0);
            Drawable drawable = getDrawable();
            if (drawable != null) {
                this.i0.a = drawable.getConstantState();
            }
            this.h0 = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        float[] cornerRadii;
        float cornerRadius;
        po6 po6Var;
        super.onBoundsChange(rect);
        w43 w43Var = this.i0;
        if (w43Var.c) {
            no6 no6Var = w43Var.t;
            if (no6Var != null) {
                f(no6Var);
                return;
            }
            Drawable drawable = getDrawable();
            int i = 0;
            no6 no6Var2 = null;
            if (drawable instanceof ShapeDrawable) {
                Outline outline = new Outline();
                ((ShapeDrawable) drawable).getOutline(outline);
                if (outline.getRadius() > 0.0f) {
                    u86 u86Var = new u86();
                    u86 u86Var2 = new u86();
                    u86 u86Var3 = new u86();
                    u86 u86Var4 = new u86();
                    cn2 cn2Var = new cn2(i);
                    cn2 cn2Var2 = new cn2(i);
                    cn2 cn2Var3 = new cn2(i);
                    cn2 cn2Var4 = new cn2(i);
                    float radius = outline.getRadius();
                    i iVar = new i(radius);
                    i iVar2 = new i(radius);
                    i iVar3 = new i(radius);
                    i iVar4 = new i(radius);
                    po6Var = new po6();
                    po6Var.a = u86Var;
                    po6Var.b = u86Var2;
                    po6Var.c = u86Var3;
                    po6Var.d = u86Var4;
                    po6Var.e = iVar;
                    po6Var.f = iVar2;
                    po6Var.g = iVar3;
                    po6Var.h = iVar4;
                    po6Var.i = cn2Var;
                    po6Var.j = cn2Var2;
                    po6Var.k = cn2Var3;
                    po6Var.l = cn2Var4;
                    no6Var2 = po6Var;
                }
            } else if (drawable instanceof GradientDrawable) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                try {
                    cornerRadii = gradientDrawable.getCornerRadii();
                } catch (NullPointerException unused) {
                    cornerRadii = null;
                }
                if (cornerRadii != null) {
                    u86 u86Var5 = new u86();
                    u86 u86Var6 = new u86();
                    u86 u86Var7 = new u86();
                    u86 u86Var8 = new u86();
                    cn2 cn2Var5 = new cn2(i);
                    cn2 cn2Var6 = new cn2(i);
                    cn2 cn2Var7 = new cn2(i);
                    cn2 cn2Var8 = new cn2(i);
                    i iVar5 = new i(Math.min(cornerRadii[0], cornerRadii[1]));
                    i iVar6 = new i(Math.min(cornerRadii[2], cornerRadii[3]));
                    i iVar7 = new i(Math.min(cornerRadii[4], cornerRadii[5]));
                    i iVar8 = new i(Math.min(cornerRadii[6], cornerRadii[7]));
                    po6Var = new po6();
                    po6Var.a = u86Var5;
                    po6Var.b = u86Var6;
                    po6Var.c = u86Var7;
                    po6Var.d = u86Var8;
                    po6Var.e = iVar5;
                    po6Var.f = iVar6;
                    po6Var.g = iVar7;
                    po6Var.h = iVar8;
                    po6Var.i = cn2Var5;
                    po6Var.j = cn2Var6;
                    po6Var.k = cn2Var7;
                    po6Var.l = cn2Var8;
                    no6Var2 = po6Var;
                } else {
                    try {
                        cornerRadius = gradientDrawable.getCornerRadius();
                    } catch (NullPointerException unused2) {
                        cornerRadius = -1.0f;
                    }
                    if (cornerRadius > 0.0f) {
                        u86 u86Var9 = new u86();
                        u86 u86Var10 = new u86();
                        u86 u86Var11 = new u86();
                        u86 u86Var12 = new u86();
                        cn2 cn2Var9 = new cn2(i);
                        cn2 cn2Var10 = new cn2(i);
                        cn2 cn2Var11 = new cn2(i);
                        cn2 cn2Var12 = new cn2(i);
                        i iVar9 = new i(cornerRadius);
                        i iVar10 = new i(cornerRadius);
                        i iVar11 = new i(cornerRadius);
                        i iVar12 = new i(cornerRadius);
                        po6 po6Var2 = new po6();
                        po6Var2.a = u86Var9;
                        po6Var2.b = u86Var10;
                        po6Var2.c = u86Var11;
                        po6Var2.d = u86Var12;
                        po6Var2.e = iVar9;
                        po6Var2.f = iVar10;
                        po6Var2.g = iVar11;
                        po6Var2.h = iVar12;
                        po6Var2.i = cn2Var9;
                        po6Var2.j = cn2Var10;
                        po6Var2.k = cn2Var11;
                        po6Var2.l = cn2Var12;
                        no6Var2 = po6Var2;
                    }
                }
            }
            if (no6Var2 != null) {
                f(no6Var2);
            } else {
                this.c0 = -1.0f;
                this.Y.reset();
            }
        }
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        w43 w43Var = this.i0;
        if (!w43Var.c) {
            this.g0 = false;
            return super.onStateChange(iArr);
        }
        boolean zStateSetMatches = StateSet.stateSetMatches(w43Var.x, iArr);
        boolean z = this.g0 != zStateSetMatches;
        this.g0 = zStateSetMatches;
        if (z && iArr.length > 0 && !this.f0) {
            ObjectAnimator objectAnimator = this.d0;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                this.d0 = null;
            }
            if (zStateSetMatches) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, m0, 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.setInterpolator(l0);
                objectAnimatorOfFloat.addListener(new y2(2, this));
                this.d0 = objectAnimatorOfFloat;
                objectAnimatorOfFloat.start();
            } else {
                this.e0 = 1.0f;
            }
        }
        this.f0 = iArr.length == 0;
        return super.onStateChange(iArr) || z;
    }

    public FocusRingDrawable(Context context, Drawable drawable) {
        super(drawable);
        this.U = new Paint(1);
        this.V = new RectF();
        this.W = new Rect();
        this.X = new Path();
        this.Y = new Path();
        this.Z = new Matrix();
        this.a0 = ro6.b();
        this.c0 = -1.0f;
        this.e0 = 1.0f;
        this.g0 = false;
        this.h0 = false;
        w43 w43Var = new w43(null);
        this.i0 = w43Var;
        if (drawable != null) {
            w43Var.a = drawable.getConstantState();
        }
        d(context.getTheme());
    }

    public FocusRingDrawable() {
        super(null);
        this.U = new Paint(1);
        this.V = new RectF();
        this.W = new Rect();
        this.X = new Path();
        this.Y = new Path();
        this.Z = new Matrix();
        this.a0 = ro6.b();
        this.c0 = -1.0f;
        this.e0 = 1.0f;
        this.g0 = false;
        this.h0 = false;
        this.i0 = new w43(null);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
