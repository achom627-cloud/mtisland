package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zv7 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ zs1 b;

    public /* synthetic */ zv7(zs1 zs1Var, int i) {
        this.a = i;
        this.b = zs1Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        int i = this.a;
        zs1 zs1Var = this.b;
        network.getClass();
        switch (i) {
            case 0:
                ((aw7) zs1Var).e();
                break;
            default:
                ((cw7) zs1Var).e();
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        int i = this.a;
        zs1 zs1Var = this.b;
        network.getClass();
        networkCapabilities.getClass();
        switch (i) {
            case 0:
                ((aw7) zs1Var).e();
                break;
            default:
                ((cw7) zs1Var).e();
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        int i = this.a;
        zs1 zs1Var = this.b;
        network.getClass();
        switch (i) {
            case 0:
                ((aw7) zs1Var).e();
                break;
            default:
                ((cw7) zs1Var).e();
                break;
        }
    }
}
