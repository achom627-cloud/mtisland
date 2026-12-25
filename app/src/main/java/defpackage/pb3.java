package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pb3 implements r92, j87 {
    private boolean isStarted;

    public abstract Drawable getDrawable();

    public abstract View getView();

    @Override // defpackage.j87
    public void onError(lr3 lr3Var) {
        updateImage(lr3Var);
    }

    @Override // defpackage.r92
    public void onStart(fc4 fc4Var) {
        this.isStarted = true;
        updateAnimation();
    }

    @Override // defpackage.r92
    public void onStop(fc4 fc4Var) {
        this.isStarted = false;
        updateAnimation();
    }

    @Override // defpackage.j87
    public void onSuccess(lr3 lr3Var) {
        updateImage(lr3Var);
    }

    public abstract void setDrawable(Drawable drawable);

    public final void updateAnimation() {
        Object drawable = getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable == null) {
            return;
        }
        if (this.isStarted) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    public final void updateImage(lr3 lr3Var) {
        Drawable drawableD = lr3Var != null ? j5a.d(lr3Var, getView().getResources()) : null;
        Object drawable = getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable != null) {
            animatable.stop();
        }
        setDrawable(drawableD);
        updateAnimation();
    }

    @Override // defpackage.j87
    public void onStart(lr3 lr3Var) {
        updateImage(lr3Var);
    }
}
