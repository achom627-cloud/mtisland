package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oq3 {
    public final String a;
    public final String b;
    public final Drawable c;
    public final Drawable d;
    public final boolean e;
    public final int f;

    public oq3(String str, String str2, Drawable drawable, Drawable drawable2, boolean z, int i) {
        this.a = str;
        this.b = str2;
        this.c = drawable;
        this.d = drawable2;
        this.e = z;
        this.f = i;
    }

    public static oq3 a(oq3 oq3Var, boolean z) {
        String str = oq3Var.a;
        String str2 = oq3Var.b;
        Drawable drawable = oq3Var.c;
        Drawable drawable2 = oq3Var.d;
        oq3Var.getClass();
        int i = oq3Var.f;
        oq3Var.getClass();
        return new oq3(str, str2, drawable, drawable2, z, i);
    }

    public final Bitmap b(int i) {
        Bitmap bitmapC;
        int iH = ln4.h(1.3d) * i;
        Drawable drawable = this.c;
        Bitmap bitmapC2 = null;
        if (!(drawable instanceof AdaptiveIconDrawable)) {
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.getClass();
            Bitmap bitmapL = xq7.l(drawableMutate);
            bitmapC2 = bitmapL != null ? xq7.C(bitmapL, iH) : null;
            bitmapC2.getClass();
            return bitmapC2;
        }
        try {
            Drawable foreground = ((AdaptiveIconDrawable) drawable).getForeground();
            foreground.getClass();
            Bitmap bitmapC3 = gf9.c(foreground, 0, 0, 7);
            float f = gn1.a;
            bitmapC = xq7.C(bitmapC3, ln4.i(i * 1.2f));
        } catch (Exception unused) {
            bitmapC = null;
        }
        try {
            Drawable background = ((AdaptiveIconDrawable) drawable).getBackground();
            background.getClass();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iH, iH, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            background.setBounds(0, 0, iH, iH);
            background.draw(canvas);
            bitmapC2 = bitmapCreateBitmap;
        } catch (Exception unused2) {
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap2.getClass();
        if (bitmapC != null) {
            int density = bitmapC.getDensity();
            bitmapCreateBitmap2.setDensity(density);
            if (bitmapC2 != null) {
                bitmapC2.setDensity(density);
            }
        }
        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
        if (bitmapC2 != null) {
            canvas2.drawBitmap(bitmapC2, (i - bitmapC2.getWidth()) / 2.0f, (i - bitmapC2.getHeight()) / 2.0f, new Paint());
        }
        if (bitmapC != null) {
            canvas2.drawBitmap(bitmapC, (i - bitmapC.getWidth()) / 2.0f, (i - bitmapC.getHeight()) / 2.0f, new Paint());
        }
        return bitmapCreateBitmap2;
    }

    public final Bitmap c(int i) {
        Drawable drawable = this.d;
        if (drawable == null) {
            return null;
        }
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.getClass();
        float f = i * 1.5f;
        return gf9.c(drawableMutate, ln4.i(f), ln4.i(f), 4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oq3)) {
            return false;
        }
        oq3 oq3Var = (oq3) obj;
        return this.a.equals(oq3Var.a) && this.b.equals(oq3Var.b) && this.c.equals(oq3Var.c) && oz3.d(this.d, oq3Var.d) && this.e == oq3Var.e && this.f == oq3Var.f;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + kq5.f(this.a.hashCode() * 31, 31, this.b)) * 31;
        Drawable drawable = this.d;
        return Integer.hashCode(this.f) + kq5.g((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 961, 31, this.e);
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("IconDrawableWrapper(name=", this.a, ", packageName=", this.b, ", icon=");
        sbO.append(this.c);
        sbO.append(", monochromeIcon=");
        sbO.append(this.d);
        sbO.append(", iconImageBitmap=null, isSelected=");
        sbO.append(this.e);
        sbO.append(", category=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }
}
