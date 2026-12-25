package defpackage;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a6a {
    public static kt3 a;
    public static kt3 b;

    public static final Bitmap a(ContentResolver contentResolver, Uri uri, final int i, final boolean z) {
        Object g66Var;
        try {
            g66Var = ImageDecoder.decodeBitmap(ImageDecoder.createSource(contentResolver, uri), new ImageDecoder.OnHeaderDecodedListener() { // from class: l40
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    imageDecoder.getClass();
                    imageInfo.getClass();
                    source.getClass();
                    int width = imageInfo.getSize().getWidth();
                    int height = imageInfo.getSize().getHeight();
                    float fMax = i / Math.max(width, height);
                    if (fMax < 1.0f) {
                        int i2 = ln4.i(width * fMax);
                        if (i2 < 1) {
                            i2 = 1;
                        }
                        int i3 = ln4.i(height * fMax);
                        if (i3 < 1) {
                            i3 = 1;
                        }
                        imageDecoder.setTargetSize(i2, i3);
                    }
                    if (z) {
                        imageDecoder.setAllocator(1);
                    }
                }
            });
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        Throwable thA = j66.a(g66Var);
        if (thA != null) {
            Log.w("BitmapLimits", "Can't decode " + uri + ": " + thA.getClass().getSimpleName() + ": " + thA.getMessage());
        }
        if (g66Var instanceof g66) {
            g66Var = null;
        }
        return (Bitmap) g66Var;
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Rounded.InsertDriveFile", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(6.0f, 2.0f);
        bj5VarI.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5VarI.h(4.0f, 20.0f);
        bj5VarI.e(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
        bj5VarI.h(18.0f, 22.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.h(20.0f, 8.83f);
        bj5VarI.e(0.0f, -0.53f, -0.21f, -1.04f, -0.59f, -1.41f);
        bj5VarI.i(-4.83f, -4.83f);
        bj5VarI.e(-0.37f, -0.38f, -0.88f, -0.59f, -1.41f, -0.59f);
        hi0.z(bj5VarI, 6.0f, 2.0f, 13.0f, 8.0f);
        bj5VarI.h(13.0f, 3.5f);
        bj5VarI.h(18.5f, 9.0f);
        bj5VarI.h(14.0f, 9.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.StopCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.e(0.0f, 5.52f, 4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.d(22.0f, 6.48f, 17.52f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(15.0f, 16.0f);
        bj5VarI.f(9.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.n(9.0f);
        bj5VarI.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarI.g(6.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarI.o(6.0f);
        bj5VarI.d(16.0f, 15.55f, 15.55f, 16.0f, 15.0f, 16.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final Bitmap d(Drawable drawable, int i, int i2) {
        Object g66Var;
        try {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            Integer numValueOf = Integer.valueOf(intrinsicWidth);
            if (intrinsicWidth <= 0) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : i2;
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Integer numValueOf2 = Integer.valueOf(intrinsicHeight);
            if (intrinsicHeight <= 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                i2 = numValueOf2.intValue();
            }
            float fMax = i / Math.max(iIntValue, i2);
            if (fMax > 1.0f) {
                fMax = 1.0f;
            }
            int i3 = ln4.i(iIntValue * fMax);
            int i4 = 1;
            if (i3 < 1) {
                i3 = 1;
            }
            int i5 = ln4.i(i2 * fMax);
            if (i5 >= 1) {
                i4 = i5;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, i3, i4);
            drawable.draw(canvas);
            g66Var = bitmapCreateBitmap;
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        return (Bitmap) (g66Var instanceof g66 ? null : g66Var);
    }
}
