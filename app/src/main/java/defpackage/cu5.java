package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cu5 {
    public Size a;
    public final FrameLayout b;
    public final wt5 c;
    public boolean d = false;

    public cu5(FrameLayout frameLayout, wt5 wt5Var) {
        this.b = frameLayout;
        this.c = wt5Var;
    }

    public abstract View a();

    public abstract Bitmap b();

    public abstract void c();

    public abstract void d();

    public abstract void e(t57 t57Var, ca2 ca2Var);

    public final void f() {
        View viewA = a();
        if (viewA == null || !this.d) {
            return;
        }
        FrameLayout frameLayout = this.b;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        wt5 wt5Var = this.c;
        wt5Var.getClass();
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            cba.g("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (wt5Var.f()) {
            if (viewA instanceof TextureView) {
                ((TextureView) viewA).setTransform(wt5Var.d());
            } else {
                Display display = viewA.getDisplay();
                boolean z = false;
                boolean z2 = (!wt5Var.g || display == null || display.getRotation() == wt5Var.e) ? false : true;
                boolean z3 = wt5Var.g;
                if (!z3) {
                    if ((!z3 ? wt5Var.c : -caa.d(wt5Var.e)) != 0) {
                        z = true;
                    }
                }
                if (z2 || z) {
                    cba.c("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFE = wt5Var.e(layoutDirection, size);
            viewA.setPivotX(0.0f);
            viewA.setPivotY(0.0f);
            viewA.setScaleX(rectFE.width() / wt5Var.a.getWidth());
            viewA.setScaleY(rectFE.height() / wt5Var.a.getHeight());
            viewA.setTranslationX(rectFE.left - viewA.getLeft());
            viewA.setTranslationY(rectFE.top - viewA.getTop());
        }
    }

    public abstract le4 g();
}
