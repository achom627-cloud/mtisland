package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bu5 extends FrameLayout {
    public yt5 U;
    public cu5 V;
    public final gd6 W;
    public final wt5 a0;
    public boolean b0;
    public final ox4 c0;
    public final AtomicReference d0;
    public final du5 e0;
    public mi0 f0;
    public final am1 g0;
    public final xt5 h0;
    public final zm4 i0;

    /* JADX WARN: Type inference failed for: r0v6, types: [xt5] */
    public bu5(Context context) {
        super(context, null, 0, 0);
        this.U = yt5.V;
        wt5 wt5Var = new wt5();
        wt5Var.h = zt5.V;
        this.a0 = wt5Var;
        this.b0 = true;
        this.c0 = new ox4(au5.U);
        this.d0 = new AtomicReference();
        this.e0 = new du5(wt5Var);
        this.g0 = new am1(2, this);
        this.h0 = new View.OnLayoutChangeListener() { // from class: xt5
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
                    return;
                }
                bu5 bu5Var = this.a;
                bu5Var.a();
                saa.a();
                bu5Var.getViewPort();
            }
        };
        this.i0 = new zm4(this);
        saa.a();
        Resources.Theme theme = context.getTheme();
        int[] iArr = dz5.a;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(null, iArr, 0, 0);
        WeakHashMap weakHashMap = vt7.a;
        tt7.b(this, context, iArr, null, typedArrayObtainStyledAttributes, 0, 0);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(1, wt5Var.h.U);
            for (zt5 zt5Var : zt5.values()) {
                if (zt5Var.U == integer) {
                    setScaleType(zt5Var);
                    int integer2 = typedArrayObtainStyledAttributes.getInteger(0, 0);
                    for (yt5 yt5Var : yt5.values()) {
                        if (yt5Var.U == integer2) {
                            setImplementationMode(yt5Var);
                            typedArrayObtainStyledAttributes.recycle();
                            new z09(context, new e83());
                            if (getBackground() == null) {
                                setBackgroundColor(getContext().getColor(R.color.black));
                            }
                            gd6 gd6Var = new gd6(context, null, 0, 0);
                            gd6Var.setBackgroundColor(-1);
                            gd6Var.setAlpha(0.0f);
                            gd6Var.setElevation(Float.MAX_VALUE);
                            this.W = gd6Var;
                            gd6Var.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Unknown implementation mode id " + integer2);
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + integer);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static boolean b(t57 t57Var, yt5 yt5Var) {
        boolean zEquals = t57Var.d.m().j().equals("androidx.camera.camera2.legacy");
        boolean z = (wc2.a.b(SurfaceViewStretchedQuirk.class) == null && wc2.a.b(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (!zEquals && !z) {
            int iOrdinal = yt5Var.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal != 1) {
                e83.y(yt5Var, "Invalid implementation mode: ");
                return false;
            }
        }
        return true;
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getSystemService("display");
    }

    private cs3 getScreenFlashInternal() {
        return this.W.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    e83.x(getScaleType(), "Unexpected scale type: ");
                    return 0;
                }
            }
        }
        return i;
    }

    private void setScreenFlashUiInfo(cs3 cs3Var) {
        cba.b("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public final void a() {
        Rect rect;
        Display defaultDisplay;
        mi0 mi0Var;
        saa.a();
        if (this.V != null) {
            if (this.b0 && (defaultDisplay = getDefaultDisplay()) != null && (mi0Var = this.f0) != null) {
                wt5 wt5Var = this.a0;
                int iK = mi0Var.k(defaultDisplay.getRotation());
                int rotation = defaultDisplay.getRotation();
                if (wt5Var.g) {
                    wt5Var.c = iK;
                    wt5Var.e = rotation;
                }
            }
            this.V.f();
        }
        du5 du5Var = this.e0;
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        du5Var.getClass();
        saa.a();
        synchronized (du5Var) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = du5Var.b) != null) {
                    du5Var.a.a(size, layoutDirection, rect);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Bitmap getBitmap() {
        saa.a();
        cu5 cu5Var = this.V;
        if (cu5Var == null) {
            return null;
        }
        FrameLayout frameLayout = cu5Var.b;
        Bitmap bitmapB = cu5Var.b();
        if (bitmapB == null) {
            return null;
        }
        wt5 wt5Var = cu5Var.c;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        if (!wt5Var.f()) {
            return bitmapB;
        }
        Matrix matrixD = wt5Var.d();
        RectF rectFE = wt5Var.e(layoutDirection, size);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmapB.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixD);
        matrix.postScale(rectFE.width() / wt5Var.a.getWidth(), rectFE.height() / wt5Var.a.getHeight());
        matrix.postTranslate(rectFE.left, rectFE.top);
        canvas.drawBitmap(bitmapB, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    public jh0 getController() {
        saa.a();
        return null;
    }

    public Display getDefaultDisplay() {
        if (getDisplay() == null) {
            return null;
        }
        Display display = getDisplayManager().getDisplay(0);
        return display != null ? display : getDisplay();
    }

    public yt5 getImplementationMode() {
        saa.a();
        return this.U;
    }

    public lr4 getMeteringPointFactory() {
        saa.a();
        return this.e0;
    }

    public xe5 getOutputTransform() {
        Matrix matrixC;
        wt5 wt5Var = this.a0;
        saa.a();
        try {
            matrixC = wt5Var.c(getLayoutDirection(), new Size(getWidth(), getHeight()));
        } catch (IllegalStateException unused) {
            matrixC = null;
        }
        Rect rect = wt5Var.b;
        if (matrixC == null || rect == null) {
            cba.b("PreviewView", "Transform info is not ready");
            return null;
        }
        RectF rectF = uh7.a;
        RectF rectF2 = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(uh7.a, rectF2, Matrix.ScaleToFit.FILL);
        matrixC.preConcat(matrix);
        if (this.V instanceof nd7) {
            matrixC.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            cba.g("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        new Size(rect.width(), rect.height());
        return new xe5();
    }

    public pe4 getPreviewStreamState() {
        return this.c0;
    }

    public zt5 getScaleType() {
        saa.a();
        return this.a0.h;
    }

    public cs3 getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        saa.a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        wt5 wt5Var = this.a0;
        if (!wt5Var.f()) {
            return null;
        }
        Matrix matrix = new Matrix(wt5Var.d);
        matrix.postConcat(wt5Var.c(layoutDirection, size));
        return matrix;
    }

    public ys5 getSurfaceProvider() {
        saa.a();
        return this.i0;
    }

    public lu7 getViewPort() {
        saa.a();
        Display defaultDisplay = getDefaultDisplay();
        if (defaultDisplay == null) {
            return null;
        }
        defaultDisplay.getRotation();
        saa.a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        new Rational(getWidth(), getHeight());
        getViewPortScaleType();
        getLayoutDirection();
        return new lu7();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        DisplayManager displayManager;
        super.onAttachedToWindow();
        if (!isInEditMode() && (displayManager = getDisplayManager()) != null) {
            displayManager.registerDisplayListener(this.g0, new Handler(Looper.getMainLooper()));
        }
        addOnLayoutChangeListener(this.h0);
        cu5 cu5Var = this.V;
        if (cu5Var != null) {
            cu5Var.c();
        }
        saa.a();
        getViewPort();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        DisplayManager displayManager;
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.h0);
        cu5 cu5Var = this.V;
        if (cu5Var != null) {
            cu5Var.d();
        }
        if (isInEditMode() || (displayManager = getDisplayManager()) == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.g0);
    }

    public void setController(jh0 jh0Var) {
        saa.a();
        saa.a();
        getViewPort();
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(yt5 yt5Var) {
        saa.a();
        this.U = yt5Var;
    }

    public void setScaleType(zt5 zt5Var) {
        saa.a();
        this.a0.h = zt5Var;
        a();
        saa.a();
        getViewPort();
    }

    public void setScreenFlashOverlayColor(int i) {
        this.W.setBackgroundColor(i);
    }

    public void setScreenFlashWindow(Window window) {
        saa.a();
        this.W.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }
}
