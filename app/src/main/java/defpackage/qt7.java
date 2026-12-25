package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.WindowInsets;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qt7 {
    public static az7 a(View view, az7 az7Var, Rect rect) {
        WindowInsets windowInsetsB = az7Var.b();
        if (windowInsetsB != null) {
            return az7.c(view, view.computeSystemWindowInsets(windowInsetsB, rect));
        }
        rect.setEmpty();
        return az7Var;
    }

    public static void b(View view, va5 va5Var) {
        pt7 pt7Var = va5Var != null ? new pt7(view, va5Var) : null;
        if (view.getTag(R.id.tag_compat_insets_dispatch) != null) {
            return;
        }
        if (pt7Var != null) {
            view.setOnApplyWindowInsetsListener(pt7Var);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        }
    }
}
