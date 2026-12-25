package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pp implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ pp(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object item;
        int i2 = this.U;
        Object obj = this.V;
        switch (i2) {
            case 0:
                rp rpVar = (rp) obj;
                up upVar = rpVar.y0;
                upVar.setSelection(i);
                if (upVar.getOnItemClickListener() != null) {
                    upVar.performItemClick(view, i, rpVar.v0.getItemId(i));
                }
                rpVar.dismiss();
                break;
            default:
                jm4 jm4Var = (jm4) obj;
                ie4 ie4Var = jm4Var.b0;
                if (i < 0) {
                    item = !ie4Var.t0.isShowing() ? null : ie4Var.W.getSelectedItem();
                } else {
                    item = jm4Var.getAdapter().getItem(i);
                }
                jm4Var.setText(jm4Var.convertSelectionToString(item), false);
                AdapterView.OnItemClickListener onItemClickListener = jm4Var.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = !ie4Var.t0.isShowing() ? null : ie4Var.W.getSelectedView();
                        i = !ie4Var.t0.isShowing() ? -1 : ie4Var.W.getSelectedItemPosition();
                        j = !ie4Var.t0.isShowing() ? Long.MIN_VALUE : ie4Var.W.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(ie4Var.W, view, i, j);
                }
                ie4Var.dismiss();
                break;
        }
    }
}
