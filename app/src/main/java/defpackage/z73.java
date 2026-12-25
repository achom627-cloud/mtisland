package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z73 {
    public static final y73 a = y73.a;

    public static y73 a(e73 e73Var) {
        while (e73Var != null) {
            if (e73Var.m0 != null && e73Var.e0) {
                e73Var.k();
            }
            e73Var = e73Var.o0;
        }
        return a;
    }

    public static void b(v73 v73Var) {
        if (r73.F(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(v73Var.U.getClass().getName()), v73Var);
        }
    }

    public static final void c(e73 e73Var, String str) {
        str.getClass();
        b(new v73(e73Var, "Attempting to reuse fragment " + e73Var + " with previous ID " + str));
        a(e73Var).getClass();
    }
}
