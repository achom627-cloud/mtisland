package defpackage;

import android.R;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vi1 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    public static void a(ui1 ui1Var, ij1 ij1Var) {
        View childAt = ((ViewGroup) ui1Var.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        rk1 rk1Var = childAt instanceof rk1 ? (rk1) childAt : null;
        if (rk1Var != null) {
            rk1Var.setParentCompositionContext(null);
            rk1Var.setContent(ij1Var);
            return;
        }
        rk1 rk1Var2 = new rk1(ui1Var);
        rk1Var2.setParentCompositionContext(null);
        rk1Var2.setContent(ij1Var);
        View decorView = ui1Var.getWindow().getDecorView();
        if (b19.b(decorView) == null) {
            decorView.setTag(com.pryshedko.mtisland.R.id.view_tree_lifecycle_owner, ui1Var);
        }
        if (g19.a(decorView) == null) {
            decorView.setTag(com.pryshedko.mtisland.R.id.view_tree_view_model_store_owner, ui1Var);
        }
        if (d19.f(decorView) == null) {
            decorView.setTag(com.pryshedko.mtisland.R.id.view_tree_saved_state_registry_owner, ui1Var);
        }
        ui1Var.setContentView(rk1Var2, a);
    }
}
