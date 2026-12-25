package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ms3 extends a10 {
    public final n54 C;
    public final Rect D;
    public final Rect E;
    public final RectF F;
    public final yi4 G;
    public er7 H;
    public er7 I;
    public final jk2 J;
    public o95 K;
    public ts8 L;

    public ms3(ti4 ti4Var, w54 w54Var) {
        super(ti4Var, w54Var);
        this.C = new n54(3, 0);
        this.D = new Rect();
        this.E = new Rect();
        this.F = new RectF();
        String str = w54Var.g;
        ji4 ji4Var = ti4Var.U;
        this.G = ji4Var == null ? null : (yi4) ((HashMap) ji4Var.c()).get(str);
        kf1 kf1Var = this.p.x;
        if (kf1Var != null) {
            this.J = new jk2(this, this, kf1Var);
        }
    }

    @Override // defpackage.a10, defpackage.xj2
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Bitmap bitmapR;
        super.a(rectF, matrix, z);
        yi4 yi4Var = this.G;
        if (yi4Var != null) {
            int i = yi4Var.b;
            int i2 = yi4Var.a;
            float fB = pq7.b();
            if (this.o.c0 || (bitmapR = r()) == null) {
                rectF.set(0.0f, 0.0f, i2 * fB, i * fB);
            } else {
                rectF.set(0.0f, 0.0f, bitmapR.getWidth() * fB, bitmapR.getHeight() * fB);
            }
            this.n.mapRect(rectF);
        }
    }

    @Override // defpackage.a10, defpackage.e44
    public final void f(p00 p00Var, Object obj) {
        super.f(p00Var, obj);
        if (obj == bj4.I) {
            if (p00Var == null) {
                this.H = null;
                return;
            } else {
                this.H = new er7(p00Var, null);
                return;
            }
        }
        if (obj == bj4.L) {
            if (p00Var == null) {
                this.I = null;
                return;
            } else {
                this.I = new er7(p00Var, null);
                return;
            }
        }
        jk2 jk2Var = this.J;
        if (obj == 5 && jk2Var != null) {
            jk2Var.c.j(p00Var);
            return;
        }
        if (obj == bj4.E && jk2Var != null) {
            jk2Var.c(p00Var);
            return;
        }
        if (obj == bj4.F && jk2Var != null) {
            jk2Var.e.j(p00Var);
            return;
        }
        if (obj == bj4.G && jk2Var != null) {
            jk2Var.f.j(p00Var);
        } else {
            if (obj != bj4.H || jk2Var == null) {
                return;
            }
            jk2Var.g.j(p00Var);
        }
    }

    @Override // defpackage.a10
    public final void j(Canvas canvas, Matrix matrix, int i, gk2 gk2Var) {
        yi4 yi4Var;
        Bitmap bitmapR = r();
        if (bitmapR == null || bitmapR.isRecycled() || (yi4Var = this.G) == null) {
            return;
        }
        float fB = pq7.b();
        n54 n54Var = this.C;
        n54Var.setAlpha(i);
        er7 er7Var = this.H;
        if (er7Var != null) {
            n54Var.setColorFilter((ColorFilter) er7Var.e());
        }
        jk2 jk2Var = this.J;
        if (jk2Var != null) {
            gk2Var = jk2Var.a(matrix, i);
        }
        int width = bitmapR.getWidth();
        int height = bitmapR.getHeight();
        Rect rect = this.D;
        rect.set(0, 0, width, height);
        boolean z = this.o.c0;
        Rect rect2 = this.E;
        if (z) {
            rect2.set(0, 0, (int) (yi4Var.a * fB), (int) (yi4Var.b * fB));
        } else {
            rect2.set(0, 0, (int) (bitmapR.getWidth() * fB), (int) (bitmapR.getHeight() * fB));
        }
        boolean z2 = gk2Var != null;
        if (z2) {
            if (this.K == null) {
                this.K = new o95();
            }
            if (this.L == null) {
                this.L = new ts8(6, (byte) 0);
            }
            ts8 ts8Var = this.L;
            ts8Var.b = 255;
            ts8Var.c = null;
            gk2Var.getClass();
            gk2 gk2Var2 = new gk2(gk2Var);
            ts8Var.c = gk2Var2;
            gk2Var2.b(i);
            float f = rect2.left;
            float f2 = rect2.top;
            float f3 = rect2.right;
            float f4 = rect2.bottom;
            RectF rectF = this.F;
            rectF.set(f, f2, f3, f4);
            matrix.mapRect(rectF);
            canvas = this.K.e(canvas, rectF, this.L);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapR, rect, rect2, n54Var);
        if (z2) {
            this.K.c();
            if (this.K.c == 4) {
                return;
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    public final Bitmap r() {
        Bitmap bitmap;
        Bitmap bitmap2;
        er7 er7Var = this.I;
        if (er7Var != null && (bitmap2 = (Bitmap) er7Var.e()) != null) {
            return bitmap2;
        }
        String str = this.p.g;
        ti4 ti4Var = this.o;
        ic1 ic1Var = ti4Var.Y;
        if (ic1Var != null) {
            Context contextH = ti4Var.h();
            Context context = (Context) ic1Var.V;
            if (contextH != null) {
                if (context instanceof Application) {
                    contextH = contextH.getApplicationContext();
                }
                if (contextH != context) {
                    ti4Var.Y = null;
                }
            } else if (context != null) {
                ti4Var.Y = null;
            }
        }
        if (ti4Var.Y == null) {
            ti4Var.Y = new ic1(ti4Var.getCallback(), ti4Var.U.c());
        }
        ic1 ic1Var2 = ti4Var.Y;
        if (ic1Var2 != null) {
            String str2 = (String) ic1Var2.W;
            yi4 yi4Var = (yi4) ((Map) ic1Var2.X).get(str);
            if (yi4Var == null) {
                bitmap = null;
            } else {
                int i = yi4Var.b;
                int i2 = yi4Var.a;
                bitmap = yi4Var.f;
                if (bitmap == null) {
                    Context context2 = (Context) ic1Var2.V;
                    if (context2 == null) {
                        bitmap = null;
                    } else {
                        String str3 = yi4Var.d;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = true;
                        options.inDensity = 160;
                        if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
                            try {
                                if (TextUtils.isEmpty(str2)) {
                                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                                }
                                try {
                                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context2.getAssets().open(str2 + str3), null, options);
                                    if (bitmapDecodeStream == null) {
                                        dg4.a("Decoded image `" + str + "` is null.");
                                        bitmap = null;
                                    } else {
                                        Matrix matrix = pq7.a;
                                        if (bitmapDecodeStream.getWidth() == i2 && bitmapDecodeStream.getHeight() == i) {
                                            bitmap = bitmapDecodeStream;
                                        } else {
                                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeStream, i2, i, true);
                                            bitmapDecodeStream.recycle();
                                            bitmap = bitmapCreateScaledBitmap;
                                        }
                                        synchronized (ic1.a0) {
                                            ((yi4) ((Map) ic1Var2.X).get(str)).f = bitmap;
                                        }
                                    }
                                } catch (IllegalArgumentException e) {
                                    String strO = kq5.o("Unable to decode image `", str, "`.");
                                    dg4.a.getClass();
                                    HashSet hashSet = bg4.a;
                                    if (!hashSet.contains(strO)) {
                                        Log.w("LOTTIE", strO, e);
                                        hashSet.add(strO);
                                    }
                                }
                            } catch (IOException e2) {
                                dg4.a.getClass();
                                HashSet hashSet2 = bg4.a;
                                if (!hashSet2.contains("Unable to open asset.")) {
                                    Log.w("LOTTIE", "Unable to open asset.", e2);
                                    hashSet2.add("Unable to open asset.");
                                }
                            }
                        } else {
                            try {
                                byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                                try {
                                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                    if (bitmapDecodeByteArray == null) {
                                        dg4.a("Decoded image `" + str + "` is null.");
                                        bitmap = null;
                                    } else {
                                        Matrix matrix2 = pq7.a;
                                        if (bitmapDecodeByteArray.getWidth() == i2 && bitmapDecodeByteArray.getHeight() == i) {
                                            bitmap = bitmapDecodeByteArray;
                                        } else {
                                            Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeByteArray, i2, i, true);
                                            bitmapDecodeByteArray.recycle();
                                            bitmap = bitmapCreateScaledBitmap2;
                                        }
                                        synchronized (ic1.a0) {
                                            ((yi4) ((Map) ic1Var2.X).get(str)).f = bitmap;
                                        }
                                    }
                                } catch (IllegalArgumentException e3) {
                                    String strO2 = kq5.o("Unable to decode image `", str, "`.");
                                    dg4.a.getClass();
                                    HashSet hashSet3 = bg4.a;
                                    if (!hashSet3.contains(strO2)) {
                                        Log.w("LOTTIE", strO2, e3);
                                        hashSet3.add(strO2);
                                    }
                                }
                            } catch (IllegalArgumentException e4) {
                                dg4.a.getClass();
                                HashSet hashSet4 = bg4.a;
                                if (!hashSet4.contains("data URL did not have correct base64 format.")) {
                                    Log.w("LOTTIE", "data URL did not have correct base64 format.", e4);
                                    hashSet4.add("data URL did not have correct base64 format.");
                                }
                            }
                        }
                    }
                }
            }
        } else {
            bitmap = null;
        }
        if (bitmap != null) {
            return bitmap;
        }
        yi4 yi4Var2 = this.G;
        if (yi4Var2 != null) {
            return yi4Var2.f;
        }
        return null;
    }
}
