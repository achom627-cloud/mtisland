package defpackage;

import android.app.Notification;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wc {
    public static void a(Notification.Action.Builder builder) {
        builder.setEmphasisHint(0);
    }

    public static final void b(sk6 sk6Var, AccessibilityEvent accessibilityEvent) {
        nk6 nk6Var = sk6Var.d;
        Object objG = nk6Var.U.g(wk6.M);
        if (objG == null) {
            objG = null;
        }
        if (objG != null) {
            e83.s();
        } else {
            Object objG2 = nk6Var.U.g(wk6.I);
            accessibilityEvent.setTextChangeTypes((((ad7) (objG2 != null ? objG2 : null)) != null ? 1 : 0) | accessibilityEvent.getTextChangeTypes());
        }
    }

    public static void c(Notification.Action.Builder builder) {
        builder.setStyleHint(0);
    }
}
