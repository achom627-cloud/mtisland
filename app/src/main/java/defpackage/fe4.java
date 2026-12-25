package defpackage;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fe4 extends DataSetObserver {
    public final /* synthetic */ ie4 a;

    public fe4(ie4 ie4Var) {
        this.a = ie4Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        ie4 ie4Var = this.a;
        if (ie4Var.t0.isShowing()) {
            ie4Var.c();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.a.dismiss();
    }
}
