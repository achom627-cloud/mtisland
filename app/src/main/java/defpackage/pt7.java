package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pt7 implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ va5 a;

    public pt7(View view, va5 va5Var) {
        this.a = va5Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        return this.a.f(view, az7.c(view, windowInsets)).b();
    }
}
