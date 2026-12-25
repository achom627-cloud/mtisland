package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rt7 {
    public static az7 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        az7 az7VarC = az7.c(null, rootWindowInsets);
        xy7 xy7Var = az7VarC.a;
        xy7Var.y(az7VarC);
        View rootView = view.getRootView();
        xy7Var.d(rootView);
        xy7Var.p(rootView);
        xy7Var.q();
        return az7VarC;
    }
}
