package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fd6 implements cs3 {
    public ValueAnimator a;
    public final /* synthetic */ gd6 b;

    public fd6(gd6 gd6Var) {
        this.b = gd6Var;
    }

    @Override // defpackage.cs3
    public final void clear() {
        cba.b("ScreenFlashView", "ScreenFlash#clear");
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.a = null;
        }
        gd6 gd6Var = this.b;
        gd6Var.setAlpha(0.0f);
        gd6Var.setBrightness(0.0f);
    }
}
