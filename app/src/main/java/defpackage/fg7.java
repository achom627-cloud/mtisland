package defpackage;

import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fg7 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ Toolbar V;

    public /* synthetic */ fg7(Toolbar toolbar, int i) {
        this.U = i;
        this.V = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        Toolbar toolbar = this.V;
        switch (i) {
            case 0:
                hg7 hg7Var = toolbar.I0;
                zp4 zp4Var = hg7Var == null ? null : hg7Var.V;
                if (zp4Var != null) {
                    zp4Var.collapseActionView();
                }
                break;
            default:
                toolbar.m();
                break;
        }
    }
}
