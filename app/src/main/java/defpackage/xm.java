package defpackage;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xm implements OnBackInvokedCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xm(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void onBackInvoked() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                x83 x83Var = (x83) obj;
                if (x83Var != null) {
                    x83Var.c();
                }
                break;
            case 1:
                ((vo) obj).H();
                break;
            case 2:
                ((wa5) obj).a();
                break;
            default:
                ((Runnable) obj).run();
                break;
        }
    }
}
