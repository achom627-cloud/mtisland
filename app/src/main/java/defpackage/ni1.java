package defpackage;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ni1 implements cc4 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ ni1(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    @Override // defpackage.cc4
    public final void r(fc4 fc4Var, rb4 rb4Var) {
        int i = this.U;
        Object obj = this.W;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                eb5 eb5Var = (eb5) obj2;
                ui1 ui1Var = (ui1) obj;
                if (rb4Var == rb4.ON_CREATE) {
                    OnBackInvokedDispatcher onBackInvokedDispatcher = ui1Var.getOnBackInvokedDispatcher();
                    onBackInvokedDispatcher.getClass();
                    eb5Var.c(onBackInvokedDispatcher);
                }
                break;
            default:
                oy4 oy4Var = (oy4) obj;
                if (rb4Var == ((rb4) obj2)) {
                    ((x83) oy4Var.getValue()).c();
                }
                break;
        }
    }
}
