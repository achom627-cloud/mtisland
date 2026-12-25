package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ff4 {
    public static final ql1 a = new ql1(new e04(15));

    public static fb5 a(ra3 ra3Var) {
        fb5 fb5Var = (fb5) ra3Var.j(a);
        Object obj = null;
        if (fb5Var == null) {
            ra3Var.a0(1208426157);
            View view = (View) ra3Var.j(id.f);
            view.getClass();
            while (true) {
                if (view == null) {
                    fb5Var = null;
                    break;
                }
                Object tag = view.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                fb5 fb5Var2 = tag instanceof fb5 ? (fb5) tag : null;
                if (fb5Var2 != null) {
                    fb5Var = fb5Var2;
                    break;
                }
                Object objB = s09.b(view);
                view = objB instanceof View ? (View) objB : null;
            }
        } else {
            ra3Var.a0(1208423708);
        }
        ra3Var.p(false);
        if (fb5Var != null) {
            ra3Var.a0(1208423789);
            ra3Var.p(false);
            return fb5Var;
        }
        ra3Var.a0(1208428160);
        for (Context baseContext = (Context) ra3Var.j(id.b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof fb5) {
                obj = baseContext;
                break;
            }
        }
        fb5 fb5Var3 = (fb5) obj;
        ra3Var.p(false);
        return fb5Var3;
    }
}
