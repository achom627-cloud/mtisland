package defpackage;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class np implements tp, DialogInterface.OnClickListener {
    public c9 U;
    public op V;
    public CharSequence W;
    public final /* synthetic */ up X;

    public np(up upVar) {
        this.X = upVar;
    }

    @Override // defpackage.tp
    public final boolean a() {
        c9 c9Var = this.U;
        if (c9Var != null) {
            return c9Var.isShowing();
        }
        return false;
    }

    @Override // defpackage.tp
    public final int b() {
        return 0;
    }

    @Override // defpackage.tp
    public final Drawable d() {
        return null;
    }

    @Override // defpackage.tp
    public final void dismiss() {
        c9 c9Var = this.U;
        if (c9Var != null) {
            c9Var.dismiss();
            this.U = null;
        }
    }

    @Override // defpackage.tp
    public final void f(CharSequence charSequence) {
        this.W = charSequence;
    }

    @Override // defpackage.tp
    public final void g(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.tp
    public final void j(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.tp
    public final void k(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.tp
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.tp
    public final void m(int i, int i2) {
        if (this.V == null) {
            return;
        }
        up upVar = this.X;
        ts8 ts8Var = new ts8(upVar.getPopupContext());
        y8 y8Var = (y8) ts8Var.c;
        CharSequence charSequence = this.W;
        if (charSequence != null) {
            y8Var.d = charSequence;
        }
        op opVar = this.V;
        int selectedItemPosition = upVar.getSelectedItemPosition();
        y8Var.g = opVar;
        y8Var.h = this;
        y8Var.j = selectedItemPosition;
        y8Var.i = true;
        c9 c9VarD = ts8Var.d();
        this.U = c9VarD;
        AlertController$RecycleListView alertController$RecycleListView = c9VarD.a0.e;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.U.show();
    }

    @Override // defpackage.tp
    public final int n() {
        return 0;
    }

    @Override // defpackage.tp
    public final CharSequence o() {
        return this.W;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        up upVar = this.X;
        upVar.setSelection(i);
        if (upVar.getOnItemClickListener() != null) {
            upVar.performItemClick(null, i, this.V.getItemId(i));
        }
        dismiss();
    }

    @Override // defpackage.tp
    public final void p(ListAdapter listAdapter) {
        this.V = (op) listAdapter;
    }
}
