package defpackage;

import android.view.View;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wt7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int U;
    public final /* synthetic */ c0 V;

    public /* synthetic */ wt7(c0 c0Var, int i) {
        this.U = i;
        this.V = c0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.U;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i = this.U;
        c0 c0Var = this.V;
        switch (i) {
            case 0:
                c0Var.e();
                break;
            default:
                for (Object obj : nl6.d(c0Var.getParent(), au7.b0)) {
                    if (obj instanceof View) {
                        View view2 = (View) obj;
                        view2.getClass();
                        Object tag = view2.getTag(R.id.is_pooling_container_tag);
                        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
                        if (bool != null ? bool.booleanValue() : false) {
                            break;
                        }
                    }
                }
                c0Var.e();
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
