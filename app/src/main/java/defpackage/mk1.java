package defpackage;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mk1 implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mk1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((dz6) obj).m(null);
                break;
            default:
                rb7 rb7Var = (rb7) obj;
                if (rb7Var != null) {
                    hb4 hb4Var = rb7Var.d;
                    if (hb4Var != null) {
                        hb4Var.e(ad7.b);
                    }
                    hb4 hb4Var2 = rb7Var.d;
                    if (hb4Var2 != null) {
                        hb4Var2.f(ad7.b);
                    }
                }
                break;
        }
    }
}
