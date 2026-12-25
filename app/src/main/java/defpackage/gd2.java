package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gd2 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ jd2 U;

    public gd2(jd2 jd2Var) {
        this.U = jd2Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        jd2 jd2Var = this.U;
        Dialog dialog = jd2Var.V0;
        if (dialog != null) {
            jd2Var.onDismiss(dialog);
        }
    }
}
