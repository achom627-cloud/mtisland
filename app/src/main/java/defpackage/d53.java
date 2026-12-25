package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d53 extends ku4 implements q43 {
    @Override // defpackage.q43
    public final void Z(o43 o43Var) {
        View viewA = i0a.a(this);
        o43Var.c(this.U.h0 && i0a.a(this).hasFocusable());
        View viewFindFocus = viewA.findFocus();
        if (viewFindFocus != null) {
            o43Var.d(h43.a(viewFindFocus, viewA));
        }
    }
}
