package coil3.target;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import defpackage.fc4;
import defpackage.oz3;
import defpackage.pb3;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ImageViewTarget extends pb3 {
    private final ImageView view;

    public ImageViewTarget(ImageView imageView) {
        this.view = imageView;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ImageViewTarget) && oz3.d(this.view, ((ImageViewTarget) obj).view);
    }

    @Override // defpackage.pb3
    public Drawable getDrawable() {
        return getView().getDrawable();
    }

    public int hashCode() {
        return this.view.hashCode();
    }

    @Override // defpackage.r92
    public void onCreate(fc4 fc4Var) {
        fc4Var.getClass();
    }

    @Override // defpackage.r92
    public void onDestroy(fc4 fc4Var) {
        fc4Var.getClass();
    }

    @Override // defpackage.r92
    public void onPause(fc4 fc4Var) {
        fc4Var.getClass();
    }

    @Override // defpackage.r92
    public void onResume(fc4 fc4Var) {
        fc4Var.getClass();
    }

    @Override // defpackage.pb3
    public void setDrawable(Drawable drawable) {
        getView().setImageDrawable(drawable);
    }

    public String toString() {
        return "ImageViewTarget(view=" + this.view + ")";
    }

    @Override // defpackage.pb3
    public ImageView getView() {
        return this.view;
    }
}
