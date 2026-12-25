package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zm2 extends ym2 {
    @Override // defpackage.xm2
    public void a(h77 h77Var, h77 h77Var2, Window window, View view, boolean z, boolean z2) {
        h77Var.getClass();
        h77Var2.getClass();
        window.getClass();
        view.getClass();
        b59.c(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(true);
        e26 bz7Var = Build.VERSION.SDK_INT >= 35 ? new bz7(window) : new e26(window);
        bz7Var.x(!z);
        bz7Var.w(true ^ z2);
    }
}
