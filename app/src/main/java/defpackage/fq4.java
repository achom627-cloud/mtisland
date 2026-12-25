package defpackage;

import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fq4 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ gq4 U;

    public fq4(gq4 gq4Var) {
        this.U = gq4Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.U.c();
    }
}
