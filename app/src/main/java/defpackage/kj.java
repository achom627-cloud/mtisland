package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kj extends Animatable2.AnimationCallback {
    public final /* synthetic */ qm4 a;

    public kj(qm4 qm4Var) {
        this.a = qm4Var;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.a.b.l0;
        if (colorStateList != null) {
            drawable.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        sm4 sm4Var = this.a.b;
        ColorStateList colorStateList = sm4Var.l0;
        if (colorStateList != null) {
            drawable.setTint(colorStateList.getColorForState(sm4Var.p0, colorStateList.getDefaultColor()));
        }
    }
}
