package defpackage;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class po {
    public static OnBackInvokedDispatcher a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedCallback b(Object obj, vo voVar) {
        Objects.requireNonNull(voVar);
        xm xmVar = new xm(1, voVar);
        d2.k(obj).registerOnBackInvokedCallback(1000000, xmVar);
        return xmVar;
    }

    public static void c(Object obj, Object obj2) {
        d2.k(obj).unregisterOnBackInvokedCallback(d2.i(obj2));
    }
}
