package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pz7 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View U;
    public final /* synthetic */ s16 V;

    public pz7(View view, s16 s16Var) {
        this.U = view;
        this.V = s16Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.U.removeOnAttachStateChangeListener(this);
        this.V.x();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
