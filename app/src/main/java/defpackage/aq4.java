package defpackage;

import android.view.ActionProvider;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aq4 implements ActionProvider.VisibilityListener {
    public o83 a;
    public final ActionProvider b;

    public aq4(dq4 dq4Var, ActionProvider actionProvider) {
        this.b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        o83 o83Var = this.a;
        if (o83Var != null) {
            wp4 wp4Var = ((zp4) o83Var.U).n;
            wp4Var.h = true;
            wp4Var.p(true);
        }
    }
}
