package defpackage;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z2 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ ActionBarOverlayLayout V;

    public /* synthetic */ z2(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.U = i;
        this.V = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        ActionBarOverlayLayout actionBarOverlayLayout = this.V;
        switch (i) {
            case 0:
                actionBarOverlayLayout.f();
                actionBarOverlayLayout.t0 = actionBarOverlayLayout.a0.animate().translationY(0.0f).setListener(actionBarOverlayLayout.u0);
                break;
            default:
                actionBarOverlayLayout.f();
                actionBarOverlayLayout.t0 = actionBarOverlayLayout.a0.animate().translationY(-actionBarOverlayLayout.a0.getHeight()).setListener(actionBarOverlayLayout.u0);
                break;
        }
    }
}
