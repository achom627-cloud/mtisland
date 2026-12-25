package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ee4 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ ie4 V;

    public /* synthetic */ ee4(ie4 ie4Var, int i) {
        this.U = i;
        this.V = ie4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        ie4 ie4Var = this.V;
        switch (i) {
            case 0:
                dk2 dk2Var = ie4Var.W;
                if (dk2Var != null) {
                    dk2Var.setListSelectionHidden(true);
                    dk2Var.requestLayout();
                }
                break;
            default:
                dk2 dk2Var2 = ie4Var.W;
                if (dk2Var2 != null && dk2Var2.isAttachedToWindow() && ie4Var.W.getCount() > ie4Var.W.getChildCount() && ie4Var.W.getChildCount() <= ie4Var.g0) {
                    ie4Var.t0.setInputMethodMode(2);
                    ie4Var.c();
                    break;
                }
                break;
        }
    }
}
