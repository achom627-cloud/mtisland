package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ak1 extends ClickableSpan {
    public final ld4 U;

    public ak1(ld4 ld4Var) {
        this.U = ld4Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        this.U.getClass();
    }
}
