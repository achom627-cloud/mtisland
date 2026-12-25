package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class c47 extends jd2 {
    public Dialog a1;
    public DialogInterface.OnCancelListener b1;
    public AlertDialog c1;

    @Override // defpackage.jd2
    public final Dialog C() {
        Dialog dialog = this.a1;
        if (dialog != null) {
            return dialog;
        }
        this.R0 = false;
        if (this.c1 == null) {
            g73 g73Var = this.m0;
            vn vnVar = g73Var == null ? null : g73Var.W;
            ni9.e(vnVar);
            this.c1 = new AlertDialog.Builder(vnVar).create();
        }
        return this.c1;
    }

    @Override // defpackage.jd2, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.b1;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
