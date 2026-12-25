package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xr7 extends or7 {
    public static final PorterDuff.Mode d0 = PorterDuff.Mode.SRC_IN;
    public vr7 V;
    public PorterDuffColorFilter W;
    public ColorFilter X;
    public boolean Y;
    public boolean Z;
    public final float[] a0;
    public final Matrix b0;
    public final Rect c0;

    public xr7() {
        this.Z = true;
        this.a0 = new float[9];
        this.b0 = new Matrix();
        this.c0 = new Rect();
        vr7 vr7Var = new vr7();
        vr7Var.c = null;
        vr7Var.d = d0;
        vr7Var.b = new ur7();
        this.V = vr7Var;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.U;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.c0;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.X;
        if (colorFilter == null) {
            colorFilter = this.W;
        }
        Matrix matrix = this.b0;
        canvas.getMatrix(matrix);
        float[] fArr = this.a0;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        vr7 vr7Var = this.V;
        Bitmap bitmap = vr7Var.f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != vr7Var.f.getHeight()) {
            vr7Var.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            vr7Var.k = true;
        }
        boolean z = this.Z;
        vr7 vr7Var2 = this.V;
        if (!z) {
            vr7Var2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(vr7Var2.f);
            ur7 ur7Var = vr7Var2.b;
            ur7Var.a(ur7Var.g, ur7.p, canvas2, iMin, iMin2);
        } else if (vr7Var2.k || vr7Var2.g != vr7Var2.c || vr7Var2.h != vr7Var2.d || vr7Var2.j != vr7Var2.e || vr7Var2.i != vr7Var2.b.getRootAlpha()) {
            vr7 vr7Var3 = this.V;
            vr7Var3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(vr7Var3.f);
            ur7 ur7Var2 = vr7Var3.b;
            ur7Var2.a(ur7Var2.g, ur7.p, canvas3, iMin, iMin2);
            vr7 vr7Var4 = this.V;
            vr7Var4.g = vr7Var4.c;
            vr7Var4.h = vr7Var4.d;
            vr7Var4.i = vr7Var4.b.getRootAlpha();
            vr7Var4.j = vr7Var4.e;
            vr7Var4.k = false;
        }
        vr7 vr7Var5 = this.V;
        if (vr7Var5.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (vr7Var5.l == null) {
                Paint paint2 = new Paint();
                vr7Var5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            vr7Var5.l.setAlpha(vr7Var5.b.getRootAlpha());
            vr7Var5.l.setColorFilter(colorFilter);
            paint = vr7Var5.l;
        }
        canvas.drawBitmap(vr7Var5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.U;
        return drawable != null ? drawable.getAlpha() : this.V.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.U;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.V.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.U;
        return drawable != null ? drawable.getColorFilter() : this.X;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.U != null) {
            return new wr7(this.U.getConstantState());
        }
        this.V.a = getChangingConfigurations();
        return this.V;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.U;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.V.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.U;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.V.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.U;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i;
        int i2;
        int i3;
        int i4;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        vr7 vr7Var = this.V;
        vr7Var.b = new ur7();
        TypedArray typedArrayD = z48.d(resources, theme, attributeSet, zw3.c);
        vr7 vr7Var2 = this.V;
        ur7 ur7Var = vr7Var2.b;
        int i5 = !z48.c(xmlPullParser, "tintMode") ? -1 : typedArrayD.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i6 = 3;
        if (i5 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i5 != 5) {
            if (i5 != 9) {
                switch (i5) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        vr7Var2.d = mode;
        ColorStateList colorStateListA = z48.a(typedArrayD, xmlPullParser, theme);
        if (colorStateListA != null) {
            vr7Var2.c = colorStateListA;
        }
        boolean z = vr7Var2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = typedArrayD.getBoolean(5, z);
        }
        vr7Var2.e = z;
        float f = ur7Var.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayD.getFloat(7, f);
        }
        ur7Var.j = f;
        float f2 = ur7Var.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = typedArrayD.getFloat(8, f2);
        }
        ur7Var.k = f2;
        if (ur7Var.j <= 0.0f) {
            throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        ur7Var.h = typedArrayD.getDimension(3, ur7Var.h);
        int i7 = 2;
        float dimension = typedArrayD.getDimension(2, ur7Var.i);
        ur7Var.i = dimension;
        if (ur7Var.h <= 0.0f) {
            throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = ur7Var.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = typedArrayD.getFloat(4, alpha);
        }
        ur7Var.setAlpha(alpha);
        String string = typedArrayD.getString(0);
        if (string != null) {
            ur7Var.m = string;
            ur7Var.o.put(string, ur7Var);
        }
        typedArrayD.recycle();
        vr7Var.a = getChangingConfigurations();
        int i8 = 1;
        vr7Var.k = true;
        vr7 vr7Var3 = this.V;
        ur7 ur7Var2 = vr7Var3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        rr7 rr7Var = ur7Var2.g;
        ys ysVar = ur7Var2.o;
        arrayDeque.push(rr7Var);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i8 && (xmlPullParser.getDepth() >= depth || eventType != i6)) {
            if (eventType == i7) {
                String name = xmlPullParser.getName();
                rr7 rr7Var2 = (rr7) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    qr7 qr7Var = new qr7();
                    qr7Var.e = 0.0f;
                    qr7Var.g = 1.0f;
                    qr7Var.h = 1.0f;
                    qr7Var.i = 0.0f;
                    qr7Var.j = 1.0f;
                    qr7Var.k = 0.0f;
                    Paint.Cap cap2 = Paint.Cap.BUTT;
                    qr7Var.l = cap2;
                    Paint.Join join2 = Paint.Join.MITER;
                    qr7Var.m = join2;
                    qr7Var.n = 4.0f;
                    TypedArray typedArrayD2 = z48.d(resources, theme, attributeSet, zw3.e);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = typedArrayD2.getString(0);
                        if (string2 != null) {
                            qr7Var.b = string2;
                        }
                        String string3 = typedArrayD2.getString(2);
                        if (string3 != null) {
                            qr7Var.a = f99.b(string3);
                        }
                        qr7Var.f = z48.b(typedArrayD2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = qr7Var.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = typedArrayD2.getFloat(12, f3);
                        }
                        qr7Var.h = f3;
                        int i9 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayD2.getInt(8, -1) : -1;
                        Paint.Cap cap3 = qr7Var.l;
                        if (i9 == 0) {
                            cap = cap2;
                        } else if (i9 != 1) {
                            cap = i9 != 2 ? cap3 : Paint.Cap.SQUARE;
                        } else {
                            cap = Paint.Cap.ROUND;
                        }
                        qr7Var.l = cap;
                        int i10 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayD2.getInt(9, -1) : -1;
                        Paint.Join join3 = qr7Var.m;
                        if (i10 == 0) {
                            join = join2;
                        } else if (i10 != 1) {
                            join = i10 != 2 ? join3 : Paint.Join.BEVEL;
                        } else {
                            join = Paint.Join.ROUND;
                        }
                        qr7Var.m = join;
                        float f4 = qr7Var.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = typedArrayD2.getFloat(10, f4);
                        }
                        qr7Var.n = f4;
                        qr7Var.d = z48.b(typedArrayD2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = qr7Var.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = typedArrayD2.getFloat(11, f5);
                        }
                        qr7Var.g = f5;
                        float f6 = qr7Var.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = typedArrayD2.getFloat(4, f6);
                        }
                        qr7Var.e = f6;
                        float f7 = qr7Var.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = typedArrayD2.getFloat(6, f7);
                        }
                        qr7Var.j = f7;
                        float f8 = qr7Var.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = typedArrayD2.getFloat(7, f8);
                        }
                        qr7Var.k = f8;
                        float f9 = qr7Var.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = typedArrayD2.getFloat(5, f9);
                        }
                        qr7Var.i = f9;
                        int i11 = qr7Var.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i11 = typedArrayD2.getInt(13, i11);
                        }
                        qr7Var.c = i11;
                    }
                    typedArrayD2.recycle();
                    rr7Var2.b.add(qr7Var);
                    if (qr7Var.getPathName() != null) {
                        ysVar.put(qr7Var.getPathName(), qr7Var);
                    }
                    vr7Var3.a = vr7Var3.a;
                    i4 = 1;
                    z2 = false;
                } else {
                    if ("clip-path".equals(name)) {
                        pr7 pr7Var = new pr7();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            TypedArray typedArrayD3 = z48.d(resources, theme, attributeSet, zw3.f);
                            String string4 = typedArrayD3.getString(0);
                            if (string4 != null) {
                                pr7Var.b = string4;
                            }
                            String string5 = typedArrayD3.getString(1);
                            if (string5 != null) {
                                pr7Var.a = f99.b(string5);
                            }
                            pr7Var.c = !z48.c(xmlPullParser, "fillType") ? 0 : typedArrayD3.getInt(2, 0);
                            typedArrayD3.recycle();
                        }
                        rr7Var2.b.add(pr7Var);
                        if (pr7Var.getPathName() != null) {
                            ysVar.put(pr7Var.getPathName(), pr7Var);
                        }
                        vr7Var3.a = vr7Var3.a;
                    } else if ("group".equals(name)) {
                        rr7 rr7Var3 = new rr7();
                        TypedArray typedArrayD4 = z48.d(resources, theme, attributeSet, zw3.d);
                        float f10 = rr7Var3.c;
                        if (z48.c(xmlPullParser, "rotation")) {
                            f10 = typedArrayD4.getFloat(5, f10);
                        }
                        rr7Var3.c = f10;
                        i4 = 1;
                        rr7Var3.d = typedArrayD4.getFloat(1, rr7Var3.d);
                        rr7Var3.e = typedArrayD4.getFloat(2, rr7Var3.e);
                        float f11 = rr7Var3.f;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                            f11 = typedArrayD4.getFloat(3, f11);
                        }
                        rr7Var3.f = f11;
                        float f12 = rr7Var3.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                            f12 = typedArrayD4.getFloat(4, f12);
                        }
                        rr7Var3.g = f12;
                        float f13 = rr7Var3.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                            f13 = typedArrayD4.getFloat(6, f13);
                        }
                        rr7Var3.h = f13;
                        float f14 = rr7Var3.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                            f14 = typedArrayD4.getFloat(7, f14);
                        }
                        rr7Var3.i = f14;
                        String string6 = typedArrayD4.getString(0);
                        if (string6 != null) {
                            rr7Var3.k = string6;
                        }
                        rr7Var3.c();
                        typedArrayD4.recycle();
                        rr7Var2.b.add(rr7Var3);
                        arrayDeque.push(rr7Var3);
                        if (rr7Var3.getGroupName() != null) {
                            ysVar.put(rr7Var3.getGroupName(), rr7Var3);
                        }
                        vr7Var3.a = vr7Var3.a;
                    }
                    i4 = 1;
                }
                i3 = i4;
                i2 = 3;
            } else {
                i = depth;
                i2 = i6;
                i3 = 1;
                if (eventType == i2 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i6 = i2;
            i8 = i3;
            depth = i;
            i7 = 2;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.W = a(vr7Var.c, vr7Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.U;
        return drawable != null ? drawable.isAutoMirrored() : this.V.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.U;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        vr7 vr7Var = this.V;
        if (vr7Var == null) {
            return false;
        }
        ur7 ur7Var = vr7Var.b;
        if (ur7Var.n == null) {
            ur7Var.n = Boolean.valueOf(ur7Var.g.a());
        }
        if (ur7Var.n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.V.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.Y && super.mutate() == this) {
            vr7 vr7Var = this.V;
            vr7 vr7Var2 = new vr7();
            vr7Var2.c = null;
            vr7Var2.d = d0;
            if (vr7Var != null) {
                vr7Var2.a = vr7Var.a;
                ur7 ur7Var = new ur7(vr7Var.b);
                vr7Var2.b = ur7Var;
                if (vr7Var.b.e != null) {
                    ur7Var.e = new Paint(vr7Var.b.e);
                }
                if (vr7Var.b.d != null) {
                    vr7Var2.b.d = new Paint(vr7Var.b.d);
                }
                vr7Var2.c = vr7Var.c;
                vr7Var2.d = vr7Var.d;
                vr7Var2.e = vr7Var.e;
            }
            this.V = vr7Var2;
            this.Y = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.U;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        vr7 vr7Var = this.V;
        ColorStateList colorStateList = vr7Var.c;
        if (colorStateList == null || (mode = vr7Var.d) == null) {
            z = false;
        } else {
            this.W = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        ur7 ur7Var = vr7Var.b;
        if (ur7Var.n == null) {
            ur7Var.n = Boolean.valueOf(ur7Var.g.a());
        }
        if (ur7Var.n.booleanValue()) {
            boolean zB = vr7Var.b.g.b(iArr);
            vr7Var.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.V.b.getRootAlpha() != i) {
            this.V.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.V.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.X = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        vr7 vr7Var = this.V;
        if (vr7Var.c != colorStateList) {
            vr7Var.c = colorStateList;
            this.W = a(colorStateList, vr7Var.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        vr7 vr7Var = this.V;
        if (vr7Var.d != mode) {
            vr7Var.d = mode;
            this.W = a(vr7Var.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.U;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public xr7(vr7 vr7Var) {
        this.Z = true;
        this.a0 = new float[9];
        this.b0 = new Matrix();
        this.c0 = new Rect();
        this.V = vr7Var;
        this.W = a(vr7Var.c, vr7Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.U;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
