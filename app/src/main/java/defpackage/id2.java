package defpackage;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class id2 extends d1a {
    public final /* synthetic */ int V = 1;
    public final /* synthetic */ e73 W;

    public id2(jd2 jd2Var, id2 id2Var) {
        this.W = jd2Var;
    }

    @Override // defpackage.d1a
    public final View e(int i) {
        int i2 = this.V;
        e73 e73Var = this.W;
        switch (i2) {
            case 0:
                Dialog dialog = ((jd2) e73Var).V0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + e73Var + " does not have a view");
        }
    }

    @Override // defpackage.d1a
    public final boolean f() {
        switch (this.V) {
            case 0:
                return ((jd2) this.W).Z0;
            default:
                return false;
        }
    }

    public id2(e73 e73Var) {
        this.W = e73Var;
    }
}
