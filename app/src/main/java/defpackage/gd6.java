package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gd6 extends View {
    public Window U;
    public fd6 V;

    private float getBrightness() {
        Window window = this.U;
        if (window != null) {
            return window.getAttributes().screenBrightness;
        }
        cba.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
        return Float.NaN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f) {
        if (this.U == null) {
            cba.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return;
        }
        if (Float.isNaN(f)) {
            cba.c("ScreenFlashView", "setBrightness: value is NaN!");
            return;
        }
        WindowManager.LayoutParams attributes = this.U.getAttributes();
        attributes.screenBrightness = f;
        this.U.setAttributes(attributes);
        cba.b("ScreenFlashView", "Brightness set to " + attributes.screenBrightness);
    }

    private void setScreenFlashUiInfo(cs3 cs3Var) {
        cba.b("ScreenFlashView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public cs3 getScreenFlash() {
        return this.V;
    }

    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    public void setController(jh0 jh0Var) {
        saa.a();
    }

    public void setScreenFlashWindow(Window window) {
        saa.a();
        StringBuilder sb = new StringBuilder("updateScreenFlash: is new window null = ");
        sb.append(window == null);
        sb.append(",  is new window same as previous = ");
        sb.append(window == this.U);
        cba.b("ScreenFlashView", sb.toString());
        if (this.U != window) {
            this.V = window == null ? null : new fd6(this);
        }
        this.U = window;
        setScreenFlashUiInfo(getScreenFlash());
    }
}
