package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ux7 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ f26 b;
    public final /* synthetic */ x83 c;

    public /* synthetic */ ux7(f26 f26Var, x83 x83Var, int i) {
        this.a = i;
        this.b = f26Var;
        this.c = x83Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        int i = this.a;
        f26 f26Var = this.b;
        network.getClass();
        switch (i) {
            case 0:
                if (!f26Var.U) {
                    ((gc7) this.c).c();
                }
                f26Var.U = true;
                break;
            default:
                f26Var.U = true;
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        int i = this.a;
        f26 f26Var = this.b;
        network.getClass();
        switch (i) {
            case 0:
                f26Var.U = false;
                break;
            default:
                if (f26Var.U) {
                    ((gc7) this.c).c();
                }
                f26Var.U = false;
                break;
        }
    }
}
