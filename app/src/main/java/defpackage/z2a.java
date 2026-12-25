package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z2a {
    public static final boolean a(lj2 lj2Var) {
        lj2Var.getClass();
        return zb.a(lj2Var.J().q()).isHardwareAccelerated();
    }

    public static void b(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static lu4 c(lu4 lu4Var, float f, mo6 mo6Var, long j, int i) {
        boolean z = false;
        if ((i & 4) != 0 && ch2.a(f, 0.0f) > 0) {
            z = true;
        }
        return (ch2.a(f, 0.0f) > 0 || z) ? lu4Var.c(new jo6(f, mo6Var, z, (i & 8) != 0 ? wg3.a : j, wg3.a)) : lu4Var;
    }
}
