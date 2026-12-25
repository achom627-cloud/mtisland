package defpackage;

import android.view.View;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ef4 {
    public static final ql1 a = new ql1(new e04(14));

    public static h15 a(ra3 ra3Var) {
        h15 h15Var;
        h15 h15Var2 = (h15) ra3Var.j(a);
        if (h15Var2 != null) {
            ra3Var.a0(950834231);
            ra3Var.p(false);
            return h15Var2;
        }
        ra3Var.a0(950836184);
        View view = (View) ra3Var.j(id.f);
        view.getClass();
        while (true) {
            h15Var = null;
            if (view == null) {
                break;
            }
            Object tag = view.getTag(R.id.view_tree_navigation_event_dispatcher_owner);
            h15 h15Var3 = tag instanceof h15 ? (h15) tag : null;
            if (h15Var3 != null) {
                h15Var = h15Var3;
                break;
            }
            Object objB = s09.b(view);
            view = objB instanceof View ? (View) objB : null;
        }
        ra3Var.p(false);
        return h15Var;
    }
}
