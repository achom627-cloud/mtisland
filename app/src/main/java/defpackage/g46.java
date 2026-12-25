package defpackage;

import android.app.Activity;
import android.app.FragmentManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g46 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, rb4 rb4Var) {
        rb4Var.getClass();
        if (activity instanceof fc4) {
            ic4 ic4VarI = ((fc4) activity).i();
            if (ic4VarI instanceof ic4) {
                ic4VarI.d(rb4Var);
            }
        }
    }

    public static void b(Activity activity) {
        i46.a.Companion.getClass();
        activity.registerActivityLifecycleCallbacks(new i46.a());
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new i46(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
