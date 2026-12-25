package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n1 extends ClickableSpan {
    public final int U;
    public final i2 V;
    public final int W;

    public n1(int i, i2 i2Var, int i2) {
        this.U = i;
        this.V = i2Var;
        this.W = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.U);
        this.V.a.performAction(this.W, bundle);
    }
}
