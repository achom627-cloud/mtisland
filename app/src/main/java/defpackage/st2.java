package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class st2 extends DialogFragment {
    public Dialog U;
    public DialogInterface.OnCancelListener V;
    public AlertDialog W;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.V;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.U;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.W == null) {
            Activity activity = getActivity();
            ni9.e(activity);
            this.W = new AlertDialog.Builder(activity).create();
        }
        return this.W;
    }
}
