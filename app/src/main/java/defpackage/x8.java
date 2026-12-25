package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x8 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ b9 U;
    public final /* synthetic */ y8 V;

    public x8(y8 y8Var, b9 b9Var) {
        this.V = y8Var;
        this.U = b9Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        y8 y8Var = this.V;
        DialogInterface.OnClickListener onClickListener = y8Var.h;
        b9 b9Var = this.U;
        onClickListener.onClick(b9Var.b, i);
        if (y8Var.i) {
            return;
        }
        b9Var.b.dismiss();
    }
}
