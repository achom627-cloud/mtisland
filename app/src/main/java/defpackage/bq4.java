package defpackage;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bq4 extends FrameLayout implements ue1 {
    public final CollapsibleActionView U;

    /* JADX WARN: Multi-variable type inference failed */
    public bq4(View view) {
        super(view.getContext());
        this.U = (CollapsibleActionView) view;
        addView(view);
    }
}
