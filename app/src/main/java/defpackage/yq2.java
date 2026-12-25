package defpackage;

import android.text.InputFilter;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yq2 extends gs9 {
    public final xq2 a;

    public yq2(TextView textView) {
        this.a = new xq2(textView);
    }

    @Override // defpackage.gs9
    public final InputFilter[] l(InputFilter[] inputFilterArr) {
        return !iq2.d() ? inputFilterArr : this.a.l(inputFilterArr);
    }

    @Override // defpackage.gs9
    public final void o(boolean z) {
        if (iq2.d()) {
            this.a.o(z);
        }
    }

    @Override // defpackage.gs9
    public final void p(boolean z) {
        boolean zD = iq2.d();
        xq2 xq2Var = this.a;
        if (zD) {
            xq2Var.p(z);
        } else {
            xq2Var.c = z;
        }
    }
}
