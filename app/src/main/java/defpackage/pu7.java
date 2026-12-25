package defpackage;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pu7 implements ViewTreeObserver.OnPreDrawListener {
    public boolean U;
    public final /* synthetic */ i16 V;
    public final /* synthetic */ ViewTreeObserver W;
    public final /* synthetic */ wl0 X;

    public pu7(i16 i16Var, ViewTreeObserver viewTreeObserver, wl0 wl0Var) {
        this.V = i16Var;
        this.W = viewTreeObserver;
        this.X = wl0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        i16 i16Var = this.V;
        gt6 gt6VarB = i16Var.b();
        if (gt6VarB != null) {
            ViewTreeObserver viewTreeObserver = this.W;
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            } else {
                i16Var.b.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            if (!this.U) {
                this.U = true;
                this.X.j(gt6VarB);
            }
        }
        return true;
    }
}
