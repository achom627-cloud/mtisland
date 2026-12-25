package defpackage;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vt7 {
    public static WeakHashMap a;
    public static final ot7 b = new ot7();

    public static mu7 a(View view) {
        if (a == null) {
            a = new WeakHashMap();
        }
        mu7 mu7Var = (mu7) a.get(view);
        if (mu7Var != null) {
            return mu7Var;
        }
        mu7 mu7Var2 = new mu7(view);
        a.put(view, mu7Var2);
        return mu7Var2;
    }

    public static void b(View view, r1 r1Var) {
        if (r1Var == null && (tt7.a(view) instanceof q1)) {
            r1Var = new r1();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(r1Var == null ? null : r1Var.V);
    }

    public static void c(View view, CharSequence charSequence) {
        st7.d(view, charSequence);
        ot7 ot7Var = b;
        if (charSequence == null) {
            ot7Var.U.remove(view);
            view.removeOnAttachStateChangeListener(ot7Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(ot7Var);
        } else {
            ot7Var.U.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(ot7Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(ot7Var);
            }
        }
    }

    public static void d(View view, r51 r51Var) {
        view.setWindowInsetsAnimationCallback(r51Var != null ? new gy7(r51Var) : null);
    }
}
