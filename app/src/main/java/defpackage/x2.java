package defpackage;

import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x2 implements View.OnClickListener {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ x2(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                ((n3) obj).a();
                break;
            case 1:
                b9 b9Var = (b9) obj;
                b9Var.v.obtainMessage(1, b9Var.b).sendToTarget();
                break;
            default:
                hg7 hg7Var = ((Toolbar) obj).I0;
                zp4 zp4Var = hg7Var == null ? null : hg7Var.V;
                if (zp4Var != null) {
                    zp4Var.collapseActionView();
                }
                break;
        }
    }
}
