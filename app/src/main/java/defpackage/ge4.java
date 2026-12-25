package defpackage;

import android.widget.AbsListView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ge4 implements AbsListView.OnScrollListener {
    public final /* synthetic */ ie4 a;

    public ge4(ie4 ie4Var) {
        this.a = ie4Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        ie4 ie4Var = this.a;
        ee4 ee4Var = ie4Var.l0;
        fp fpVar = ie4Var.t0;
        if (i != 1 || fpVar.getInputMethodMode() == 2 || fpVar.getContentView() == null) {
            return;
        }
        ie4Var.p0.removeCallbacks(ee4Var);
        ee4Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
